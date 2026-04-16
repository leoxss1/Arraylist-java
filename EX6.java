import java.util.ArrayList;

public class EX6 {
    public static void main(String[] args) {
        ArrayList <String> origem = new ArrayList<>();
        origem.add("monitor");
        origem.add("mouse");
        origem.add("teclado");
        origem.add("memoria");
        origem.add("placa de video");
        System.out.println("Lista origem: "+ origem);
        System.out.println();
        ArrayList <String> destino = new ArrayList<>(origem);
     System.out.println("Lista destino:" +destino);
        

    }
}
