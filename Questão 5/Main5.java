/**
 * Questão 5 - Prototype Pattern
 * 
 * Problema: Sistema de modelos de documentos personalizáveis
 * Padrão Escolhido: Prototype Pattern
 * 
 * Justificativa: O Prototype Pattern permite criar novos objetos copiando 
 * instâncias existentes (protótipos), evitando recriar toda a estrutura
 * do documento do zero e permitindo personalização rápida.
 */

// Interface Prototype - Define o contrato para clonagem
interface DocumentoPrototype {
    DocumentoPrototype clonar();
    void personalizarCores(String corPrimaria, String corSecundaria);
    void personalizarFonte(String fonte);
    void personalizarLogotipo(String logotipo);
    String gerar();
}

// Modelo de Currículo
class Curriculo implements DocumentoPrototype {
    private String corPrimaria;
    private String corSecundaria;
    private String fonte;
    private String logotipo;
    
    public Curriculo() {
        // Configuração padrão
        this.corPrimaria = "Azul";
        this.corSecundaria = "Cinza";
        this.fonte = "Arial";
        this.logotipo = "logo_padrao.png";
    }
    
    // Construtor para clonagem
    private Curriculo(Curriculo original) {
        this.corPrimaria = original.corPrimaria;
        this.corSecundaria = original.corSecundaria;
        this.fonte = original.fonte;
        this.logotipo = original.logotipo;
    }
    
    @Override
    public DocumentoPrototype clonar() {
        return new Curriculo(this);
    }
    
    @Override
    public void personalizarCores(String corPrimaria, String corSecundaria) {
        this.corPrimaria = corPrimaria;
        this.corSecundaria = corSecundaria;
    }
    
    @Override
    public void personalizarFonte(String fonte) {
        this.fonte = fonte;
    }
    
    @Override
    public void personalizarLogotipo(String logotipo) {
        this.logotipo = logotipo;
    }
    
    @Override
    public String gerar() {
        return String.format("""
            === CURRÍCULO PROFISSIONAL ===
            Cor Primária: %s
            Cor Secundária: %s
            Fonte: %s
            Logotipo: %s
            
            [Seções do Currículo]
            - Dados Pessoais
            - Experiência Profissional
            - Formação Acadêmica
            - Habilidades
            """, corPrimaria, corSecundaria, fonte, logotipo);
    }
}

// Modelo de Proposta Comercial
class PropostaComercial implements DocumentoPrototype {
    private String corPrimaria;
    private String corSecundaria;
    private String fonte;
    private String logotipo;
    
    public PropostaComercial() {
        // Configuração padrão
        this.corPrimaria = "Verde";
        this.corSecundaria = "Dourado";
        this.fonte = "Calibri";
        this.logotipo = "logo_empresa.png";
    }
    
    // Construtor para clonagem
    private PropostaComercial(PropostaComercial original) {
        this.corPrimaria = original.corPrimaria;
        this.corSecundaria = original.corSecundaria;
        this.fonte = original.fonte;
        this.logotipo = original.logotipo;
    }
    
    @Override
    public DocumentoPrototype clonar() {
        return new PropostaComercial(this);
    }
    
    @Override
    public void personalizarCores(String corPrimaria, String corSecundaria) {
        this.corPrimaria = corPrimaria;
        this.corSecundaria = corSecundaria;
    }
    
    @Override
    public void personalizarFonte(String fonte) {
        this.fonte = fonte;
    }
    
    @Override
    public void personalizarLogotipo(String logotipo) {
        this.logotipo = logotipo;
    }
    
    @Override
    public String gerar() {
        return String.format("""
            === PROPOSTA COMERCIAL ===
            Cor Primária: %s
            Cor Secundária: %s
            Fonte: %s
            Logotipo: %s
            
            [Seções da Proposta]
            - Apresentação da Empresa
            - Escopo do Projeto
            - Cronograma e Investimento
            """, corPrimaria, corSecundaria, fonte, logotipo);
    }
}

