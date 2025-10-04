/**
 * Questão 3 - Observer Pattern
 * 
 * Problema: Sistema de notificações para tópicos de notícias
 * Padrão Escolhido: Observer Pattern
 * 
 * Justificativa: O Observer Pattern permite que múltiplos leitores sejam
 * notificados automaticamente quando novas notícias são publicadas em
 * tópicos de interesse, sem controle manual.
 */

import java.util.ArrayList;
import java.util.List;

// Classe simples para representar uma notícia
class Noticia {
    private String titulo;
    private String autor;
    
    public Noticia(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }
    
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    
    @Override
    public String toString() {
        return titulo + " - " + autor;
    }
}

// Interface Observer - Define o contrato para observadores (leitores)
interface Observer {
    void receberNotificacao(String topico, Noticia noticia);
    String getNome();
}

// Interface Subject - Define o contrato para sujeitos (tópicos)
interface Subject {
    void inscreverLeitor(Observer observer);
    void cancelarInscricao(Observer observer);
    void notificarLeitores(Noticia noticia);
}

// Implementação concreta do Observer - Leitor
class Leitor implements Observer {
    private String nome;
    private String email;
    
    public Leitor(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }
    
    @Override
    public void receberNotificacao(String topico, Noticia noticia) {
        System.out.println("[" + nome + "] Notificacao recebida do topico '" + topico + "':");
        System.out.println("   Noticia: " + noticia);
        System.out.println("   Enviado para: " + email);
        System.out.println();
    }
    
    @Override
    public String getNome() {
        return nome;
    }
    
    public String getEmail() {
        return email;
    }
}

// Implementação concreta do Subject - Tópico de Notícias
class TopicoNoticias implements Subject {
    private String nomeTopico;
    private List<Observer> leitores;
    private List<Noticia> noticias;
    
    public TopicoNoticias(String nomeTopico) {
        this.nomeTopico = nomeTopico;
        this.leitores = new ArrayList<>();
        this.noticias = new ArrayList<>();
    }
    
    @Override
    public void inscreverLeitor(Observer observer) {
        if (!leitores.contains(observer)) {
            leitores.add(observer);
            System.out.println(observer.getNome() + " se inscreveu no topico '" + nomeTopico + "'");
        }
    }
    
    @Override
    public void cancelarInscricao(Observer observer) {
        if (leitores.remove(observer)) {
            System.out.println(observer.getNome() + " cancelou a inscricao no topico '" + nomeTopico + "'");
        }
    }
    
    @Override
    public void notificarLeitores(Noticia noticia) {
        System.out.println("Notificando " + leitores.size() + " leitores do topico '" + nomeTopico + "'...");
        System.out.println();
        
        for (Observer leitor : leitores) {
            leitor.receberNotificacao(nomeTopico, noticia);
        }
    }
    
    public void publicarNoticia(Noticia noticia) {
        noticias.add(noticia);
        System.out.println("Nova noticia publicada no topico '" + nomeTopico + "':");
        System.out.println("   " + noticia);
        System.out.println();
        
        // Notifica automaticamente todos os leitores inscritos
        notificarLeitores(noticia);
    }
    
    public String getNomeTopico() {
        return nomeTopico;
    }
    
    public int getTotalInscritos() {
        return leitores.size();
    }
}

public class Main3 {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Notificacoes de Noticias ===");
        System.out.println("Padrao implementado: Observer Pattern");
        System.out.println();
        
        // Criando tópicos
        TopicoNoticias topicoPolitica = new TopicoNoticias("Politica");
        TopicoNoticias topicoEsportes = new TopicoNoticias("Esportes");
        TopicoNoticias topicoTecnologia = new TopicoNoticias("Tecnologia");
        
        // Criando leitores
        Leitor leitor1 = new Leitor("Ana Silva", "ana@email.com");
        Leitor leitor2 = new Leitor("Carlos Santos", "carlos@email.com");
        Leitor leitor3 = new Leitor("Maria Oliveira", "maria@email.com");
        
        // Demonstrando inscrições
        System.out.println("--- Processo de Inscricoes ---");
        
        // Ana se interessa por Política e Tecnologia
        topicoPolitica.inscreverLeitor(leitor1);
        topicoTecnologia.inscreverLeitor(leitor1);
        
        // Carlos gosta de Esportes e Tecnologia
        topicoEsportes.inscreverLeitor(leitor2);
        topicoTecnologia.inscreverLeitor(leitor2);
        
        // Maria só quer Política
        topicoPolitica.inscreverLeitor(leitor3);
        
        System.out.println();
        
        // Publicando notícias e demonstrando notificações automáticas
        System.out.println("--- Publicacao de Noticias ---");
        
        // Notícia de Tecnologia (notifica Ana e Carlos)
        Noticia noticiaTech = new Noticia(
            "Nova versao do Java lancada", 
            "Tech Reporter"
        );
        topicoTecnologia.publicarNoticia(noticiaTech);
        
        // Notícia de Esportes (notifica apenas Carlos)
        Noticia noticiaEsporte = new Noticia(
            "Brasil vence na Copa do Mundo", 
            "Sports Writer"
        );
        topicoEsportes.publicarNoticia(noticiaEsporte);
        
        // Notícia de Política (notifica Ana e Maria)
        Noticia noticiaPolitica = new Noticia(
            "Nova lei aprovada no Congresso", 
            "Political Analyst"
        );
        topicoPolitica.publicarNoticia(noticiaPolitica);
        
        // Demonstrando cancelamento de inscrição
        System.out.println("--- Cancelamento de Inscricao ---");
        topicoPolitica.cancelarInscricao(leitor3);
        System.out.println();
        
        // Publicando mais uma notícia de política (apenas Ana recebe agora)
        Noticia noticiaPolitica2 = new Noticia(
            "Eleicoes municipais se aproximam", 
            "Election Reporter"
        );
        topicoPolitica.publicarNoticia(noticiaPolitica2);
        
        // Estatísticas finais
        System.out.println("=== Estatisticas Finais ===");
        System.out.println("Topico Politica: " + topicoPolitica.getTotalInscritos() + " inscritos");
        System.out.println("Topico Esportes: " + topicoEsportes.getTotalInscritos() + " inscritos");
        System.out.println("Topico Tecnologia: " + topicoTecnologia.getTotalInscritos() + " inscritos");
        
    }
}
