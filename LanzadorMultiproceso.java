public class LanzadorMultiproceso {
    public static void main(String[] args) {
        String classpath = System.getProperty("java.class.path");
        ProcessBuilder pb = new ProcessBuilder("java", "-cp", classpath, "Incrementador");
        pb.inheritIO();
    }
}
