package core;

import model.SensorLeitura;
import strategy.ModoDesvioObstaculo;
import strategy.ModoNavegacao;
import strategy.ModoSeguidorLinha;
import java.util.Locale;
import java.util.Random;

public class Robo4WD {
    private ModoNavegacao modoAtual;
    private double bateria = 8.35; // Bateria 2S LiPo cheia
    private double distancia = 65.0;
    private int erroLinha = 0;
    private String ultimoComando = "AUTO";
    private final Random random = new Random();

    public Robo4WD() {
        this.modoAtual = new ModoSeguidorLinha();
    }

    public synchronized void alternarModo(String modo) {
        if ("OBSTACULO".equalsIgnoreCase(modo)) {
            this.modoAtual = new ModoDesvioObstaculo();
        } else {
            this.modoAtual = new ModoSeguidorLinha();
        }
        this.ultimoComando = "MODO_" + modo.toUpperCase();
    }

    public synchronized void executarComandoManual(String cmd) {
        this.ultimoComando = cmd.toUpperCase();
        if ("RECARREGAR".equalsIgnoreCase(cmd)) {
            this.bateria = 8.40;
        }
    }

    public synchronized String gerarEstadoJson() {
        distancia = Math.max(8.0, Math.min(120.0, distancia + (random.nextDouble() * 16.0 - 8.0)));
        erroLinha = Math.max(-40, Math.min(40, erroLinha + (random.nextInt(15) - 7)));
        bateria = Math.max(6.40, bateria - 0.005);

        SensorLeitura leitura = modoAtual.calcularPasso(distancia, erroLinha, bateria);
        return String.format(Locale.US,
            "{\"modo\":\"%s\",\"ultimoComando\":\"%s\",\"bateriaCritica\":%b,\"telemetria\":%s}",
            modoAtual.getNome(), ultimoComando, (bateria < 6.80), leitura.toJson());
    }
}

