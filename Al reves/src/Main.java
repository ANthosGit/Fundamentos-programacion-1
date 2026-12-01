public class Main {

    public static void main(String[] args) {
        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        mostrarArreglo(numeros, "Arreglo original: ");

        invertirArreglo(numeros);

        mostrarArreglo(numeros, "Arreglo invertido: ");

        imprimirResultadoBusqueda(20, buscarNumero(numeros, 20));
        imprimirResultadoBusqueda(99, buscarNumero(numeros, 99));
    }

    public static void mostrarArreglo(int[] arreglo, String mensaje) {
        System.out.print(mensaje);
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i]);
            if (i < arreglo.length -1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void invertirArreglo(int[] arreglo) {
        int izquierda = 0;
        int derecha = arreglo.length -1;

        while (izquierda < derecha) {
            int temporal = arreglo[izquierda];
            arreglo[izquierda] = arreglo[derecha];
            arreglo[derecha] = temporal;

            izquierda++;
            derecha--;
        }
    }

    public static int buscarNumero(int[] arreglo, int objetivo) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == objetivo) {
                return i + 1;
            }
        }
        return -1;
    }

    public static void imprimirResultadoBusqueda(int objetivo, int posicion) {
        if (posicion != -1) {
            System.out.println("el " + objetivo + " quedo en la posicion " + posicion);
        } else {
            System.out.println("el " + objetivo + " no esta en el arreglo (" + posicion + ")");
        }
    }
}