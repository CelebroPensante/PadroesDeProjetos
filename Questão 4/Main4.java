/**
 * Questão 4 - Decorator Pattern
 * 
 * Problema: Sistema de relatórios com funcionalidades opcionais
 * Padrão Escolhido: Decorator Pattern
 * 
 * Justificativa: O Decorator Pattern permite adicionar funcionalidades
 * opcionais de forma flexível, sem alterar o código existente do 
 * relatório básico, seguindo o princípio aberto/fechado.
 */

import java.util.List;
import java.util.ArrayList;

// Classe simples para pedidos
class Pedido {
    private String id;
    private String cliente;
    private double valor;
    
    public Pedido(String id, String cliente, double valor) {
        this.id = id;
        this.cliente = cliente;
        this.valor = valor;
    }
    
    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public double getValor() { return valor; }
    
    @Override
    public String toString() {
        return String.format("Pedido %s - %s - R$ %.2f", id, cliente, valor);
    }
}

// Interface Component - Define a interface básica para relatórios
interface RelatorioVendas {
    String gerar();
}

// Concrete Component - Relatório básico (sem funcionalidades extras)
class RelatorioBasico implements RelatorioVendas {
    private List<Pedido> pedidos;
    
    public RelatorioBasico(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
    
    @Override
    public String gerar() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO BÁSICO DE VENDAS ===\n");
        relatorio.append("Lista de Pedidos:\n");
        
        for (Pedido pedido : pedidos) {
            relatorio.append("- ").append(pedido).append("\n");
        }
        
        relatorio.append("Total de pedidos: ").append(pedidos.size()).append("\n\n");
        return relatorio.toString();
    }
    
    public List<Pedido> getPedidos() {
        return pedidos;
    }
}

// Base Decorator - Mantém referência ao componente
abstract class RelatorioDecorator implements RelatorioVendas {
    protected RelatorioVendas relatorio;
    
    public RelatorioDecorator(RelatorioVendas relatorio) {
        this.relatorio = relatorio;
    }
    
    @Override
    public String gerar() {
        return relatorio.gerar();
    }
}

// Decorator Concreto 1 - Adiciona estatísticas de faturamento
class ComEstatisticas extends RelatorioDecorator {
    
    public ComEstatisticas(RelatorioVendas relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        String relatorioBase = super.gerar();
        return relatorioBase + gerarEstatisticas();
    }
    
    private String gerarEstatisticas() {
        List<Pedido> pedidos = obterPedidos();
        
        double valorTotal = pedidos.stream().mapToDouble(Pedido::getValor).sum();
        double valorMedio = pedidos.isEmpty() ? 0 : valorTotal / pedidos.size();
        double maiorVenda = pedidos.stream().mapToDouble(Pedido::getValor).max().orElse(0);
        
        return String.format("""
            --- ESTATÍSTICAS DE FATURAMENTO ---
            Faturamento Total: R$ %.2f
            Ticket Médio: R$ %.2f
            Maior Venda: R$ %.2f
            
            """, valorTotal, valorMedio, maiorVenda);
    }
    
    private List<Pedido> obterPedidos() {
        // Percorre a cadeia de decorators até encontrar o RelatorioBasico
        RelatorioVendas atual = this.relatorio;
        while (atual instanceof RelatorioDecorator) {
            atual = ((RelatorioDecorator) atual).relatorio;
        }
        return ((RelatorioBasico) atual).getPedidos();
    }
}

// Decorator Concreto 2 - Adiciona gráfico simples
class ComGrafico extends RelatorioDecorator {
    
    public ComGrafico(RelatorioVendas relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        String relatorioBase = super.gerar();
        return relatorioBase + gerarGrafico();
    }
    
    private String gerarGrafico() {
        List<Pedido> pedidos = obterPedidos();
        
        StringBuilder grafico = new StringBuilder();
        grafico.append("--- GRÁFICO DE VENDAS ---\n");
        
        // Gráfico simples baseado no valor dos pedidos
        for (Pedido pedido : pedidos) {
            int barras = (int) (pedido.getValor() / 100); // 1 barra para cada R$ 100
            grafico.append(String.format("%-12s |", pedido.getId()));
            grafico.append("█".repeat(Math.max(1, barras)));
            grafico.append(String.format(" R$ %.2f\n", pedido.getValor()));
        }
        
        grafico.append("\n");
        return grafico.toString();
    }
    
    private List<Pedido> obterPedidos() {
        RelatorioVendas atual = this.relatorio;
        while (atual instanceof RelatorioDecorator) {
            atual = ((RelatorioDecorator) atual).relatorio;
        }
        return ((RelatorioBasico) atual).getPedidos();
    }
}

// Decorator Concreto 3 - Adiciona exportação PDF (simulada)
class ComExportacaoPDF extends RelatorioDecorator {
    
    public ComExportacaoPDF(RelatorioVendas relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        String relatorioBase = super.gerar();
        return relatorioBase + simularExportacaoPDF();
    }
    
    private String simularExportacaoPDF() {
        return """
            --- EXPORTAÇÃO PDF ---
            Gerando arquivo PDF...
            Arquivo salvo: relatorio_vendas.pdf
            Export concluído com sucesso!
            
            """;
    }
}

public class Main4 {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Relatórios de Vendas ===");
        System.out.println("Padrão implementado: Decorator Pattern\n");
        
        // Dados de exemplo
        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(new Pedido("001", "João Silva", 150.00));
        pedidos.add(new Pedido("002", "Maria Santos", 300.50));
        pedidos.add(new Pedido("003", "Pedro Costa", 75.25));
        pedidos.add(new Pedido("004", "Ana Oliveira", 500.00));
        pedidos.add(new Pedido("005", "Carlos Lima", 250.75));
        
        // 1. Relatório básico (sem funcionalidades extras)
        System.out.println("1 RELATÓRIO BÁSICO:");
        RelatorioVendas relatorioBasico = new RelatorioBasico(pedidos);
        System.out.println(relatorioBasico.gerar());
        
        // 2. Adicionando estatísticas (primeira funcionalidade opcional)
        System.out.println("2 RELATÓRIO + ESTATÍSTICAS:");
        RelatorioVendas comStats = new ComEstatisticas(new RelatorioBasico(pedidos));
        System.out.println(comStats.gerar());
        
        // 3. Adicionando gráfico (segunda funcionalidade opcional)
        System.out.println("3 RELATÓRIO + GRÁFICO:");
        RelatorioVendas comGrafico = new ComGrafico(new RelatorioBasico(pedidos));
        System.out.println(comGrafico.gerar());
        
        // 4. Combinando múltiplas funcionalidades
        System.out.println("4 RELATÓRIO COMPLETO (Básico + Stats + Gráfico + PDF):");
        RelatorioVendas relatorioCompleto = new ComExportacaoPDF(
            new ComGrafico(
                new ComEstatisticas(
                    new RelatorioBasico(pedidos)
                )
            )
        );
        System.out.println(relatorioCompleto.gerar());
        
    }
}
