
package samuel.oliveira.precifica_clima.ui.relatorio

import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import java.io.OutputStream

data class DadosRelatorioPdf(
    val mes: String,
    val totalRecebido: String,
    val custosEstimados: String,
    val resultadoEstimado: String,
    val servicosPagos: String,
    val orcamentosPendentes: String,
    val valorPendente: String,
    val dataGeracao: String
)

object GeradorRelatorioPdf {

    fun gerar(
        dados: DadosRelatorioPdf,
        saida: OutputStream
    ) {
        val documento = PdfDocument()

        try {
            val paginaInfo = PdfDocument.PageInfo
                .Builder(595, 842, 1)
                .create()

            val pagina = documento.startPage(paginaInfo)
            val canvas = pagina.canvas

            val tinta = Paint(Paint.ANTI_ALIAS_FLAG)

            val azul = Color.parseColor("#10283A")
            val verde = Color.parseColor("#058E89")
            val lima = Color.parseColor("#CDFF68")
            val cinza = Color.parseColor("#647A90")
            val fundo = Color.parseColor("#F3F6F8")

            canvas.drawColor(Color.WHITE)

            fun escrever(
                texto: String,
                x: Float,
                y: Float,
                tamanho: Float = 14f,
                cor: Int = azul,
                negrito: Boolean = false
            ) {
                tinta.color = cor
                tinta.textSize = tamanho
                tinta.typeface = Typeface.create(
                    Typeface.DEFAULT,
                    if (negrito) Typeface.BOLD
                    else Typeface.NORMAL
                )

                canvas.drawText(texto, x, y, tinta)
            }

            // Cabeçalho
            tinta.color = azul
            canvas.drawRect(
                0f, 0f, 595f, 185f, tinta
            )

            escrever(
                "PRECIFICA CLIMA",
                40f, 65f, 26f,
                Color.WHITE, true
            )

            escrever(
                "RELATÓRIO FINANCEIRO MENSAL",
                40f, 102f, 15f, lima, true
            )

            escrever(
                "Período: ${dados.mes}",
                40f, 136f, 15f, Color.WHITE
            )

            escrever(
                "Gerado em: ${dados.dataGeracao}",
                40f, 160f, 10f, Color.LTGRAY
            )

            val indicadores = listOf(
                "Total recebido" to dados.totalRecebido,
                "Custos estimados" to dados.custosEstimados,
                "Resultado estimado" to dados.resultadoEstimado,
                "Serviços pagos" to dados.servicosPagos,
                "Orçamentos pendentes" to dados.orcamentosPendentes,
                "Valor pendente" to dados.valorPendente
            )

            var y = 245f

            indicadores.forEachIndexed { indice, indicador ->

                if (indice % 2 == 0) {
                    tinta.color = fundo
                    canvas.drawRoundRect(
                        RectF(
                            35f, y - 30f,
                            560f, y + 21f
                        ),
                        8f, 8f, tinta
                    )
                }

                escrever(
                    indicador.first,
                    48f, y, 14f, azul
                )

                escrever(
                    indicador.second,
                    355f, y, 15f,
                    if (indice == 2) verde else azul,
                    true
                )

                y += 62f
            }

            escrever(
                "OBSERVAÇÕES",
                40f, 655f, 13f, verde, true
            )

            escrever(
                "Valores calculados com base nos",
                40f, 681f, 11f, cinza
            )

            escrever(
                "orçamentos registrados no aplicativo.",
                40f, 698f, 11f, cinza
            )

            escrever(
                "O resultado é estimado e não representa",
                40f, 720f, 11f, cinza
            )

            escrever(
                "necessariamente o lucro líquido real.",
                40f, 737f, 11f, cinza
            )

            tinta.color = verde
            canvas.drawRect(
                40f, 778f, 555f, 780f, tinta
            )

            escrever(
                "Precifica Clima - Gestão de orçamentos",
                40f, 800f, 10f, cinza
            )

            documento.finishPage(pagina)
            documento.writeTo(saida)

        } finally {
            documento.close()
        }
    }
}
