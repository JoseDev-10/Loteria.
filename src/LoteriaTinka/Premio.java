package LoteriaTinka;

//Clase especial Enum, limitan la creación de objetos a los especificados explícitamente en la implementación de la clase.
public enum Premio {
    //Clases que pueden heredar
    SEIS_ACIERTOS("6 aciertos (¡Loteria!)", 1000000),
    CINCO_MAS_EL_COMODIN("5 + comodin", 50000),
    CINCO_ACIERTOS("5 aciertos", 10000),
    CUATRO_ACIERTOS("4 aciertos", 5000),
    TRES_ACIERTOS("3 aciertos", 1000),
    SIN_PREMIO("Sin premio", 0);

    //Variables
    private final String descripcion;
    private final int montoBase;

    //constructor
    Premio(String descripcion, int montoBase) {
        this.descripcion = descripcion;
        this.montoBase = montoBase;
    }

    //Getter and Setter
    public String getDescripcion() {
        return descripcion;
    }

    public int getMontoBase() {
        return montoBase;
    }
}
