import java.util.ArrayList;


public class EX1 {
    public static void main(String[] args) {
        ArrayList <String> listaNomes = new ArrayList<>();
        listaNomes.add("Ana");
        listaNomes.add("João");
        listaNomes.add("Maria");
        System.out.println(listaNomes);
        listaNomes.remove("João");
        System.out.println(listaNomes);

    }
}
