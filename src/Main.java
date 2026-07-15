import java.util.Scanner;

public class Main {
    public static void main (String...args) {
    Scanner skener = new Scanner(System.in);
    System.out.println("Unos rečenice");
    String unos = skener.nextLine();

    String [] obrnuto = unos.split(" ");

    for (int i = obrnuto.length - 1; i>=0; i--){
        System.out.print(obrnuto[i] + " ");


    }
    }
    }