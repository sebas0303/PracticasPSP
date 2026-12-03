import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

public class Incrementador {
    public static void main(String[] args) throws IOException {
        try(RandomAccessFile raf = new RandomAccessFile(new File("C:\\Users\\arqui\\Desktop", "contador.txt"), "rw");
            FileChannel canal = raf.getChannel()){
            FileLock bloqueo = canal.lock();
            try {
                raf.seek(0);
                String linea = raf.readLine();
                int valor = 0;
                if (linea==null){
                    valor = 0;
                } else if (linea!=null) {
                    valor = Integer.parseInt(linea.trim());
                }
                valor+=1;
                raf.seek(0);
                raf.writeBytes(String.valueOf(valor));
                System.out.println("Nuevo valor escrito: "+ valor);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            } finally {
                bloqueo.release();
            }
        }
    }
}
