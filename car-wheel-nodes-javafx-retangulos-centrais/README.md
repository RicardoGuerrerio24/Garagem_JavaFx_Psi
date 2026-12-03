# Circuito dos Nodes — JavaFX + MVC

Aplicação desktop JavaFX para visualizar as três rodas e os Nodes que se movimentam simultaneamente. A aplicação mantém a lógica das listas ligadas, mas substitui a saída ASCII por uma interface gráfica.

## MVC

```text
Model      -> Node, Car, VehicleType, Wheel, WheelSystem, LinkedNodeCircuit
View       -> MainView, ControlPanelView, CircuitView, WheelGraphic, styles.css
Controller -> MainController
App        -> Main
```

- **Model** guarda os dados e a regra de movimento.
- **View** cria as cenas, rodas, etiquetas, botões e formulário.
- **Controller** reage aos cliques, regista veículos, atualiza a View e inicia a animação.

## Regra de agregação visual

`MainView` junta o `ControlPanelView` e o `CircuitView`. O `CircuitView` junta três objetos `WheelGraphic` e as etiquetas dos Nodes. Assim, cada objeto visual tem responsabilidade própria e existe um objeto agregador para formar a interface completa.

## Formulário de veículos

O painel permite indicar:

- modelo;
- marca;
- tipo: Carro, Mota ou Barco.

Ao clicar em **Registar veículo**, a classe `Car` gera automaticamente uma matrícula aleatória no formato `AB-12-CD` e o veículo é colocado no primeiro Node livre. A lista do painel mostra tipo, marca, modelo e matrícula.

## Movimento

`LinkedNodeCircuit` continua a ser uma lista circular duplamente ligada. Em cada rotação, o estado é copiado antes de qualquer alteração, garantindo que todos os Nodes se movimentam simultaneamente. As duas entradas de `2` e `A1` podem ficar ocupadas ao mesmo tempo; a View mostra colisões como `Mota & A4`.

## Execução

Requisitos: JDK 21 e Maven.

```bash
mvn clean compile
mvn javafx:run
```

Também é possível executar pela classe `app.Main` a partir de uma IDE com suporte para Maven e JavaFX.
