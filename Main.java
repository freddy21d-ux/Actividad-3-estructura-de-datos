import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // b) Ordenamiento Burbuja
        int[] numerosBurbuja = {11, 5, 1, 13, 4, 2, 8, 6, 30, 10};
        System.out.println("Lista original : " + Arrays.toString(numerosBurbuja));
        
        Ordenamiento.burbuja(numerosBurbuja); // Llamada al método de la clase Ordenamiento
        
        System.out.println("Lista ordenada : " + Arrays.toString(numerosBurbuja));
        System.out.println("--------------------------------------------------\n");

        // crear árbol binario e insertar valores
     
        System.out.println("--- INCISO A: Inserción en Árbol Binario ---");
        ArbolBinario arbol = new ArbolBinario();
        int[] valoresArbol = {1, 3, 5, 7, 9, 11, 13, 15};
        
        for (int valor : valoresArbol) {
            arbol.insertar(valor);
        }
        System.out.println("Valores " + Arrays.toString(valoresArbol) + " insertados correctamente en el árbol.");

        // c) Búsqueda secuencial en el árbol
        // Prueba 1: Buscar el número 5 (Debe existir)
        int objetivo1 = 5;
        boolean encontrado1 = arbol.busquedaSecuencial(arbol.raiz, objetivo1);
        System.out.println("¿Se encontró el número " + objetivo1 + " en el árbol?: " + (encontrado1 ? "Sí" : "No"));

        // Prueba 2: Buscar un número alterno que no existe ( 20)
        int objetivo2 = 20;
        boolean encontrado2 = arbol.busquedaSecuencial(arbol.raiz, objetivo2);
        System.out.println("¿Se encontró el número " + objetivo2 + " en el árbol?: " + (encontrado2 ? "Sí" : "No"));
        System.out.println("--------------------------------------------------\n");

        // d) Búsqueda en archivo externo usando Tabla Hash
        // Prueba 1: Buscar el ID "5" (Debe encontrar a Ivonne Flores)
        String idABuscar = "5"; 
        System.out.println("-> Buscando el registro con ID: " + idABuscar);
        BusquedaHash.buscarEnArchivo("datos.txt", idABuscar);

        System.out.println();
        
        // Prueba 2: Buscar un ID que no exista (ej. 15)
        String idFalso = "15"; 
        System.out.println("-> Buscando el registro con ID: " + idFalso);
        BusquedaHash.buscarEnArchivo("datos.txt", idFalso);
        System.out.println("==================================================\n");
    }
}