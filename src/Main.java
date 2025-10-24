import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    static String primo="";
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        String tmpS;
        int tmp;
        ArrayList<Cavallo> listaCavallo = new ArrayList<>();
        for (int i = 1; i<=4; i++){
            System.out.println("Inserisci nome del cavallo " + i);
            tmpS = input.nextLine();
            System.out.println("Inserisci la lentezza del cavallo  " + i);
            tmp = input.nextInt();
            String v = input.nextLine();
            Cavallo c = new Cavallo(tmpS, tmp);
            listaCavallo.add(c);
        }

        for (Cavallo c: listaCavallo) {
            c.start();
        }
        for (Cavallo c: listaCavallo){
            try{
                c.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Il primo cavallo è " + primo);
    }
 

    public static String getPrimo() {
        return primo;
    }

    public static void setPrimo(String primo) {
        Main.primo = primo;
    }
}