// Modelo de Relatório
class Relatorio implements DocumentoPrototype {
    private String corPrimaria;
    private String corSecundaria;
    private String fonte;
    private String logotipo;
    
    public Relatorio() {
        // Configuração padrão
        this.corPrimaria = "Roxo";
        this.corSecundaria = "Turquesa";
        this.fonte = "Times New Roman";
        this.logotipo = "logo_corporativo.png";
    }
    
    // Construtor para clonagem
    private Relatorio(Relatorio original) {
        this.corPrimaria = original.corPrimaria;
        this.corSecundaria = original.corSecundaria;
        this.fonte = original.fonte;
        this.logotipo = original.logotipo;
    }
    
    @Override
    public DocumentoPrototype clonar() {
        return new Relatorio(this);
    }
    
    @Override
    public void personalizarCores(String corPrimaria, String corSecundaria) {
        this.corPrimaria = corPrimaria;
        this.corSecundaria = corSecundaria;
    }
    
    @Override
    public void personalizarFonte(String fonte) {
        this.fonte = fonte;
    }
    
    @Override
    public void personalizarLogotipo(String logotipo) {
        this.logotipo = logotipo;
    }
    
    @Override
    public String gerar() {
        return String.format("""
            === RELATÓRIO EXECUTIVO ===
            Cor Primária: %s
            Cor Secundária: %s
            Fonte: %s
            Logotipo: %s
            
            [Seções do Relatório]
            - Sumário Executivo
            - Resultados e Conclusões
            - Recomendações
            """, corPrimaria, corSecundaria, fonte, logotipo);
    }
}

public class Main5 {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Modelos de Documentos ===");
        System.out.println("Padrão implementado: Prototype Pattern\n");
        
        // Protótipos originais (modelos base)
        DocumentoPrototype modeloCurriculo = new Curriculo();
        DocumentoPrototype modeloProposta = new PropostaComercial();
        DocumentoPrototype modeloRelatorio = new Relatorio();
        
        System.out.println("--- DOCUMENTOS ORIGINAIS ---");
        System.out.println("1. Currículo Original:");
        System.out.println(modeloCurriculo.gerar());
        
        System.out.println("2. Proposta Original:");
        System.out.println(modeloProposta.gerar());
        
        System.out.println("3. Relatório Original:");
        System.out.println(modeloRelatorio.gerar());
        
        System.out.println("\n--- CLONAGEM E PERSONALIZAÇÃO ---");
        
        // Criando cópias personalizadas para cliente específico
        System.out.println("Personalizando documentos para Cliente ABC:\n");
        
        // 1. Currículo personalizado
        DocumentoPrototype curriculoPersonalizado = modeloCurriculo.clonar();
        curriculoPersonalizado.personalizarCores("Vermelho", "Preto");
        curriculoPersonalizado.personalizarFonte("Helvetica");
        curriculoPersonalizado.personalizarLogotipo("logo_cliente_abc.png");
        
        System.out.println("1. Currículo Personalizado:");
        System.out.println(curriculoPersonalizado.gerar());
        
        // 2. Proposta personalizada
        DocumentoPrototype propostaPersonalizada = modeloProposta.clonar();
        propostaPersonalizada.personalizarCores("Azul Marinho", "Prata");
        propostaPersonalizada.personalizarFonte("Roboto");
        propostaPersonalizada.personalizarLogotipo("logo_cliente_abc.png");
        
        System.out.println("2. Proposta Personalizada:");
        System.out.println(propostaPersonalizada.gerar());
        
        // 3. Relatório personalizado
        DocumentoPrototype relatorioPersonalizado = modeloRelatorio.clonar();
        relatorioPersonalizado.personalizarCores("Verde Escuro", "Laranja");
        relatorioPersonalizado.personalizarFonte("Montserrat");
        relatorioPersonalizado.personalizarLogotipo("logo_cliente_abc.png");
        
        System.out.println("3. Relatório Personalizado:");
        System.out.println(relatorioPersonalizado.gerar());
        
    }
}
