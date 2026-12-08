❄️ Precifica Clima
Precificação de serviços e organização financeira para profissionais de climatização.

O Precifica Clima é um aplicativo Android desenvolvido em Kotlin, como projeto da disciplina de Programação para Dispositivos Móveis do curso de Engenharia de Software do IFPE — Campus Belo Jardim.

A proposta é ajudar técnicos e prestadores autônomos de serviços de climatização a formar preços de maneira mais estruturada, considerando os custos do atendimento e a margem desejada, além de acompanhar orçamentos e recebimentos.
Ideia central: cobrar por um serviço não significa necessariamente obter lucro. O preço precisa considerar os custos envolvidos no trabalho.

📑 Sumário
- O problema
- Objetivo e público-alvo
- Funcionalidades
- Como o cálculo funciona
- Tecnologias utilizadas
- Estrutura do aplicativo
- Fluxo de utilização
- Como executar o projeto
- Diferenciais e limitações
- Próximas melhorias
- Contexto acadêmico e equipe
🎯 O problema
Na prestação de serviços de climatização, definir um preço adequado envolve mais do que estimar o valor da mão de obra. O profissional também precisa considerar, por exemplo:
- tempo necessário para executar o serviço;
- materiais e despesas específicas do atendimento;
- deslocamento até o cliente;
- custos fixos de manutenção da atividade;
- remuneração pretendida, reserva financeira e margem desejada.
Quando esses elementos não são considerados, o profissional pode cobrar um valor que não cobre adequadamente seus custos. Isso representa um impacto financeiro potencialmente alto, especialmente para profissionais autônomos, embora a frequência desse problema no público-alvo ainda exija validação por pesquisa de campo.
Por que vale a pena resolver?
O cálculo é recorrente no trabalho de quem presta serviços e pode ser auxiliado por uma ferramenta simples de utilizar. Ao reunir parâmetros financeiros, dados do cliente e informações do atendimento, o aplicativo oferece uma referência de preço mais consistente e verificável do que uma estimativa sem critérios definidos.
👥 Objetivo e público-alvo
Objetivo geral: auxiliar a formação de preços e a organização básica de orçamentos e recebimentos de serviços de climatização.

Público-alvo: técnicos de instalação e higienização de ar-condicionado, profissionais autônomos e pequenos prestadores de serviços do setor.
✨ Funcionalidades
Orçamentos e precificação
- Cadastro de informações do cliente e do endereço do serviço.
- Seleção do tipo de atendimento, incluindo instalação de split e higienização preventiva.
- Informações de horas de trabalho, distância, materiais e outros custos.
- Cálculo do custo estimado e do preço recomendado, utilizando os parâmetros do perfil financeiro.
- Salvamento de orçamentos para consulta posterior.
Organização dos atendimentos
- Histórico: consulta, edição e exclusão de orçamentos.
- Endereços: consulta automática de CEP pela ViaCEP e preenchimento manual de campos complementares, como número.
- Rotas: abertura do endereço de atendimento no Google Maps ou em alternativa compatível.
- Compartilhamento: envio das informações do orçamento por aplicativos disponíveis no Android, como WhatsApp.
Acompanhamento financeiro
- Perfil financeiro: configuração de remuneração, despesas fixas, reserva, horas faturáveis, custo de deslocamento e margem.
- Recebimentos: possibilidade de marcar ou desfazer a marcação de um orçamento como recebido.
- Relatório mensal: consulta de total recebido, custos estimados, resultado estimado, serviços pagos, quantidade de orçamentos pendentes e valor pendente.
- Tema: opções de aparência clara e escura.
- Exportação em PDF: geração de relatórios mensais em PDF a partir do mês selecionado, pelo botão Gerar relatório em PDF, permitindo escolher onde salvar o arquivo no dispositivo.
🧮 Como o cálculo funciona
O aplicativo utiliza informações do perfil financeiro e de cada atendimento para formar o preço recomendado.

De forma simplificada:
Custo da mão de obra = horas previstas × custo da hora
Custo do deslocamento = distância considerada × custo por quilômetro

Custo total = mão de obra + deslocamento + materiais + outros custos

Preço recomendado = custo total / (1 - margem percentual / 100)
Exemplo ilustrativo: se o custo total de um atendimento for R$ 200,00 e a margem configurada for 20%, o preço recomendado será R$ 250,00. Nesse exemplo, a margem representa 20% do preço de venda, não um acréscimo de 20% sobre o custo.
Os cálculos fornecem uma estimativa de precificação, não uma garantia de lucro. Tributos, taxas, imprevistos e outras despesas podem exigir análise adicional. A margem deve ser validada para evitar valores iguais ou superiores a 100%.

🛠️ Tecnologias utilizadas
Tecnologia	Utilização no projeto
Kotlin	Linguagem principal do aplicativo Android
Android Studio	Ambiente de desenvolvimento
Android SDK / XML	Interfaces, navegação e recursos nativos
Activities e Fragments	Organização das telas e fluxos da aplicação
Room + SQLite	Armazenamento local de orçamentos e recebimentos
SharedPreferences	Armazenamento de configurações do perfil e de aparência
Retrofit	Comunicação HTTP com a API ViaCEP
ViaCEP	Consulta de endereço pelo CEP
Android Intents	Abertura de rotas e compartilhamento de dados
PdfDocument	Geração de relatórios mensais em PDF
Gradle	Gerenciamento de compilação e dependências


