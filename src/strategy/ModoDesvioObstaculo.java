package strategy;

import model.SensorLeitura;

public class ModoDesvioObstaculo implements ModoNavegacao {
    @Override
    public String getNome() {
        return "DESVIO_OBSTACULO_ULTRASSOM";
    }

    @Override
    public SensorLeitura calcularPasso(double distanciaAtual, int erroLinhaAtual, double bateriaAtual) {
        if (distanciaAtual < 22.0) {
            return new SensorLeitura(distanciaAtual, erroLinhaAtual, bateriaAtual, 190, -190);
        }
        return new SensorLeitura(distanciaAtual, erroLinhaAtual, bateriaAtual, 200, 200);
    }
}
