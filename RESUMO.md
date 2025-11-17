# Alunos:
    - Pedro Ambiel Maschietto RA23008811
    - Vinícius José da Silva RA23006169

# Estudo teórico dos padrões de projeto
Os padrões estudados representam soluções consolidadas para problemas comuns no desenvolvimento de software. Cada um possui características únicas, mas quando combinados adequadamente, formam uma base sólida para construção de sistemas robustos, flexíveis e de fácil manutenção.

A compreensão desses padrões permite que sejam criados arquiteturas mais eficientes, reduzindo, por exemplo, o acoplamento. Isso resulta em código mais limpo, testável e de facil evolução conforme as regras de negócio mudam.


### 1. Strategy (Comportamental)

#### Sobre o Padrão:
O padrão Strategy é um padrão comportamental que é usado para criar uma familia de algoritmos que se correlacionam, suas lógicas diferem, porém são intercambiaveis (possivel realizar a utilização de um ou outro no lugar), tornando o codigo expansível e dinamico. 

#### Cenário Real:
Imagine um sistema que deve calcular um desconto diferente para cada tipo de cliente (vip, normal, premium). Cada tipo de cliente possui sua própria lógica de cálculo baseada em fatores como valor do produto e tipo do cliente. Sem o padrão Strategy, seria necessário utilizar múltiplos `if-else` ou `switch-case`, tornando o código difícil de manter e expandir. Com o Strategy, cada tipo de cliente se torna uma estratégia separada que pode ser facilmente trocada ou adicionada sem modificar o código existente.

#### Estrutura:
A estrutura do padrão Strategy é composta por:
- **Interface Strategy**: Define o contrato comum que todas as estratégias concretas devem implementar.
- **Estratégias Concretas**: Classes que implementam a interface Strategy, cada uma com sua própria implementação do algoritmo.
- **Contexto**: Classe que mantém uma referência para a estratégia atual e delega a execução do algoritmo para ela.
- **Cliente**: Define qual estratégia será utilizada e a injeta no contexto.

---

### 2. Observer (Comportamental)

#### Sobre o Padrão:
O padrão Observer é um padrão de projeto comportamental que define uma dependência de um pra muitos entre objetos, de modo que quando um objeto muda de estado, todos os seus dependentes são notificados e atualizados automaticamente.

#### Cenário Real:
Exemplo de sistema de pedidos online onde, ao finalizar uma compra, é necessário executar várias ações: enviar e-mail de confirmação, enviar SMS ao cliente, notificar o estoque e emitir nota fiscal. Sem o padrão Observer, o código de processamento do pedido ficaria acoplado a todas essas funcionalidades. Com o Observer, o pedido apenas notifica seus observadores quando há uma mudança de estado, e cada observador executa sua ação específica de forma independente.

#### Estrutura:
A estrutura do padrão Observer é composta por:
- **Subject (Sujeito)**: Objeto observado que mantém uma lista de observadores e fornece métodos para adicionar, remover e notificar observadores.
- **Observer (Observador)**: Interface que define o método de atualização que será chamado quando o sujeito mudar de estado.
- **Observadores Concretos**: Classes que implementam a interface Observer e definem o comportamento específico quando são notificados.
- **Estado**: Informação mantida pelo Subject que, quando modificada, dispara as notificações.

---

### 3. Facade (Estrutural)

#### Sobre o Padrão:
O padrão Facade é um padrão de projeto estrutural que fornece uma interface simplificada para um conjunto complexo de classes, bibliotecas ou subsistemas. Ele atua como uma "fachada" que esconde a complexidade do sistema.

#### Cenário Real:
Exemplo de sistema de concessionária de veículos que envolve múltiplas operações complexas: verificar nivel do óleo, verificar nível da agua, checar combustível e apertar parafusos. Cada uma dessas operações pode envolver várias classes e lógicas complicadas. O padrão Facade cria uma interface única e simples que coordena todas essas operações internamente, permitindo que o cliente faça uma única chamada para avaliar o carro por completo, sem precisar conhecer todos os detalhes internos.

