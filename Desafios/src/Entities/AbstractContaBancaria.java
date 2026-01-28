package Entities;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

abstract class AbstractContaBancaria {

    @Getter @Setter
    private double Saldo;
    @Getter @Setter
    private int Numeroconta;
    @Getter @Setter
    private int ClienteId;
    @Getter @Setter
    private Data DataAbertura;
}
