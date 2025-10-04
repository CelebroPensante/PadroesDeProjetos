/**
 * Questão 2 - Factory Pattern
 * 
 * Problema: Plataforma de pagamentos com diferentes meios
 * Padrão Escolhido: Factory Pattern
 * 
 * Justificativa: O Factory Pattern encapsula a criação de objetos e permite
 * instanciar dinamicamente processadores sem que o código principal conheça
 * detalhes da criação de cada tipo de pagamento.
 */

// Classe simples para resultado do pagamento
class ResultadoPagamento {
    private boolean sucesso;
    private String mensagem;
    private String transacaoId;
    
    public ResultadoPagamento(boolean sucesso, String mensagem, String transacaoId) {
        this.sucesso = sucesso;
        this.mensagem = mensagem;
        this.transacaoId = transacaoId;
    }
    
    public boolean isSucesso() { return sucesso; }
    public String getMensagem() { return mensagem; }
    public String getTransacaoId() { return transacaoId; }
    
    @Override
    public String toString() {
        return "Transacao: " + transacaoId + " | Sucesso: " + (sucesso ? "Sim" : "Nao") + " | " + mensagem;
    }
}

// Interface do Produto - Define o contrato para todos os processadores
interface ProcessadorPagamento {
    ResultadoPagamento processar(double valor, String dadosCliente);
    String getTipo();
}

// Produto Concreto 1 - Processador de Cartão de Crédito
class ProcessadorCartaoCredito implements ProcessadorPagamento {
    
    @Override
    public ResultadoPagamento processar(double valor, String dadosCliente) {
        String transacaoId = "CC" + System.currentTimeMillis();
        
        // Simula validação do cartão (sempre aprovado para simplicidade)
        return new ResultadoPagamento(true, 
            "Pagamento aprovado via cartao de credito", 
            transacaoId);
    }
    
    @Override
    public String getTipo() {
        return "Cartao de Credito";
    }
}

// Produto Concreto 2 - Processador de Boleto Bancário
class ProcessadorBoletoBancario implements ProcessadorPagamento {
    
    @Override
    public ResultadoPagamento processar(double valor, String dadosCliente) {
        String transacaoId = "BOL" + System.currentTimeMillis();
        
        // Boleto sempre é gerado com sucesso
        return new ResultadoPagamento(true, 
            "Boleto gerado com sucesso", 
            transacaoId);
    }
    
    @Override
    public String getTipo() {
        return "Boleto Bancario";
    }
}

// Produto Concreto 3 - Processador PIX
class ProcessadorPIX implements ProcessadorPagamento {
    
    @Override
    public ResultadoPagamento processar(double valor, String dadosCliente) {
        String transacaoId = "PIX" + System.currentTimeMillis();
        
        // PIX processado instantaneamente
        return new ResultadoPagamento(true, 
            "Pagamento PIX processado instantaneamente", 
            transacaoId);
    }
    
    @Override
    public String getTipo() {
        return "PIX";
    }
}

// Factory - Cria processadores baseado no tipo
class ProcessadorPagamentoFactory {
    
    /**
     * Método factory que cria o processador apropriado baseado no tipo
     * Este é o core do padrão - encapsula a lógica de criação
     */
    public static ProcessadorPagamento criarProcessador(String tipo) {
        switch (tipo.toUpperCase()) {
            case "CARTAO":
                return new ProcessadorCartaoCredito();
            case "BOLETO":
                return new ProcessadorBoletoBancario();
            case "PIX":
                return new ProcessadorPIX();
            default:
                throw new IllegalArgumentException("Tipo de pagamento nao suportado: " + tipo);
        }
    }
    
    /**
     * Método para listar tipos disponíveis
     */
    public static String[] getTiposDisponiveis() {
        return new String[]{"CARTAO", "BOLETO", "PIX"};
    }
}

// Contexto - Classe principal que usa o factory
class PlataformaPagamentos {
    
    public ResultadoPagamento processarPagamento(String tipoPagamento, double valor, String dadosCliente) {
        // O código principal não precisa conhecer como criar cada processador
        ProcessadorPagamento processador = ProcessadorPagamentoFactory.criarProcessador(tipoPagamento);
        
        System.out.println("Processando pagamento via " + processador.getTipo() + "...");
        System.out.println("Valor: R$ " + valor);
        
        return processador.processar(valor, dadosCliente);
    }
    
    public void exibirTiposDisponiveis() {
        System.out.println("Tipos de pagamento disponiveis:");
        String[] tipos = ProcessadorPagamentoFactory.getTiposDisponiveis();
        for (String tipo : tipos) {
            ProcessadorPagamento processador = ProcessadorPagamentoFactory.criarProcessador(tipo);
            System.out.println("- " + processador.getTipo());
        }
        System.out.println();
    }
}

public class Main2 {
    public static void main(String[] args) {
        System.out.println("=== Plataforma de Pagamentos ===");
        System.out.println("Padrao implementado: Factory Pattern");
        System.out.println();
        
        PlataformaPagamentos plataforma = new PlataformaPagamentos();
        
        // Exibir tipos disponíveis
        plataforma.exibirTiposDisponiveis();
        
        // Dados de exemplo
        String dadosCliente = "cliente@email.com";
        double[] valores = {100.0, 250.0, 75.50};
        String[] tipos = {"CARTAO", "BOLETO", "PIX"};
        
        // Processar diferentes tipos de pagamento
        for (int i = 0; i < tipos.length; i++) {
            System.out.println("--- Processamento " + (i + 1) + " ---");
            
            ResultadoPagamento resultado = plataforma.processarPagamento(
                tipos[i], valores[i], dadosCliente);
            
            System.out.println("Resultado: " + resultado);
            System.out.println();
        }
        
        // Demonstrar configuração dinâmica
        System.out.println("--- Configuracao Dinamica ---");
        String[] tiposConfigurados = {"PIX", "CARTAO", "BOLETO"};
        
        for (String tipoConfig : tiposConfigurados) {
            try {
                System.out.println("Criando processador para: " + tipoConfig);
                ProcessadorPagamento processador = 
                    ProcessadorPagamentoFactory.criarProcessador(tipoConfig);
                System.out.println("Processador criado: " + processador.getTipo());
                System.out.println();
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println();
            }
        }
        
        // Testando tipo inválido
        System.out.println("--- Teste com Tipo Invalido ---");
        try {
            plataforma.processarPagamento("BITCOIN", 100.0, dadosCliente);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }
        
    }
}
