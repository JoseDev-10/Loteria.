package LoteriaTinka;

import java.util.Set;

//Clase 2: ResultadoSorteo
public class ResultadoSorteo {

    //Variables
    private final Set<Integer> ganadores;
    private final Integer comodin;

    //Constructor
    public ResultadoSorteo(Set<Integer> ganadores, Integer comodin) {
        this.ganadores = ganadores;
        this.comodin = comodin;
    }

    //Getter and Setter
    public Set<Integer> getGanadores() {
        return ganadores;
    }

    public Integer getComodin() {
        return comodin;
    }

    //Implementamos el método para mostrar
    @Override
    public String toString() {
        return "Ganadores = " + ganadores + (comodin != null ? (", comodín = " + comodin): "");
    }
}
