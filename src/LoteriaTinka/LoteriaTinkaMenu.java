package LoteriaTinka;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class LoteriaTinkaMenu {

    //Variables globales o generales
    private static final Scanner SC = new Scanner(System.in);
    private static final IBoletoValidator VALIDADOR = new ValidadorBoleto();
    private static final ICalculadoraPremios CALCULADORA = new CalculadoraPremios();
    private static final ISorteo SORTEO = new SorteoSimple();
    private static final GeneradorNumeros GENERADOR = new GeneradorNumeros();
    private static final AtomicInteger CONTADOR = new AtomicInteger(1);

    public static void main(String[] args) {

        //Inicializar
        mostrarBanner();
        //Lista
        List<Boleto> boletos = new ArrayList<>();
        //Variable
        boolean salir = false;

        //Bucle While
        while(!salir){
            switch (menu()) {
                case 1 -> boletos.add(crearBoletoManual());
                case 2 -> boletos.add(crearBoletoAleatorio());
                case 3 -> { if (boletos.isEmpty()) System.out.println("No hay boletos."); else listarBoletos(boletos); }
                case 4 -> {
                    if (boletos.isEmpty()) {
                        System.out.println("No tienes boletos para participar.");
                        break;
                    }
                    ResultadoSorteo r = SORTEO.realizarSorteo();
                    System.out.println("\n=== RESULTADO DEL SORTEO ===");
                    System.out.println(r);
                    Map<Boleto, Premio> premios = CALCULADORA.calcularPremios(boletos, r);
                    imprimirPremios(premios);
                    boletos.clear();
                }
                case 5 -> { System.out.println("¡Gracias por jugar!"); salir = true; }
                default -> System.out.println("Opción inválida");
            }
        }
    }
    //Método
    private static void mostrarBanner(){
        System.out.println("""
    Lotería 6/45 (parecida a la Tinka)
        Números por boleto: %d | Rango: %d-%d | Comodín: %s
    """.formatted(ConstantesJuego.NUMEROS_POR_BOLETO, ConstantesJuego.MIN, ConstantesJuego.MAX,
                    ConstantesJuego.USA_COMODIN ? "Sí" : "No"));
    }

    //Menu
    private static int menu(){
        System.out.println("""
        ---- MENÚ ----
        1) Crear boleto manual
        2) Crear boleto aleatorio (Quick Pick)
        3) Listar mis boletos
        4) Realizar sorteo
        5) Salir
        Seleccione: """);
        System.out.print("> ");
        String s = SC.nextLine().trim();
        try { return Integer.parseInt(s);
        } catch (Exception e) {
            return -1; }
    }

    //Boleto manual
    private static Boleto crearBoletoManual(){
        System.out.printf("Ingresa %d números únicos entre %d y %d separados por espacios:%n> ",
                ConstantesJuego.NUMEROS_POR_BOLETO, ConstantesJuego.MIN, ConstantesJuego.MAX);
        while (true) {
            String linea = SC.nextLine().trim();
            String[] partes = linea.split("\\s+");
            if (partes.length != ConstantesJuego.NUMEROS_POR_BOLETO) {
                System.out.println("Cantidad incorrecta. Intenta de nuevo:");
                System.out.print("> ");
                continue;
            }
            try {
                Set<Integer> nums = new HashSet<>();
                for (String p : partes) nums.add(Integer.parseInt(p));
                Boleto b = new Boleto(nums, generarId());
                VALIDADOR.validar(b);
                System.out.println("Boleto creado: " + b);
                return b;
            } catch (Exception ex) {
                System.out.println("Entrada inválida: " + ex.getMessage());
                System.out.print("> ");
            }
        }
    }

    //Boleto aleatorio
    private static Boleto crearBoletoAleatorio(){
        Set<Integer> nums = GENERADOR.generarUnicos(ConstantesJuego.NUMEROS_POR_BOLETO,
                ConstantesJuego.MIN, ConstantesJuego.MAX);
        Boleto b = new Boleto(nums, generarId());
        System.out.println("Boleto aleatorio: " + b);
        return b;
    }

    //Listar boletos
    private static void listarBoletos(List<Boleto> boletos){
        System.out.println("\nTus boletos:");
        for (Boleto b : boletos) System.out.println(" - " + b);
    }

    //Imprimir premios
    private static void imprimirPremios(Map<Boleto, Premio> premios){
        System.out.println("\n=== PREMIOS ===");
        Map<Premio, Integer> conteo = new EnumMap<>(Premio.class);
        for (Map.Entry<Boleto, Premio> e : premios.entrySet()) {
            System.out.printf("%s -> %s (%s S/)%n", e.getKey().getId(), e.getValue().name(), e.getValue().getDescripcion(), e.getValue().getMontoBase());
            conteo.merge(e.getValue(), 1, Integer::sum);
        }
        System.out.println("\nResumen:");
        for (Premio p : Premio.values()) {
            int c = conteo.getOrDefault(p, 0);
            if (c > 0) System.out.printf(" - %s: %d%n", p.getDescripcion(), c);
        }
    }
    //Generar Id
    private static String generarId(){
        return "B-" + String.format("%04d", CONTADOR.getAndIncrement());
    }
}
