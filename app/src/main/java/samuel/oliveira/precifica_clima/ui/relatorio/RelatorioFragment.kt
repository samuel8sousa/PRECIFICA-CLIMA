
package samuel.oliveira.precifica_clima.ui.relatorio

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

import samuel.oliveira.precifica_clima.R
import samuel.oliveira.precifica_clima.data.local.AppDatabase

class RelatorioFragment :
    Fragment(R.layout.fragment_relatorio) {

    private val localeBrasil = Locale.forLanguageTag("pt-BR")

    private var mesSelecionado = Calendar.getInstance().apply {
        set(Calendar.DAY_OF_MONTH, 1)
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }

    private var carregamentoJob: Job? = null

    private var dadosRelatorioAtual: DadosRelatorioPdf? = null
    private var dadosParaSalvar: DadosRelatorioPdf? = null

    // ==========================================
    // SALVAR RELATÓRIO EM PDF
    // ==========================================

    private val salvarRelatorioPdf =
        registerForActivityResult(
            ActivityResultContracts.CreateDocument(
                "application/pdf"
            )
        ) { uri ->

            val dados = dadosParaSalvar
            dadosParaSalvar = null

            if (uri != null && dados != null) {

                val resolver = requireContext().contentResolver

                lifecycleScope.launch {

                    val mensagem = try {

                        withContext(Dispatchers.IO) {

                            val saida = resolver.openOutputStream(uri)
                                ?: error(
                                    "Não foi possível criar o arquivo."
                                )

                            saida.use {
                                GeradorRelatorioPdf.gerar(
                                    dados,
                                    it
                                )
                            }
                        }

                        "Relatório PDF salvo com sucesso!"

                    } catch (e: CancellationException) {

                        throw e

                    } catch (e: Exception) {

                        Log.e(
                            "RelatorioFragment",
                            "Erro ao salvar PDF",
                            e
                        )

                        "Não foi possível salvar o PDF."
                    }

                    if (isAdded) {
                        Toast.makeText(
                            requireContext(),
                            mensagem,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }

    // ==========================================
    // INICIALIZAR TELA
    // ==========================================

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val anterior = view.findViewById<Button>(
            R.id.btnMesAnterior
        )

        val proximo = view.findViewById<Button>(
            R.id.btnProximoMes
        )

        val btnGerarPdf = view.findViewById<Button>(
            R.id.btnGerarPdf
        )

        btnGerarPdf.isEnabled = false

        // Mês anterior
        anterior.setOnClickListener {

            mesSelecionado.add(Calendar.MONTH, -1)

            carregarRelatorio()
        }

        // Próximo mês
        proximo.setOnClickListener {

            val proximoMes = (
                    mesSelecionado.clone() as Calendar
                    ).apply {
                    add(Calendar.MONTH, 1)
                }

            if (
                inicioDoMes(proximoMes) <=
                inicioDoMes(Calendar.getInstance())
            ) {
                mesSelecionado = proximoMes

                carregarRelatorio()
            }
        }

        // Gerar PDF do mês selecionado
        btnGerarPdf.setOnClickListener {

            val dados = dadosRelatorioAtual
                ?: return@setOnClickListener

            val dataGeracao = SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                localeBrasil
            ).format(Date())

            dadosParaSalvar = dados.copy(
                dataGeracao = dataGeracao
            )

            val nomeArquivo = "Precifica_Clima_${
                SimpleDateFormat(
                    "yyyy_MM",
                    Locale.US
                ).format(mesSelecionado.time)
            }.pdf"

            salvarRelatorioPdf.launch(nomeArquivo)
        }
    }

    override fun onResume() {
        super.onResume()
        carregarRelatorio()
    }

    override fun onDestroyView() {
        carregamentoJob?.cancel()
        dadosRelatorioAtual = null
        super.onDestroyView()
    }

    // ==========================================
    // CALCULAR INÍCIO DO MÊS
    // ==========================================

    private fun inicioDoMes(
        calendario: Calendar
    ): Long {

        return (calendario.clone() as Calendar).apply {

            set(Calendar.DAY_OF_MONTH, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)

        }.timeInMillis
    }

    // ==========================================
    // CARREGAR RELATÓRIO
    // ==========================================

    private fun carregarRelatorio() {

        val tela = view ?: return

        val txtMes = tela.findViewById<TextView>(
            R.id.txtMesSelecionado
        )

        val txtRecebido = tela.findViewById<TextView>(
            R.id.txtTotalRecebido
        )

        val txtCustos = tela.findViewById<TextView>(
            R.id.txtCustosEstimados
        )

        val txtLucro = tela.findViewById<TextView>(
            R.id.txtLucroEstimado
        )

        val txtServicos = tela.findViewById<TextView>(
            R.id.txtServicosPagos
        )

        val txtPendentes = tela.findViewById<TextView>(
            R.id.txtOrcamentosPendentes
        )

        val txtValorPendente = tela.findViewById<TextView>(
            R.id.txtValorPendente
        )

        val btnProximo = tela.findViewById<Button>(
            R.id.btnProximoMes
        )

        val btnGerarPdf = tela.findViewById<Button>(
            R.id.btnGerarPdf
        )

        // Cancela carregamento anterior
        carregamentoJob?.cancel()

        dadosRelatorioAtual = null
        btnGerarPdf.isEnabled = false

        // Guarda uma cópia do mês selecionado
        val mesConsulta = mesSelecionado.clone() as Calendar

        val inicio = inicioDoMes(mesConsulta)

        val fim = (
                mesConsulta.clone() as Calendar
                ).apply {
                add(Calendar.MONTH, 1)
            }.timeInMillis

        val formatoMes = SimpleDateFormat(
            "MMMM 'de' yyyy",
            localeBrasil
        )

        val nomeMes = formatoMes.format(
            Date(inicio)
        ).replaceFirstChar {
            it.uppercase(localeBrasil)
        }

        txtMes.text = nomeMes

        val inicioAtual = inicioDoMes(
            Calendar.getInstance()
        )

        btnProximo.isEnabled = inicio < inicioAtual

        val moeda = NumberFormat.getCurrencyInstance(
            localeBrasil
        )

        // ======================================
        // CONSULTAR BANCO DE DADOS
        // ======================================

        carregamentoJob =
            viewLifecycleOwner.lifecycleScope.launch {

                try {

                    val valores = withContext(Dispatchers.IO) {

                        val dao = AppDatabase
                            .getDatabase(requireContext())
                            .orcamentoDao()

                        val recebido = dao.somarRecebimentos(
                            inicio,
                            fim
                        )

                        val custos = dao.somarCustosRecebidos(
                            inicio,
                            fim
                        )

                        val lucro = recebido - custos

                        val servicos = dao.contarServicosRecebidos(
                            inicio,
                            fim
                        )

                        val pendentes = dao.contarPendentesDoMes(
                            inicio,
                            fim
                        )

                        val valorPendente =
                            dao.somarValorPendenteDoMes(
                                inicio,
                                fim
                            )

                        ValoresRelatorio(
                            recebido = recebido,
                            custos = custos,
                            lucro = lucro,
                            servicos = servicos,
                            pendentes = pendentes,
                            valorPendente = valorPendente
                        )
                    }

                    // ==================================
                    // FORMATAR OS VALORES
                    // ==================================

                    val recebidoFormatado =
                        moeda.format(valores.recebido)

                    val custosFormatados =
                        moeda.format(valores.custos)

                    val lucroFormatado =
                        moeda.format(valores.lucro)

                    val valorPendenteFormatado =
                        moeda.format(valores.valorPendente)

                    // ==================================
                    // ATUALIZAR A TELA
                    // ==================================

                    txtRecebido.text = recebidoFormatado

                    txtCustos.text =
                        "Custos estimados: $custosFormatados"

                    txtLucro.text =
                        "Lucro estimado: $lucroFormatado"

                    txtServicos.text =
                        "Serviços pagos: ${valores.servicos}"

                    txtPendentes.text =
                        "Orçamentos pendentes: ${valores.pendentes}"

                    txtValorPendente.text =
                        "Valor pendente: $valorPendenteFormatado"

                    // ==================================
                    // PREPARAR OS DADOS PARA O PDF
                    // ==================================

                    dadosRelatorioAtual = DadosRelatorioPdf(

                        mes = nomeMes,

                        totalRecebido = recebidoFormatado,

                        custosEstimados = custosFormatados,

                        resultadoEstimado = lucroFormatado,

                        servicosPagos =
                            valores.servicos.toString(),

                        orcamentosPendentes =
                            valores.pendentes.toString(),

                        valorPendente =
                            valorPendenteFormatado,

                        dataGeracao = ""
                    )

                    // Só permite gerar após consultar o Room
                    btnGerarPdf.isEnabled = true

                } catch (e: CancellationException) {

                    throw e

                } catch (e: Exception) {

                    Log.e(
                        "RelatorioFragment",
                        "Erro ao carregar relatório",
                        e
                    )

                    btnGerarPdf.isEnabled = false

                    Toast.makeText(
                        requireContext(),
                        "Não foi possível carregar o relatório.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // ==========================================
    // ESTRUTURA DOS VALORES CONSULTADOS
    // ==========================================

    private data class ValoresRelatorio(

        val recebido: Double,

        val custos: Double,

        val lucro: Double,

        val servicos: Int,

        val pendentes: Int,

        val valorPendente: Double
    )
}
