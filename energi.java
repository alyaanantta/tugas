import java.util.Scanner;

public class energi {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double massa, kecepatan, ketinggian, ep, ek, em;

        System.out.print("Masukkan nilai massa: ");
        massa = scanner.nextDouble();
        System.out.print("Masukkan nilai kecepatan: ");
        kecepatan = scanner.nextDouble();
        System.out.print("Masukkan nilai ketinggian: ");
        ketinggian = scanner.nextDouble();

        ep = massa*10*ketinggian;
        ek = 0.5*massa*kecepatan*kecepatan;
        em = ep + ek;

        System.out.println("massa = " + massa + " kecepatan = " + kecepatan + " ketinggian = " + ketinggian);
        System.out.println("Energi potensial = " + ep);
        System.out.println("Energi kinetik = "+ ek);
        System.out.println("Energi mekanik = " + em);


    }
}