#### Estrutura:
A estrutura do padrão Facade é composta por:
- **Facade (Fachada)**: Classe que fornece uma interface simplificada e conhece quais classes do subsistema são responsáveis por cada requisição.
- **Subsistemas**: Conjunto de classes que implementam funcionalidades específicas e complexas, mas não têm conhecimento da existência da fachada.
- **Cliente**: Utiliza apenas a fachada, sem precisar interagir diretamente com as classes dos subsistemas.

---

### 4. Singleton (Criacional)

#### Sobre o Padrão:
O padrão Singleton é um padrão de projeto criacional que garante que uma classe tenha apenas uma única instância e fornece um ponto de acesso global a essa instância.

#### Cenário Real:
Considere uma aplicação que precisa manter uma conexão com o banco de dados. Criar múltiplas conexões seria custoso em termos de recursos e poderia causar problemas de sincronização. O padrão Singleton garante que apenas uma instância da classe de conexão seja criada e que todas as partes do sistema utilizem essa mesma instância, economizando recursos.

#### Estrutura:
A estrutura do padrão Singleton é composta por:
- **Construtor Privado**: Impede que outras classes criem novas instâncias usando o operador `new`.
- **Atributo Estático Privado**: Armazena a única instância da classe.
- **Método Estático Público**: Fornece acesso global à instância única, criando-a se ainda não existir ou retornando a existente.

---

## Iterações e Variações

### Strategy - Diferentes Implementações

#### Strategy com Enums
Em vez de criar classes separadas para cada estratégia, pode-se utilizar enums com métodos abstratos, tornando a implementação mais compacta para casos simples.

```java
public enum FreteStrategy {
    NORMAL { double calcular(double peso) { return peso * 5.0; } },
    EXPRESSO { double calcular(double peso) { return peso * 10.0; } },
    ECONOMICO { double calcular(double peso) { return peso * 2.5; } };
    
    abstract double calcular(double peso);
}
```

#### Strategy com Factory
Combinação do padrão Strategy com Factory para criar estratégias dinamicamente baseado em parâmetros.

```java
public class FreteFactory {
    public static CalculoFreteStrategy criar(String tipo) {
        switch(tipo) {
            case "normal": return new FreteNormal();
            case "expresso": return new FreteExpresso();
            default: return new FreteEconomico();
        }
    }
}
```
---

### Observer - Diferentes Implementações

#### Observer com Event Listeners
Implementação similar ao modelo de eventos do Java AWT/Swing, onde observadores são registrados como listeners.

```java
public interface PedidoListener {
    void onPedidoProcessado(PedidoEvent evento);
}
```

#### Observer com Anotações
Uso de anotações para marcar Observers, comum em frameworks modernos.

```java
@Subscribe
public void tratarPedido(PedidoEvent evento) {
}
```

---

### Facade - Diferentes Implementações

#### Facade com Múltiplas Interfaces
A fachada pode expor diferentes interfaces para diferentes tipos de clientes, simplificando o acesso.

```java
public class PedidoFacade {
    public void processarPedidoSimples(Pedido pedido) { }
    public void processarPedidoCompleto(Pedido pedido, Opcoes opcoes) { }
}
```
---

### Singleton - Formas Diferentes de Implementação

#### Eager Initialization
A instância é criada no momento do carregamento da classe.

```java
public class Singleton {
    private static final Singleton INSTANCE = new Singleton();
    private Singleton() {}
    public static Singleton getInstance() { return INSTANCE; }
}
```

#### Lazy Initialization
A instância é criada apenas quando solicitada pela primeira vez.

