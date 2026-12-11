package strategy;

import model.SensorLeitura;

public class ModoSeguidorLinha implements ModoNavegacao {
    @Override
    public String getNome() {
        return "SEGUIDOR_LINHA_PID";
    }

    @Override
    public SensorLeitura calcularPasso(double distanciaAtual, int erroLinhaAtual, double bateriaAtual) {
        int basePwm = 175;
        int correcao = (int) (erroLinhaAtual * 1.4);
        int esq = Math.max(0, Math.min(255, basePwm + correcao));
        int dir = Math.max(0, Math.min(255, basePwm - correcao));
        return new SensorLeitura(distanciaAtual, erroLinhaAtual, bateriaAtual, esq, dir);
    }
}
