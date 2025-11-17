package singleton;

import model.Estoque;
import model.Pedido;

import java.sql.*;

public class ConexaoBancoDeDados {
    private static ConexaoBancoDeDados instancia;
    private final String urlConexao;
    private final int timeoutConexao;
    private Connection conexao;

    private ConexaoBancoDeDados() {
        this.urlConexao = "jdbc:sqlite:./database/pedidos.db";
        this.timeoutConexao = 30;
        inicializarBancoDeDados();
    }

    private void inicializarBancoDeDados() {
        try {
            Class.forName("org.sqlite.JDBC");
            
            this.conexao = DriverManager.getConnection(urlConexao);
            this.conexao.setNetworkTimeout(null, timeoutConexao * 1000);
            
            System.out.println("\nConexão com SQLite estabelecida com sucesso!");
            criarTabelaPedidos();
            criarTabelaEstoque();
        } catch (ClassNotFoundException e) {
            System.err.println("Erro: Driver SQLite não encontrado. Adicione a dependência:");
            System.exit(0);
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            System.exit(0);
            e.printStackTrace();
        }
    }

    private void criarTabelaPedidos() {
        String sql = "CREATE TABLE IF NOT EXISTS pedidos (" +
                "id INTEGER PRIMARY KEY," +
                "valorTotal REAL NOT NULL," +
                "peso REAL NOT NULL," +
                "qtdPedido INTEGER NOT NULL," +
                "valorFrete REAL," +
                "status TEXT NOT NULL DEFAULT 'PENDENTE'," +
                "dataCriacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ");";
        
        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
            System.out.println("Tabela 'pedidos' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void criarTabelaEstoque() {
    String sql = "CREATE TABLE IF NOT EXISTS estoque (" +
        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
        "nomeProduto TEXT NOT NULL," +
        "quantidadeDisponivel INTEGER NOT NULL," +
        "preco REAL NOT NULL," +
        "codProduto TEXT UNIQUE NOT NULL," +
        "dataCriacao TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
        ");";
        
        try (Statement stmt = conexao.createStatement()) {
            stmt.execute(sql);
            inicializarEstoque();
            System.out.println("Tabela 'estoque' verificada/criada com sucesso!");
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabela de estoque: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void inicializarEstoque() {
    Estoque teste = buscarEstoquePorCodProduto("COD001");
        
        if (teste == null) {
            System.out.println("\nInicializando estoque com itens de exemplo...\n");
            
            salvarEstoque(new Estoque("Notebook Dell", 15, 2500.00f, "COD001"));
            salvarEstoque(new Estoque("Mouse Logitech", 50, 85.00f, "COD002"));
            salvarEstoque(new Estoque("Teclado Mecânico", 30, 350.00f, "COD003"));
            salvarEstoque(new Estoque("Monitor LG 24\"", 20, 950.00f, "COD004"));
            salvarEstoque(new Estoque("Webcam HD", 40, 200.00f, "COD005"));
            
            System.out.println("Estoque inicializado com sucesso!\n");
        }
    }

    public void salvarPedido(Pedido pedido) {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return;
        }

        String sql = "INSERT INTO pedidos (valorTotal, peso, qtdPedido, valorFrete, status) " +
                "VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setFloat(1, pedido.getValorTotal());
            pstmt.setFloat(2, pedido.getPeso());
            pstmt.setInt(3, pedido.getQtdPedido());
            pstmt.setDouble(4, pedido.getValorFrete() != null ? pedido.getValorFrete() : 0);
            pstmt.setString(5, pedido.getStatus() != null ? pedido.getStatus() : "PENDENTE");
            
            pstmt.executeUpdate();
            System.out.println("Pedido salvo com sucesso no banco: " + pedido.getId());
        } catch (SQLException e) {
            System.err.println("Erro ao salvar pedido: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void listarTodosPedidos() {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return;
        }

        String sql = "SELECT * FROM pedidos";
        
        try (Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n---------------------------- PEDIDOS REALIZADOS ----------------------------");
            int count = 0;
            while (rs.next()) {
                count++;
                System.out.println("ID: " + rs.getLong("id") + 
                                " | Valor: R$" + rs.getFloat("valorTotal") +
                                " | Status: " + rs.getString("status"));
            }
            if (count == 0) {
                System.out.println("Nenhum pedido encontrado.");
            }
            System.out.println("----------------------------------------------------------------------------\n");
        } catch (SQLException e) {
            System.err.println("Erro ao listar pedidos: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void salvarEstoque(Estoque estoque) {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return;
        }

        String sql = "INSERT INTO estoque (nomeProduto, quantidadeDisponivel, preco, codProduto) " +
                "VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setString(1, estoque.getNomeProduto());
            pstmt.setInt(2, estoque.getQuantidadeDisponivel());
            pstmt.setFloat(3, estoque.getPreco());
            pstmt.setString(4, estoque.getCodProduto());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao salvar item no estoque: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Estoque buscarEstoquePorCodProduto(String codProduto) {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return null;
        }

        String sql = "SELECT * FROM estoque WHERE codProduto = ?";
        
        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
                pstmt.setString(1, codProduto);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Estoque estoque = new Estoque(
                        rs.getLong("id"),
                        rs.getString("nomeProduto"),
                        rs.getInt("quantidadeDisponivel"),
                        rs.getFloat("preco"),
                        rs.getString("codProduto")
                    );
                    return estoque;
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar estoque: " + e.getMessage());
            e.printStackTrace();
        }
        
        return null;
    }


    public boolean verificarDisponibilidadeEstoque(String codProduto, Integer quantidadeSolicitada) {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return false;
        }

        Estoque estoque = buscarEstoquePorCodProduto(codProduto);

        if (estoque == null) {
            System.err.println("Produto com codProduto '" + codProduto + "' não encontrado no estoque!");
            return false;
        }

        if (estoque.getQuantidadeDisponivel() < quantidadeSolicitada) {
            System.err.println("Quantidade insuficiente! Disponível: " + estoque.getQuantidadeDisponivel() +
                             " | Solicitado: " + quantidadeSolicitada);
            return false;
        }

        return true;
    }