🏗️ Estrutura do aplicativo
Visão simplificada dos principais módulos discutidos durante o desenvolvimento. A árvore de pastas deve ser conferida com a versão final do repositório.
app/
└── src/
    └── main/
        ├── java/samuel/oliveira/precifica_clima/
        │   ├── data/
        │   │   └── local/
        │   │       ├── AppDatabase.kt
        │   │       └── ... (entidades e DAO)
        │   └── ui/
        │       ├── main/          # Navegação principal
        │       ├── orcamento/     # Cadastro e resultado do orçamento
        │       ├── historico/     # Histórico de atendimentos
        │       ├── relatorio/     # Indicadores mensais e exportação
        │       └── ...            # Outras telas, como perfil e início
        ├── res/
        │   ├── layout/           # Telas em XML
        │   ├── drawable/         # Ícones e recursos visuais
        │   ├── menu/             # Navegação inferior
        │   └── mipmap-*/         # Ícone do aplicativo
        └── AndroidManifest.xml
Responsabilidades principais
- MainActivity: coordena a navegação inferior entre as áreas do aplicativo.
- NovoOrcamentoActivity: coleta informações do serviço e do cliente.
- ResultadoActivity: apresenta o cálculo e permite salvar ou atualizar o orçamento.
- HistoricoFragment: permite consultar e gerenciar orçamentos anteriores.
- RelatorioFragment: consulta o banco de dados e exibe os indicadores financeiros mensais.
- AppDatabase e OrcamentoDao: gerenciam o acesso aos dados locais com Room.
Persistência de dados
Os orçamentos são registrados localmente por meio de Room/SQLite. Entre os dados armazenados estão cliente, serviço, endereço, horas, custos, preço recomendado, data de criação e informações de recebimento.

As configurações financeiras e de aparência são armazenadas separadamente com SharedPreferences.
🔄 Fluxo de utilização
```mermaid
flowchart TD
    A[Configurar perfil financeiro] --> B[Criar orçamento]
    B --> C[Informar cliente, serviço e endereço]
    C --> D[Registrar horas, distância e custos]
    D --> E[Calcular preço recomendado]
    E --> F[Salvar orçamento]
    F --> G[Histórico de orçamentos]
    G --> H[Compartilhar ou consultar rota]
    G --> I[Registrar recebimento]
    I --> J[Relatório mensal]
    J --> K[Gerar PDF do mês selecionado]
```
🚀 Como executar o projeto
Pré-requisitos
- Android Studio instalado e configurado com o SDK Android.
- Emulador Android ou aparelho físico com depuração USB habilitada.
- Git, para clonar o repositório.
- Conexão à internet para sincronizar as dependências inicialmente e consultar serviços externos como a ViaCEP.
As versões mínimas exatas do SDK, Kotlin, Gradle e demais dependências devem ser consultadas nos arquivos de configuração do projeto (build.gradle ou build.gradle.kts).

⭐ Diferenciais e limitações
Diferenciais da proposta
O Precifica Clima busca reunir, em um fluxo voltado ao prestador de serviços de climatização:
1. Formação do preço com base em custos, em vez de apenas cadastrar um valor informado manualmente.
2. Perfil financeiro personalizável, com parâmetros que influenciam o custo da hora e o preço recomendado.
3. Histórico e acompanhamento de recebimentos em conjunto com a criação dos orçamentos.
4. Integração com CEP, rotas e compartilhamento, facilitando tarefas recorrentes do atendimento.
Existem soluções semelhantes no mercado, como ferramentas de gestão para refrigeração e aplicativos gerais de precificação. Portanto, o diferencial apresentado aqui é o recorte de público e a combinação de funcionalidades, e não uma alegação de que nenhum concorrente oferece esses recursos.
Limitações atuais
- O acompanhamento de recebimentos considera pagamentos integrais, não um controle completo de parcelas ou pagamentos parciais.
- O resultado mensal é estimado: não substitui escrituração contábil nem representa necessariamente o lucro líquido real.
- Orçamentos pendentes são associados ao mês de criação; os recebimentos são associados ao mês da data do pagamento.
- Alterar ou excluir registros antigos pode mudar os totais históricos. Um fechamento mensal imutável ainda não foi implementado.
- A edição de orçamentos já recebidos exige cuidado para não perder ou desalinhar os dados financeiros.
🗺️ Próximas melhorias
- [ ] Opcional: automatizar a criação e o arquivamento do PDF ao encerrar cada mês (atualmente a geração é manual).
- [ ] Preservar corretamente o histórico financeiro quando orçamentos pagos forem editados ou excluídos.
- [ ] Implementar registros de pagamento independentes, incluindo pagamentos parciais.
- [ ] Criar um fechamento mensal consolidado, com valores preservados historicamente.
- [ ] Adicionar testes automatizados para regras de cálculo e persistência.
- [ ] Validar a usabilidade e a utilidade da proposta com profissionais da área.
🎓 Contexto acadêmico e equipe
Instituição: Instituto Federal de Pernambuco (IFPE) — Campus Belo Jardim
Curso: Bacharelado em Engenharia de Software
Disciplina: Programação para Dispositivos Móveis
Projeto: Precifica Clima

Integrantes: Antonio Carlos, Samuel Oliveira.

O projeto foi concebido para demonstrar o desenvolvimento de uma aplicação Android com Kotlin, uso de Activities e Fragments, persistência de dados e integração com serviço web.
Precifica Clima — mais organização para calcular preços e acompanhar serviços de climatização.
