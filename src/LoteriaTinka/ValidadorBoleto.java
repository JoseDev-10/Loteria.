package LoteriaTinka;

import java.util.Set;

//Implementamos de la Interface IBoletoValidator
public class ValidadorBoleto implements IBoletoValidator{

    @Override
    public void validar(Boleto boleto) throws IllegalArgumentException{ //Utilizar throw new ilegalargumentexception es una forma eficaz de validar los argumentos de entrada y garantizar que los métodos se usan correctamente.
        Set<Integer> nums = boleto.getNumeros();
        //Condicional
        if(nums.size() != ConstantesJuego.NUMEROS_POR_BOLETO){
            throw new IllegalArgumentException("El boleto debe tener exactamente "+
                    ConstantesJuego.NUMEROS_POR_BOLETO + " números únicos.");
        }
        //Bucle
        for (Integer n : nums) {
            if(n < ConstantesJuego.MIN || n > ConstantesJuego.MAX){
                throw new IllegalArgumentException("El número esta fuera de rango: "+ n +
                        "(permitido " + ConstantesJuego.MIN + "-" + ConstantesJuego.MAX + ")");
            }
        }
    }
}
