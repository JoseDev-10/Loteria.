package LoteriaTinka;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//Implementamos de la interface ICalculadoraPremios
public class CalculadoraPremios implements ICalculadoraPremios{

    //Implementamos
    @Override
    public Map<Boleto, Premio> calcularPremios(List<Boleto> boletos, ResultadoSorteo resultado) {
        //Mapeamos el boleto y el premio según el resultado
        Map<Boleto, Premio> mapa = new LinkedHashMap<>();
        for (Boleto b : boletos) {
            Premio p = evaluarBoleto(b, resultado);
            mapa.put(b, p);
        }
        return mapa;
    }

    //Método para evaluar el boleto
    private Premio evaluarBoleto(Boleto b, ResultadoSorteo r) {
        int aciertos = 0;
        for (Integer n : b.getNumeros()) {
            if (r.getGanadores().contains(n)) aciertos++;
        }
        boolean tieneComodin = ConstantesJuego.USA_COMODIN && r.getComodin() != null && b.getNumeros().contains(r.getComodin());

        // Reglas previamente establecidas
        if (aciertos == 6) return Premio.SEIS_ACIERTOS;
        if (aciertos == 5 && tieneComodin) return Premio.CINCO_MAS_EL_COMODIN;
        if (aciertos == 5) return Premio.CINCO_ACIERTOS;
        if (aciertos == 4) return Premio.CUATRO_ACIERTOS;
        if (aciertos == 3) return Premio.TRES_ACIERTOS;
        return Premio.SIN_PREMIO;
    }
}
