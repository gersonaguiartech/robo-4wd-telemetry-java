package model;

import java.util.Locale;

public class SensorLeitura {
    private final double distanciaCm;
    private final int erroLinha;
    private final double tensaoBateria;
    private final int pwmEsquerdo;
    private final int pwmDireito;

    public SensorLeitura(double distanciaCm, int erroLinha, double tensaoBateria, int pwmEsquerdo, int pwmDireito) {
        this.distanciaCm = distanciaCm;
        this.erroLinha = erroLinha;
        this.tensaoBateria = tensaoBateria;
        this.pwmEsquerdo = pwmEsquerdo;
        this.pwmDireito = pwmDireito;
    }

    public String toJson() {
        return String.format(Locale.US,
            "{\"distanciaCm\":%.1f,\"erroLinha\":%d,\"tensaoBateria\":%.2f,\"pwmEsquerdo\":%d,\"pwmDireito\":%d}",
            distanciaCm, erroLinha, tensaoBateria, pwmEsquerdo, pwmDireito);
    }
}
