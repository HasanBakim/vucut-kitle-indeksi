import java.util.Scanner;

public class VucutKitleEndeksi {
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
    // Vücut Kitle Endeksi Formülü: Kilo (kg) / Boy(m) * Boy(m)
    double boy, kilo;
        System.out.print("Lütfen Boyunuzu (Metre Cinsinde) Giriniz:");
        boy = input.nextDouble();
        System.out.print("Lütfen Kilonuzu (kg) Cinsinde Giriniz:");
        kilo = input.nextDouble();
            System.out.println("Vücut Kitle İndeksiniz:" + (kilo / (boy * boy)));
        
    }
    
}
