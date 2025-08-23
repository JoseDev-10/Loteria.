package LoteriaTinka;

import java.util.Set;

//Implementamos de la interface ISorteo
public class SorteoSimple implements ISorteo{

    private final GeneradorNumeros generador = new GeneradorNumeros();

    @Override
    public ResultadoSorteo realizarSorteo() {

        Set<Integer> ganadores = generador.generarUnicos(
                ConstantesJuego.NUMEROS_POR_BOLETO, ConstantesJuego.MIN, ConstantesJuego.MAX);
        Integer comodin = null;
        if (ConstantesJuego.USA_COMODIN) {
            comodin = generador.generarEntero(ConstantesJuego.MIN, ConstantesJuego.MAX, ganadores);
        }
        return new ResultadoSorteo(ganadores, comodin);
    }
}