```java
public class Singleton {
    private static Singleton instance;
    private Singleton() {}
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

---

## Comparações

### Semelhanças e Diferença entre os Padrões

#### Strategy e Observer
- **São padrões comportamentais**: Focam em como objetos interagem e distribuem responsabilidades.
- **Implementação**: Utilizam interfaces e polimorfismo para permitir diferentes comportamentos.
- **Flexibilidade em tempo de execução**: Permitem mudanças de comportamento do código sem modificar o cliente.

#### Facade e Singleton
- **Simplificação**: Ambos simplificam o uso de recursos (Facade simplifica implementações complexas e Singleton simplifica o acesso a uma única instância).
- **Ponto de acesso centralizado**: Fornecem um ponto único de acesso (Facade para implementações complexas e Singleton para a instância).

#### Strategy e Facade
- **Encapsulamento**: Ambos encapsulam complexidade (Strategy encapsula algoritmos, Facade encapsula subsistemas).
- **Interface clara**: Fornecem interfaces bem definidas para os clientes.

#### Observer e Facade
- **Coordenação**: Ambos podem coordenar múltiplos objetos (Observer notifica múltiplos observadores, Facade coordena múltiplos subsistemas).

----

#### Strategy vs Observer
- **Propósito**: Strategy foca em trocar algoritmos e Observer foca em notificar mudanças de estado.
- **Direção da comunicação**: Strategy é invocado pelo cliente e Observer é notificado pelo subject.
- **Cardinalidade**: Strategy geralmente tem uma estratégia ativa por vez e Observer pode ter múltiplos observadores ativos.
- **Dependência**: No Strategy, o contexto conhece a estratégia e no Observer, o subject não precisa conhecer detalhes dos observadores.

#### Facade vs Singleton
- **Categoria**: Facade é estrutural e Singleton é criacional.
- **Propósito**: Facade simplifica interface de implementações complexas e Singleton controla instanciação.
- **Número de instâncias**: Facade pode ter múltiplas instâncias e Singleton garante apenas uma.
- **Escopo**: Facade gerencia implementações complexas e Singleton gerencia a si mesmo.

#### Strategy vs Facade
- **Nível de abstração**: Strategy trabalha com algoritmos individuais e Facade trabalha com subsistemas completos.
- **Flexibilidade**: Strategy permite trocar comportamento facilmente e Facade foca em simplificar, não em variar.
- **Cliente**: No Strategy, o cliente escolhe a estratégia e no Facade, o cliente não precisa conhecer as implementações complexas.

#### Observer vs Singleton
- **Categoria**: Observer é comportamental e Singleton é criacional.
- **Multiplicidade**: Observer envolve múltiplos objetos comunicando-se e Singleton envolve uma única instância.
- **Propósito**: Observer notifica mudanças e Singleton controla criação.

---

### Possíveis Combinações entre Padrões

#### 1. Strategy + Singleton
**Como funciona**: As estratégias podem ser implementadas como Singletons quando são stateless (não mantêm estado).

**Benefícios**:
- Economiza memória ao reutilizar a mesma instância da estratégia.
- Evita criação desnecessária de objetos idênticos.

**Exemplo de uso**: 
```java
public class FreteNormal implements CalculoFreteStrategy {
    private static FreteNormal instance;
    private FreteNormal() {}
    public static FreteNormal getInstance() {
        if (instance == null) instance = new FreteNormal();
        return instance;
    }
}
```

---

#### 2. Observer + Singleton
**Como funciona**: O sujeito observado pelo `Observer` pode ser implementado como Singleton quando deve haver apenas um ponto central de notificações.

**Benefícios**:
- Garante que todos os observadores estejam registrados no mesmo subject.
- Facilita o gerenciamento global de eventos.
- Evita inconsistências com múltiplos subjects.

**Exemplo de uso**: Sistema de log centralizado onde um único logger notifica múltiplos destinos.

---

#### 3. Facade + Strategy
**Como funciona**: A fachada pode utilizar diferentes estratégias internamente para variar seu comportamento sem expor essa complexidade ao cliente.

**Benefícios**:
- Permite que a fachada adapte seu comportamento baseado em contexto.
- Mantém a interface simples enquanto oferece flexibilidade interna.
- Cliente não precisa conhecer as estratégias, apenas a fachada.

**Exemplo de uso**: Uma fachada de processamento de pedidos que usa diferentes estratégias de frete baseado no tipo de cliente (vip, normal, premium).

```java
public class ProcessadorPedidoFacade {
    private CalculoFreteStrategy estrategiaFrete;
    
