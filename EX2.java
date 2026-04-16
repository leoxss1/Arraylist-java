import java.util.ArrayList;

public class EX2 {
    public static void main(String[] args) {
         ArrayList <Integer> listaNumeros = new ArrayList<>();
         listaNumeros.add(1);
         listaNumeros.add(2);
         listaNumeros.add(3);
         listaNumeros.add(4);
         listaNumeros.add(5);
         int elemento = listaNumeros.get(2);
         System.out.println(listaNumeros);
         System.out.println( "O número " + elemento + " está presente na lista" );
    }
    
    
}
