import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class CrearFichero {
    public static void main(String[] args) {
        String nombreArchivo = "datos.txt";
        String[] lineas = {
                "Primera línea",
                "Segunda línea",
                "Tercera línea"
        };

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {

            for (String linea : lineas) {
                bw.write(linea);
                bw.newLine();
            }

            System.out.println("Archivo '" + nombreArchivo + " creado");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}