    public void processar(Pedido pedido) {
        if (pedido.isClienteVIP()) {
            estrategiaFrete = new FreteExpresso();
        } else {
            estrategiaFrete = new FreteNormal();
        }
        double valorFrete = estrategiaFrete.calcular(pedido);
    }
}
```

---

#### 4. Facade + Observer
**Como funciona**: A fachada pode atuar como subject, notificando observadores sobre eventos importantes que ocorrem durante operações complexas.

**Benefícios**:
- Permite monitoramento e reação a eventos sem expor a complexidade interna.
- Desacopla subsistemas dos observadores.
- Fachada coordena tanto operações quanto notificações.

**Exemplo de uso**: Fachada de processamento de pedidos que notifica observadores em cada etapa.

```java
public class ProcessadorPedidoFacade {
    private List<ObservadorPedido> observadores = new ArrayList<>();
    
    public void processar(Pedido pedido) {
        validarEstoque(pedido);
        notificarObservadores("Estoque validado");
        
        processarPagamento(pedido);
        notificarObservadores("Pagamento processado");
        
        gerarNotaFiscal(pedido);
        notificarObservadores("Nota fiscal gerada");
    }
}
```

---

### Como as Combinações Facilitam o Desenvolvimento de Sistemas

#### 1. Manutenibilidade
- **Separação de responsabilidades**: Cada padrão cuida de um aspecto específico.
- **Facilidade de localização de bugs**: Problemas são isolados em componentes específicos.
- **Código mais legível**: Estrutura clara e organizada.

#### 2. Extensibilidade
- **Adição de funcionalidades sem modificar código existente**: Novos observadores, estratégias ou subsistemas podem ser adicionados.
- **Princípio Open/Closed**: Aberto para extensão, fechado para modificação.
- **Redução de riscos**: Mudanças localizadas diminuem chances de introduzir bugs.

#### 3. Testabilidade
- **Componentes isolados**: Cada parte pode ser testada independentemente.
- **Mock objects**: Facilita criação de objetos simulados para testes.
- **Testes unitários mais simples**: Menos dependências para configurar.

#### 4. Reutilização
- **Componentes desacoplados**: Podem ser reutilizados em diferentes contextos.
- **Estratégias compartilhadas**: Mesma estratégia pode ser usada em diferentes partes do sistema.
- **Observadores genéricos**: Um observador pode servir múltiplos subjects.

#### 5. Escalabilidade
- **Performance otimizada**: Singleton evita criação excessiva de objetos pesados.
- **Processamento distribuído**: Observer permite processar notificações assincronamente.
- **Flexibilidade de infraestrutura**: Fácil adaptar para diferentes ambientes.

#### 6. Colaboração em Equipe
- **Interfaces claras**: Membros da equipe podem trabalhar em componentes diferentes simultaneamente.
- **Contratos bem definidos**: Reduz ambiguidade e facilita integração.
- **Documentação implícita**: A estrutura dos padrões serve como documentação.

#### 7. Adaptabilidade a Mudanças
- **Requisitos evolutivos**: Sistema se adapta facilmente a novos requisitos.
- **Múltiplas implementações**: Diferentes versões podem coexistir (útil para A/B testing).
- **Configuração dinâmica**: Comportamento pode ser alterado em tempo de execução.


----


# Justificativas detalhadas

Os padrões foram escolhidos inicialmente pela facilidade de implementação, assim como a curva de entendimento dos mesmos.

## Padrão Strategy

Foi escolhido para facilitar a lógica de calculo de frete. Por ser uma lógica já implementada antes, seria mais fácil para calcular e organizar em pequenos pedaços os fretes e, caso venha a ser necessário, a adição de um novo tipo de frete pode ser facilmente adicionado sem alteração em muitos locais do codigo e sem muitas repetições de estruturas de decisão no codigo. 

### Qual problema resolve:
A separação em Strategies possibilita o codigo a ser mais enxuto e conciso, significando que, o calculo poderia ser replicado em várias partes do codigo 
com `if-elses` ou `switch-cases` que poluiria o codigo, dificultando seu entendimento, 
para utiliza-lo não é necessário escrever as mesmas linhas de codigo, apenas indicar o frete desejado e chamar o metodo de calculo.

### Quais benefícios ele traz:
Promove os princípios de SOLID, simplificando e desacoplando complexidades estruturais do codigo. A classe Pedido, não sofrerá mudanças pois as estratégias 
de implementação ficam separadas da classe. Promove também a testabilidade do sistema, desde que, podemos testar singularmente cada tipo de frete. 
Permite tambem a dinamicidade do codigo, já que a troca de estratégia ocorrerá de forma automática sem a necessidade de alteração manual no codigo.

### Como o código seria diferente:
O codigo ficaria cheio de `if-elses` e/ou `switch-cases`

```java
public double calcularFrete() {
    if (tipoFrete.equals("NORMAL")) {
        return peso * 8.0;
    } else if (tipoFrete.equals("EXPRESSO")) {
        return peso * 15.0;
    } else if (tipoFrete.equals("ECONOMICO")) {
        return peso * 5.0;
    }
}
```

Esse bloco de codigo perpetuaria por todo o sistema, onde fosse necessário o calculo do frete, crescendo de forma exponencial toda vez que necessário a inclusão 
de nocos tipos de frete.

---

## Padrão Facade

Foi escolhido para facilitar a lógica de processar pedido deixando 'exposto' somente um método que abstrai todos os outros métodos necessários. 
As classes utilizadas como DeradorNotaFiscal, ProcessadorPagamento e ValidadorEstoque não possuem implementações 'reais' do caso, 
mas são cascas para explicar como realmente seria necessário um facade para conter todos os métodos necessários para processar o pedido. O Facade 
concentra todas as lógicas de processamento do pedido, aplicando a os processos de validação de estoque e geração de nota fiscal.

### Qual problema resolve:
Resolve problemas de acoplamento e possivel orquestração duplicada. Dessa forma, a classe responsável por criar o pedido e guia-lo pelo ciclo ate ser processado 
não precisa ter acoplado consigo as classes de emitir nota, processar pagamento e nem a validação de estoque, ficando concentrado numa só classe responsável 
por cuidar desses passos e tratar possíveis erros.

### Quais benefícios ele traz:
Desacoplamento de todas as pendencias de processamento do pedido (emitir nota, processar pagamento e validação de estoque). Melhora a manutenção caso necessário 
adicionar algum novo passo para finalizar o processamento do pedido. Promove o conceito de DRY, já que no codigo não será reproduzido várias vezes em partes 
distintas do codigo onde for necessário processar o pedido.

### Como o código seria diferente:

```java
public static void main(String[] args) {

    ValidadorEstoque validador = new ValidadorEstoque();
    ProcessadorPagamento processador = new ProcessadorPagamento();
    GeradorNotaFiscal gerador = new GeradorNotaFiscal();

    //...Logica anterior

    boolean processado = true

    if (!validador.verificarDisponibilidade(pedido)) {
        processado = false;
    }

    if (!processador.processar(pedido.getValorTotal())) {
        processado = false;
    }

    gerador.emitir(pedido);

    if (processado) {
        pedido.setStatus("PROCESSADO");
        conexao.salvarPedido(pedido);
    }
}

