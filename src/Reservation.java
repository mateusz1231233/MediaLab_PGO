public class Reservation implements Displayable {
    private String idRezerwacji;
    private Student student;
    private Equipment equipment;
    private int days;
    private ReservationStatus status;

    public Reservation(String idRezerwacji, Student student, Equipment equipment, int days) {
        this.idRezerwacji = idRezerwacji;
        this.student = student;
        this.equipment = equipment;
        this.days = days;
        this.status=ReservationStatus.ACTIVE;
    }

    public String getIdRezerwacji() {
        return idRezerwacji;
    }

    public Student getStudent() {
        return student;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public int getDays() {
        return days;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    public double calculateTotalCost(DiscountPolicy discountPolicy) {
        double cenaDnia = equipment.calculateDailyPrice();
        double basePrice = cenaDnia*days;

        if (discountPolicy != null) {
            double ostatecznaCena = discountPolicy.applyDiscount(student, basePrice);
            return ostatecznaCena;
        } else {
            return basePrice;
        }
    }

    @Override
    public String getDisplayText() {
        return "Rezerwacja [" + idRezerwacji + "] - Student: " + student.getFullName() +
                ", Sprzet: " + equipment.getName() + ", Dni: " + days +
                ", Status: " + status;
    }
}