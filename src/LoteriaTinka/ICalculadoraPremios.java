package LoteriaTinka;

import java.util.List;
import java.util.Map;

//Interface 2: Premio
public interface ICalculadoraPremios {

    //Mapeamos el boleto para obtener el premio. List: lista
    Map<Boleto, Premio> calcularPremios(List<Boleto> boletos, ResultadoSorteo resultado);
}
