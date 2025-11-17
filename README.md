# Alunos:
    - Pedro Ambiel Maschietto RA23008811
    - Vinícius José da Silva RA23006169

# Projeto de Criação e Processamento de Pedidos

O sistema construido simula a criação de pedidos, processamento, notificação e persistencia após o processamento do pedido. Foi escolhido esse tema por já ter sido um tema com conceitos trabalhados em aula e por ter bastante possibilidades de aplicabilidade de padrões de projeto.

Foram implementados 4 padrões de projeto, dentre eles: Strategy, Facade, Observer e Singleton.

----

## Localização dos padrões implementados
Dentro do projeto é possivel localizar os padrões nos seguintes locais:

```
src
├── facade //Todos as classes relacionados a Facade
│   ├── GeradorNotaFiscal -- Gera a nota fiscal
│   ├── ProcessadorPagamento -- Processa o pagamento do pedido
│   ├── ProcessadorPedidoFacade -- Classe que abstrai e simplifica todo o processo de processar pedido
│   └── ValidadorEstoque -- Atualiza o pedido
│
├── main //Programa principal de teste
│   └── Main -- Programa principal
│
├── model //Classe de Pedido
│   └── Pedido -- Classe modelo do pedido
|
├── observer //Todas as classes relacionadas a Observer
│   ├── implementation
│   │   ├── AtualizadorEstoque -- Atualizador de estoque
│   │   ├── NotificadorEmail -- Enviador de Email
│   │   └── NotificadorSMS -- Enviador de SMS
│   └── interfaces
│       └── ObservadorPedido -- Contrato do observer
│
├── singleton //Todos as classes relacionados a Singleton
│   └── ConexaoBancoDeDados -- Conexão com banco de dados unico
│
└── strategy //Todos as classes relacionados a Strategy
    ├── implementation 
    │   ├── FreteEconomico -- Implementação concreta do frete econômico
    │   ├── FreteExpresso -- Implementação concreta do frete expresso
    │   └── FreteNormal -- Implementação concreta do frete normal
    └── interfaces
        └── CalculoFreteStrategy -- Estratégia de calculo de frete
```

**Assim como informado na estrutura acima, os padrões implementados estão nos seguintes caminhos:**
 - Strategy: src -> strategy
 - Facade: src -> facade
 - Singleton: src -> singleton
 - Observer: src -> observer

Será possivel encontrá-los sendo implementados de fato no arquivo `Main`, onde as implementações estão nas seguintes linhas:
 - **Singleton(Linha 24)** -> Aqui é onde criamos a instância única da conexão do banco e a utilizamos durante toda a vida do sistema
 - **Strategy(Linha 100:110)** -> Aqui, fazemos o uso dos fretes de forma dinamica, onde o cliente escolhe o tipo de frete e calculamos o valor total de acordo com um valor previo de frete por tipo + o peso do pedido
 - **Observer(Linha 120:122)** -> Aqui iniciamos as inscrições de observadores ao Pedido, onde posteriormente serão ativados quando o status do Pedido ser alterado em seu Setter
 - **Observer(Linha 130)** -> Aqui, ao setar um novo status, os observadores serão acionados
 - **Facade(Linha 125:127)** -> Aqui, instanciamos a classe facade e fazemos as chamadas de processamento, essa classe é importante para encapsular a complexidade e validações necessárias para verificação de disponibilidade de estoque, emição de nota fiscal e processamento de pagamento

----

# Como executar o projeto

É **fortemente recomendado** utilizar o IntelliJ IDEA para visualizar e executar o projeto, pois ele reconhece automaticamente o projeto Maven e facilita a navegação entre os padrões de projeto implementados.

## Compilando e executando com Maven (Caso não seja executado utilizando o IntelliJ)

1. Certifique-se de ter o Maven instalado e configurado no PATH do sistema.
2. No terminal, navegue até a pasta raiz do projeto (onde está o arquivo `pom.xml`).
3. Execute o comando abaixo para compilar o projeto:

```bash
mvn clean compile
```

4. Para executar o programa principal, utilize:

```bash
mvn exec:java -Dexec.mainClass="main.Main"
```

## Execução manual (sem Maven)

Caso não utilize Maven ou uma IDE, é possível executar o arquivo Main diretamente, porém não funcionará, pois o projeto utiliza de importações de libs externas pelo Maven

1. Navegue até a pasta `src/main`.
2. Compile o arquivo:

```bash
javac Main.java
```

3. Execute:

```bash
java Main
```

**OBS:** é conhecido que ao iniciar o executar o projeto, uma mensagem de erro 
aparece após "Abrindo conexão com o banco de dados...", isso se dá pelo fato de a dependencia do SQLite utilizado
tem outra biblioteca dependente de loggin, o org.slf4j, porém, se essa mensagem aparecer, não afeta no funcionamento do programa.

Mensagem de erro mencionada:
```
SLF4J: Failed to load class "org.slf4j.impl.StaticLoggerBinder".
SLF4J: Defaulting to no-operation (NOP) logger implementation
SLF4J: See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.
```


**Versão mínima recomendada do JDK: 11**
