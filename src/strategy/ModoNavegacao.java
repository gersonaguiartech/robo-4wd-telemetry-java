package strategy;

import model.SensorLeitura;

public interface ModoNavegacao {
    String getNome();
    SensorLeitura calcularPasso(double distanciaAtual, int erroLinhaAtual, double bateriaAtual);
}