    public boolean deduzirEstoque(String codProduto, Integer quantidadeSolicitada) {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return false;
        }

        Estoque estoque = buscarEstoquePorCodProduto(codProduto);

        if (estoque == null) {
            System.err.println("Produto com codProduto '" + codProduto + "' não encontrado!");
            return false;
        }

        Integer novaQuantidade = estoque.getQuantidadeDisponivel() - quantidadeSolicitada;
        String sql = "UPDATE estoque SET quantidadeDisponivel = ? WHERE codProduto = ?";

        try (PreparedStatement pstmt = conexao.prepareStatement(sql)) {
            pstmt.setInt(1, novaQuantidade);
            pstmt.setString(2, codProduto);

            int linhasAtualizadas = pstmt.executeUpdate();
            if (linhasAtualizadas > 0) {
                System.out.println("Estoque deduzido! Produto: " + estoque.getNomeProduto() +
                                 " | Quantidade deduzida: " + quantidadeSolicitada + " | Novo estoque: " + novaQuantidade);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao deduzir estoque: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    public void listarTodoEstoque() {
        if (conexao == null) {
            System.err.println("Erro: Conexão com banco de dados não está aberta!");
            return;
        }

        String sql = "SELECT * FROM estoque";
        
        try (Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            System.out.println("\n------------------------ ESTOQUE ------------------------");
            int count = 0;
            while (rs.next()) {
                count++;
                System.out.println("Produto: " + rs.getString("nomeProduto") + 
                                 " | codProduto: " + rs.getString("codProduto") +
                                 " | Qtd: " + rs.getInt("quantidadeDisponivel") +
                                 " | Preço: R$" + rs.getFloat("preco"));
            }
            if (count == 0) {
                System.out.println("Nenhum produto no estoque.");
            }
            System.out.println("-------------------------------------------------------\n");
        } catch (SQLException e) {
            System.err.println("Erro ao listar estoque: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void fecharConexao(){
        if(instancia != null && instancia.conexao != null){
            try {
                instancia.conexao.close();
                System.out.println("\nConexão com o banco de dados fechada com sucesso!\n");
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public static ConexaoBancoDeDados getInstance() {
        if (instancia == null) {
            synchronized (ConexaoBancoDeDados.class) {
                if (instancia == null) {
                    System.out.println("\nAbrindo conexão com o banco de dados...");
                    instancia = new ConexaoBancoDeDados();
                }
            }
        }
        return instancia;
    }

    public String getUrlConexao() {
        return urlConexao;
    }

    public int getTimeoutConexao() {
        return timeoutConexao;
    }

}
