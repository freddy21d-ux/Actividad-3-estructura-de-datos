//  Busqueda Hash
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

public class BusquedaHash {
    public static void buscarEnArchivo(String nombreArchivo, String idBusqueda) {
        HashMap<String, String> tablaHash = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                
                if (partes.length > 0) {
                    String id = partes[0].trim(); 
                    tablaHash.put(id, linea.trim()); 
                }
            }

            // Busqueda en la tabla hash
            if (tablaHash.containsKey(idBusqueda)) {
                System.out.println("¡Éxito! Registro encontrado: " + tablaHash.get(idBusqueda));
            } else {
                System.out.println("El registro con ID '" + idBusqueda + "' no fue encontrado en el archivo.");
            }
            
        } catch (IOException e) {
            System.out.println("Error al leer el archivo. Verifica que 'datos.txt' exista. Detalles: " + e.getMessage());
        }
    }
}