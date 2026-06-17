import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        LoyaltyDiscountPolicy polityka = new LoyaltyDiscountPolicy();
        ReservationService serwis = new ReservationService(polityka);

        Student s1 = new Student("S001", "Anna Kowalska", "12c", 120);
        Student s2 = new Student("S002", "Marek Nowak", "12c", 40);
        Student s3 = new Student("S003", "Julia Zielinska", "13a", 0);

        serwis.addStudent(s1);
        serwis.addStudent(s2);
        serwis.addStudent(s3);

        LaptopSet e1 = new LaptopSet("E001", "Lenovo ThinkPad Lab", 80.0, 32, true);
        LaptopSet e2 = new LaptopSet("E002", "Dell XPS Demo", 100.0, 16, false);
        CameraKit e3 = new CameraKit("E003", "Sony Content Kit", 90.0, 3, true);
        CameraKit e4 = new CameraKit("E004", "Canon Interview Kit", 70.0, 1, true);

        serwis.addEquipment(e1);
        serwis.addEquipment(e2);
        serwis.addEquipment(e3);
        serwis.addEquipment(e4);

        Scanner scanner = new Scanner(System.in);
        int wybor = -1;

        while (wybor != 0) {
            System.out.println("\n--- MENU MEDIALAB ---");
            System.out.println("1. Wyswietl liste studentow");
            System.out.println("2. Wyswietl liste sprzetu");
            System.out.println("3. Utworz nowa rezerwacje");
            System.out.println("4. Zwroc sprzet");
            System.out.println("5. Wyswietl aktywne rezerwacje");
            System.out.println("6. Wyswietl raport");
            System.out.println("0. Zakonczenie programu");
            System.out.print("Wybor: ");

            wybor = scanner.nextInt();
            scanner.nextLine();

            if (wybor == 1) {
                System.out.println("--- Lista Studentow ---");
                ArrayList<Student> lista = serwis.getStudenci();
                for (int i = 0; i < lista.size(); i++) {
                    Student st = lista.get(i);
                    System.out.println("[" + st.getId() + "] " + st.getFullName() + " - Grupa: " + st.getGroupName() + " | Punkty: " + st.getLoyaltyPoints());
                }
            }
            else if (wybor == 2) {
                ArrayList<Equipment> sprzet = serwis.getListaSprzetu();
                System.out.println("--- Lista Sprzetu ---");
                for (int i = 0; i < sprzet.size(); i++) {
                    System.out.println(sprzet.get(i).getDisplayText());
                }
            }
            else if (wybor == 3) {
                System.out.print("Podaj id studenta: ");
                String studId = scanner.nextLine();
                System.out.print("Podaj id sprzetu: ");
                String sprzId = scanner.nextLine();
                System.out.print("Podaj liczbe dni: ");
                int dni = scanner.nextInt();
                scanner.nextLine();

                serwis.createReservation(studId, sprzId, dni);
            }
            else if (wybor == 4) {
                System.out.print("Podaj id rezerwacji: ");
                String rezId = scanner.nextLine();
                serwis.returnEquipment(rezId);
            }
            else if (wybor == 5) {
                System.out.println("--- Aktywne Rezerwacje ---");
                ArrayList<Reservation> rez = serwis.getReservations();
                for (int i = 0; i < rez.size(); i++) {
                    if (rez.get(i).getStatus() == ReservationStatus.ACTIVE) {
                        System.out.println(rez.get(i).getDisplayText());
                    }
                }
            }
            else if (wybor == 6) {
                serwis.printReport();
            }
        }
    }
}