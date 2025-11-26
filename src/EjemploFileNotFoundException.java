import java.io.*;

public class EjemploFileNotFoundException {
    public static void main(String[] args) {
        String nombreArchivo = "archivo.txt";

        try {
            FileReader lector = new FileReader(nombreArchivo);

            System.out.println("El archivo se ha abierto!");
        }
        catch (FileNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}