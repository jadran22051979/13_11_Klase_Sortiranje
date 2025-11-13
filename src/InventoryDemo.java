import java.util.ArrayList;
import java.util.Collections;

public class InventoryDemo {
    public static void main(String[] args) {
        Book b1 = new Book(4, "Aladin", 345.5, "Poe", "46454");
        Book b2 = new Book(5, "Hobit", 15, "Tolkien", "46459");
        ElectronicItem e1 = new ElectronicItem(77, "Mobitel", 33.98, 12);
        ElectronicItem e2 = new ElectronicItem(79, "TV", 200.13, 24);
        ElectronicItem e3 = new ElectronicItem(99, "Monitor", 990.13, 36);

        ArrayList<Product> lista = new ArrayList<>();
        lista.add(b1);
        lista.add(b2);
        lista.add(e1);
        lista.add(e2);
        lista.add(e3);

        //Ispis prije sortiranja
        System.out.println("Ispis prije sortiranja:\n");
        for (Product ispisPrije : lista) {
            System.out.println(ispisPrije.getProductInfo() + "\n");
            System.out.println(ispisPrije.getDescription() + "\n");
        }
        //Sortiranje liste
        Collections.sort(lista);

        //Ispis poslije sortiranja
        System.out.println("Ispis poslije sortiranja:\n");
        for (Product ispisPoslije : lista) {
            System.out.println(ispisPoslije.getProductInfo() + "\n");
            System.out.println(ispisPoslije.getDescription() + "\n");
        }


    }
}
