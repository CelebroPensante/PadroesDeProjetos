/**
 * QUESTÃO 1 - PADRÃO STRATEGY
 * 
 * Justificativa: O padrão Strategy é ideal para este cenário pois permite
 * encapsular diferentes algoritmos de cálculo de tarifas (terrestre, aéreo, marítimo)
 * em classes separadas, permitindo que sejam intercambiáveis e tratados de forma genérica.
 * 
 * Cada modalidade de transporte tem suas próprias regras específicas, mas podem
 * ser usadas através de uma interface comum, respeitando o princípio aberto/fechado.
 */

// Interface Strategy - define o contrato comum para cálculo de tarifas
interface CalculadoraTarifa {
    double calcular(double parametro1, double parametro2);
    String getTipo();
}

// Strategy Concreta - Transporte Terrestre (baseado em distância)
class TransporteTerrestre implements CalculadoraTarifa {
    private static final double TARIFA_POR_KM = 2.5;
    
    @Override
    public double calcular(double distanciaKm, double peso) {
        // Terrestre considera distância + taxa adicional por peso
        return (distanciaKm * TARIFA_POR_KM) + (peso * 0.1);
    }
    
    @Override
    public String getTipo() {
        return "Transporte Terrestre";
    }
}

// Strategy Concreta - Transporte Aéreo (baseado principalmente no peso)
class TransporteAereo implements CalculadoraTarifa {
    private static final double TARIFA_POR_KG = 8.0;
    private static final double TAXA_FIXA_AEREO = 50.0;
    
    @Override
    public double calcular(double distanciaKm, double pesoKg) {
        // Aéreo considera peso como fator principal + taxa fixa
        return TAXA_FIXA_AEREO + (pesoKg * TARIFA_POR_KG) + (distanciaKm * 0.02);
    }
    
    @Override
    public String getTipo() {
        return "Transporte Aéreo";
    }
}

// Strategy Concreta - Transporte Marítimo (volume e distância)
class TransporteMaritimo implements CalculadoraTarifa {
    private static final double TARIFA_POR_KM_MARITIMO = 1.2;
    private static final double TAXA_PORTUARIA = 30.0;
    
    @Override
    public double calcular(double distanciaKm, double volume) {
        // Marítimo considera distância e volume + taxa portuária
        return TAXA_PORTUARIA + (distanciaKm * TARIFA_POR_KM_MARITIMO) + (volume * 5.0);
    }
    
    @Override
    public String getTipo() {
        return "Transporte Marítimo";
    }
}

// Context - Classe que utiliza as strategies
class CalculadoraLogistica {
    private CalculadoraTarifa calculadora;
    
    public CalculadoraLogistica(CalculadoraTarifa calculadora) {
        this.calculadora = calculadora;
    }
    
    // Permite trocar a strategy em runtime
    public void setCalculadora(CalculadoraTarifa calculadora) {
        this.calculadora = calculadora;
    }
    
    public double calcularTarifa(double parametro1, double parametro2) {
        return calculadora.calcular(parametro1, parametro2);
    }
    
    public String getTipoTransporte() {
        return calculadora.getTipo();
    }
}

// Classe principal para demonstração
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CÁLCULO DE TARIFAS DE LOGÍSTICA ===\n");
        
        // Dados do exemplo
        double distancia = 500.0; // km
        double peso = 100.0;      // kg
        double volume = 50.0;     // m³
        
        // Testando transporte terrestre
        CalculadoraLogistica logistica = new CalculadoraLogistica(new TransporteTerrestre());
        double tarifaTerrestre = logistica.calcularTarifa(distancia, peso);
        System.out.println(logistica.getTipoTransporte() + ":");
        System.out.println("Distância: " + distancia + "km, Peso: " + peso + "kg");
        System.out.println("Tarifa: R$ " + String.format("%.2f", tarifaTerrestre));
        System.out.println();
        
        // Mudando para transporte aéreo
        logistica.setCalculadora(new TransporteAereo());
        double tarifaAerea = logistica.calcularTarifa(distancia, peso);
        System.out.println(logistica.getTipoTransporte() + ":");
        System.out.println("Distância: " + distancia + "km, Peso: " + peso + "kg");
        System.out.println("Tarifa: R$ " + String.format("%.2f", tarifaAerea));
        System.out.println();
        
        // Mudando para transporte marítimo
        logistica.setCalculadora(new TransporteMaritimo());
        double tarifaMaritima = logistica.calcularTarifa(distancia, volume);
        System.out.println(logistica.getTipoTransporte() + ":");
        System.out.println("Distância: " + distancia + "km, Volume: " + volume + "m³");
        System.out.println("Tarifa: R$ " + String.format("%.2f", tarifaMaritima));
        System.out.println();
        
        // Comparativo
        System.out.println("=== COMPARATIVO DE PREÇOS ===");
        System.out.println("Terrestre: R$ " + String.format("%.2f", tarifaTerrestre));
        System.out.println("Aéreo: R$ " + String.format("%.2f", tarifaAerea));
        System.out.println("Marítimo: R$ " + String.format("%.2f", tarifaMaritima));
        
        // Determinando a opção mais econômica
        double menorTarifa = Math.min(Math.min(tarifaTerrestre, tarifaAerea), tarifaMaritima);
        String opcaoEconomica = "";
        if (menorTarifa == tarifaTerrestre) opcaoEconomica = "Terrestre";
        else if (menorTarifa == tarifaAerea) opcaoEconomica = "Aéreo";
        else opcaoEconomica = "Marítimo";
        
        System.out.println("Opção mais econômica: " + opcaoEconomica + " (R$ " + String.format("%.2f", menorTarifa) + ")");
    }
}