```
Esse código seria replicado em todos os lugares onde fossem processados pedidos, adicionando ainda mais linhas para controlar a validação referente 
ao sucesso do processamento antes de finalizar o pedido.


----

## Padrão Singleton

Padrão foi utilizado para criar uma classe responsável por uma conexão ao banco de dados e somente uma, para toda a aplicação. Cria uma unica instancia da classe de conexão do banco de dados, e durante a aplicação 
é instanciado somente no incio e utilizada durante toda a vida do sistema. Escolhido pois, em um cenário real, seria necessário persistir os dados do pedido criado, 
que a partir da instancia do banco de dados, facilitando a manuseabilidade e praticidade de se ter um ponto somente para acesso e manupulação do banco de dados.


### Qual problema resolve:
Resolve problemas de sincronização e recursos compartihados. O processo de solicitar uma conexão até o estabelecimento toda vez que fosse necessário criar um 
`new` de objeto de conexão poderia ser custoso da forma implementada, a conexão aberta é criada uma unica vez e utilizada até o fim do sistema. Tambem 
facilita o acesso ao banco de dados em qualquer local do sistema, ja que seu acesso é globalizado.

### Quais benefícios ele traz:
- Ponto de acesso global, não necessitando mais que sejam criados instâncias por todo cógido que necessitará usa-lo
- Evita infromações e dessinscronização de informações que deveriam ser unicas pelo sistema
- Só será realmente inicializado e alocado, caso seja solicitado pelo menos uma vez


### Como o código seria diferente:
Precisaríamos criar, em todas as ocorrencias que precisariamos do codigo, a instanciação do Banco de dados
```java
public class ConexaoBancoDeDados {

