public class CameraKit extends Equipment {
    private int lensCount;
    private boolean hasTripod;

    public CameraKit(String id, String name, double baseDailyPrice, int lensCount, boolean hasTripod) {
        super(id, name, baseDailyPrice);
        this.lensCount = lensCount;
        this.hasTripod = hasTripod;
    }

    @Override
    public double calculateDailyPrice() {
        double price = getBaseDailyPrice();

        double extraLensPrice = lensCount * 10.0;
        price = price + extraLensPrice;

        if (hasTripod) {
            price = price + 15.0;
        }

        return price;
    }

    @Override
    public String getDisplayText() {
        String statusText;
        if (isAvailable()) {
            statusText = "Dostepny";
        } else {
            statusText = "Niedostepny";
        }

        return "[" + getId() + "] " + getName() + " (Kamera) - " + calculateDailyPrice() + " PLN/dzien - " + statusText;
    }
}