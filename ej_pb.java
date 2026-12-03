import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class ej_pb {

    public static void main(String[] args) {
        ProcessBuilder pb = new ProcessBuilder("ping", "-n", "4", "8.8.8.8");
        try {
            Process process = pb.start();
            System.out.println("Proceso lanzado con PID: " + process.pid());

            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String linea;
            while ((linea = reader.readLine()) != null){
                if (linea.contains("Respuesta")){
                    System.out.println("Java ha leido: " + linea);
                }
            }
            ProcessHandle handle = process.toHandle();
            ProcessHandle.Info info = handle.info();

            System.out.println("Ejecutable: " + info.command().orElse("Desconocido"));
            System.out.println("Usuario: " + info.user().orElse("Desconocido"));

            int codigoSalida = process.waitFor();
            System.out.println("El proceso terminó con código: " + codigoSalida);
        } catch (IOException e) {
            System.out.println("No se pudo iniciar el proceso: " + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
