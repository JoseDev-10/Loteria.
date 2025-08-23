package LoteriaTinka;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Set;

public class GeneradorNumeros {
    //Varibale. Generar números aleatorios 1 - 45
    private final SecureRandom random = new SecureRandom();

    public Set<Integer> generarUnicos(int cantidad, int min, int max) {
        if (cantidad > (max - min + 1)) {
            throw new IllegalArgumentException("No se pueden generar " + cantidad +
                    " únicos entre " + min + " y " + max);
        }
        //Salida y bucle
        Set<Integer> out = new HashSet<>();
        while (out.size() < cantidad) {
            int n = random.nextInt(max - min + 1) + min;
            out.add(n);
        }
        return out;
    }

    public int generarEntero(int min, int max, Set<Integer> excluidos) {
        int n;
        do {
            n = random.nextInt(max - min + 1) + min;
        } while (excluidos != null && excluidos.contains(n));
        return n;
    }
}
