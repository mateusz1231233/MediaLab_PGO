public class LoyaltyDiscountPolicy implements DiscountPolicy {

    @Override
    public double applyDiscount(Student student, double price) {
        if (student.getLoyaltyPoints() >= 100) {
            double discount = price * 0.10;
            double finalPrice = price - discount;
            return finalPrice;
        } else {
            return price;
        }
    }
}