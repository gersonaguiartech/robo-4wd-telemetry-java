# Simulador & Telemetria de Robô 4WD (Java POO)

Projeto desenvolvido em **Java puro** aplicando **Programação Orientada a Objetos** (Interfaces, Polimorfismo com Padrão *Strategy*, Encapsulamento) e servidor HTTP nativo (`com.sun.net.httpserver`) para simular a telemetria de um chassi robótico 4WD com bateria LiPo 2S, sensor ultrassónico e seguidor de linha.

## Arquitetura
- `src/model/SensorLeitura.java`: Encapsula as leituras dos sensores e os valores de PWM dos motores.
- `src/strategy/`: Interface `ModoNavegacao` e implementações polimórficas (`ModoSeguidorLinha` e `ModoDesvioObstaculo`).
- `src/core/Robo4WD.java`: Controlador de estado e simulação de descarga da bateria LiPo 2S.
- `src/api/TelemetriaServer.java`: Servidor REST nativo na porta `8085`.
- `web/index.html`: Painel web de telemetria em tempo real.

## Como Compilar e Executar
```bash
javac -d out src/model/*.java src/strategy/*.java src/core/*.java src/api/*.java
java -cp out api.TelemetriaServer
```
Acesse `http://localhost:8085` no navegador.

## Proteção de Bateria LiPo 2S
- O controlador monitoriza automaticamente a tensão da bateria e sinaliza ateriaCritica: true quando abaixo de **6.80 V**.


## Odometria e Cinemática
- Calcula velocidade linear estimada (elocidadeCms) proporcional à tensão da bateria LiPo 2S e acumula a distância percorrida (odometroCm) com opção de reset via API (Closes #3).

