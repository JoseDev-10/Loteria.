package LoteriaTinka;

import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

//Clase 1: Boleto
public class Boleto {
    //Set<Integer> no permite elementos duplicados | final: es un modificador que no puede acceder solo a una variable
    //Variables
    private final Set<Integer> numeros;
    private final String id;

    //constructor con parámetros
    public Boleto(Set<Integer> numeros, String id){
        //Almacenamos y ordenamos los números (TreeSet)
        this.numeros = new TreeSet<>(numeros);
        this.id = id;
    }

//Getter and Setter
    //Retornamos los números
    public Set<Integer> getNumeros() {
        return numeros;
    }

    //Retornamos el id
    public String getId() {
        return id;
    }

    //Implementamos los métodos
    @Override
    public boolean equals(Object obj) {
        //condicionales para comparar los números del boleto y su id con el objeto creado
        if(this == obj)
            return true;
        if(!(obj instanceof Boleto))
            return false;
        Boleto boleto = (Boleto) obj;

        return Objects.equals(numeros, boleto.numeros) && Objects.equals(id, boleto.id);
    }

    @Override
    public int hashCode() {
        //Retornamos los objetos
        return Objects.hash(numeros, id);
    }

    @Override
    public String toString() {
        //Mostramos y se imprime el boleto: id y los números
        return "Boleto{"+ "id='" + id + " " + ", números = " + numeros + '}';
    }
}