    private String url;
    private String usuario;
    private String senha;
    private final Integer timeoutConexao = 30;

    private ConexaoBancoDeDados(String url, String nome, String senha) {
        this.url = url;
        this.nome = nome;
        this.senha = senha;
        iniciarConexao();
    }

    //Resto da logica

}

public static void main(String[] args) {

    ConexaoBancoDeDados conexao = new ConexaoBancoDeDados("jdbc:postgres://localhost/public", "postgres", "postgres");

    //... Lógica anterior

    conexao.salvarPedido();

    conexao.fecharConexao();

}

```
Aqui, ilustramos a necessidade de se instanciar e recriar sempre o objeto de banco de dados, tendo lógica repetida de sempre precisar criar, utilizar o metodo necessário e finalizar a conexão,
pois se não fecharmos durante a abertura em um método por exemplo, criaremos conexões fantasmas que não são mais utilizadas e usam recursos para mante-las abertas
mas sem uso real.

----

## Padrão Observer

O padrão foi utilizado no projeto para executar ações especificas após a mudança de status do pedido fosse feita. Isso ajudou a centralizar em um ponto só do cogido quando seria necessário enviar as notficações.
Para o projeto utilizamos para enviar notificações de forma "automatica" toda vez que o status do nosso Pedido fosse alterado, assim, toda vez que fossem feitas alterações nesse parametro do Pedido,
as classes "observadoras" desse campo seriam chamadas para realizar as tarefas necessárias.

### Qual problema resolve:
Ele resolve problemas de acoplamento e de verificações continuas em codigo, pois agora as classes interessadas nas mudanças se "inscrevem" a produto para 
observarem continuamente se o status do mesmo foi alterado, e se alterado, é disparado os metodos relacionados a emissão de nota e envio de notificação. 
Sem essa observação passiva, as classes constantemente teriam que perguntar para alguem, possivelmente o banco de dados, se o status daquele pedido foi alterado 
e se sim realizar os procedimentos. Sem essa observação passiva, todos os observadores teriam que ser acoplado a classe principal e serem chamados de forma singular todas as 
vezes que o status alterasse.

### Quais benefícios ele traz:
- Desacoplamento, a classe de pedido não precisa saber de todos que querem observa-lo, mas sim somente uma lista de objetos do contrato que deve ser executado
- Manutenção, caso seja visualizado algum problema, não será preciso alterar a classe Pedido e nem outras classes que podem implementar esses observadores, somente altereamos a classe com o contrato
- Escalabilidade, caso seja necessário a criação de mais um observador, basta inscreve-lo ao sujeito sem a necessidade de reimplementar o bloco de codigo e nem alterar a estrutura geral dos sujeitos 

### Como o código seria diferente:
```java
public class Pedido {
    private AtualizadorEstoque estoque = new AtualizadorEstoque();
    private NotificadorEmail email = new NotificadorEmail();
    private NotificadorSMS sms = new NotificadorSMS();
    private String status;
    //...Outras variaveis

    //...Logica

    public void setStatus(String status){
        this.status = status;
        estoque.atualizar(this, status);
        email.enviar(this, status);
        sms.enviar(this, status);
    }
}
```
Aqui vemos que seria necessário instanciar todas as classes que querem observar o sujeito (Pedido) e ao realizar uma ação especifica precisariamos chamar 
um a um dos interessados que foram previamente acoplados a classe pedido, podendo criar codigos exponenciais que crescem indefinidamente de acordo com o total 
de observadores.
