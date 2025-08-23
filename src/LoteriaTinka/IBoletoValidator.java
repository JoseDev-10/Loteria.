package LoteriaTinka;

//Interface 1: Boleto
public interface IBoletoValidator {

    void validar(Boleto boleto) throws IllegalArgumentException;
}
