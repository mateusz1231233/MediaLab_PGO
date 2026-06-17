import java.util.ArrayList;

public class ReservationService {
    private ArrayList<Student> studenci;
    private ArrayList<Equipment> listaSprzetu;
    private ArrayList<Reservation> reservations;
    private DiscountPolicy discountPolicy;

    public ReservationService(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
        this.studenci = new ArrayList<>();
        this.listaSprzetu = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public void addStudent(Student s) {
        studenci.add(s);
    }

    public void addEquipment(Equipment e) {
        listaSprzetu.add(e);
    }

    public void createReservation(String studentId, String equipmentId, int days) {
        Student znalezionyStudent = null;
        for (int i = 0; i < studenci.size(); i++) {
            if (studenci.get(i).getId().equals(studentId)) {
                znalezionyStudent = studenci.get(i);
            }
        }

        Equipment znalezionySprzet = null;
        for (int i=0; i<listaSprzetu.size(); i++) {
            if (listaSprzetu.get(i).getId().equals(equipmentId)) {
                znalezionySprzet = listaSprzetu.get(i);
            }
        }

        if (znalezionyStudent == null) {
            System.out.println("Blad: nie ma takiego studenta.");
            return;
        }
        if (znalezionySprzet == null) {
            System.out.println("Blad: nie ma takiego sprzetu.");
            return;
        }

        if (znalezionySprzet.isAvailable() == false) {
            System.out.println("Blad: sprzet " + equipmentId + " nie jest dostepny.");
            return;
        }

        if (days < 1 || days > 14) {
            System.out.println("Blad: niepoprawna liczba dni.");
            return;
        }

        String noweId = "R00" + (reservations.size() + 1);

        Reservation nowaRezerwacja = new Reservation(noweId, znalezionyStudent, znalezionySprzet, days);
        reservations.add(nowaRezerwacja);
        znalezionySprzet.setAvailable(false);

        double koszt = nowaRezerwacja.calculateTotalCost(discountPolicy);

        System.out.println("Utworzono rezerwacje " + noweId + ".");
        System.out.println("Sprzet: " + znalezionySprzet.getName());
        System.out.println("Koszt: " + koszt + " PLN");
        System.out.println("Status: ACTIVE");
    }

    public void returnEquipment(String reservationId) {
        Reservation znalezionaRezerwacja = null;
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getIdRezerwacji().equals(reservationId)) {
                znalezionaRezerwacja = reservations.get(i);
            }
        }

        if (znalezionaRezerwacja == null) {
            System.out.println("Blad: nie ma takiej rezerwacji.");
            return;
        }

        if (znalezionaRezerwacja.getStatus() != ReservationStatus.ACTIVE) {
            System.out.println("Blad: ta rezerwacja nie jest aktywna.");
            return;
        }

        znalezionaRezerwacja.setStatus(ReservationStatus.RETURNED);
        znalezionaRezerwacja.getEquipment().setAvailable(true);

        double kosztRezerwacji = znalezionaRezerwacja.calculateTotalCost(discountPolicy);
        int zdobytePunkty = (int) (kosztRezerwacji / 10);

        Student s = znalezionaRezerwacja.getStudent();
        s.addLoyaltyPoints(zdobytePunkty);

        System.out.println("Zwrocono sprzet. Student otrzymal " + zdobytePunkty + " punkty lojalnosciowe.");
    }

    public ArrayList<Equipment> getListaSprzetu() {
        return listaSprzetu;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    public void printReport() {
        System.out.println("--- RAPORT ---");
        System.out.println("Aktywne rezerwacje:");
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getStatus() == ReservationStatus.ACTIVE) {
                System.out.println(reservations.get(i).getDisplayText());
            }
        }

        System.out.println("\nZakonczone rezerwacje:");
        double dochod = 0.0;
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getStatus() == ReservationStatus.RETURNED) {
                System.out.println(reservations.get(i).getDisplayText());
                dochod = dochod + reservations.get(i).calculateTotalCost(discountPolicy);
            }
        }
        System.out.println("Laczny przychod: " + dochod + " PLN");

        if (studenci.size() > 0) {
            Student najlepszy = studenci.get(0);
            for (int i = 1; i < studenci.size(); i++) {
                if (studenci.get(i).getLoyaltyPoints() > najlepszy.getLoyaltyPoints()) {
                    najlepszy = studenci.get(i);
                }
            }
            System.out.println("Student z najwieksza liczba punktow: " + najlepszy.getFullName() + " (" + najlepszy.getLoyaltyPoints() + " pkt)");
        }
    }

    public ArrayList<Student> getStudenci() {
        return studenci;
    }
}