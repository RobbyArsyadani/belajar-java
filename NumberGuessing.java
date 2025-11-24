import java.util.Scanner;

public class NumberGuessing {
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        int randomNum = (int)(Math.random()*10);


        while(true){
        System.out.println("Masukkan angka tebakan kamu: ");
        int pilihan = Integer.parseInt(scanner.nextLine());
        if(pilihan < randomNum){
            System.out.println("salah, angkanya lebih besar dari tebakanmu");
        } else if(pilihan > randomNum){
            System.out.println("salah, angkanya lebih kecil dari tebakanmu");
        } else {
            System.out.println("Selamat, tebakanmu benar");
            return;
        }
        }
    }
}
