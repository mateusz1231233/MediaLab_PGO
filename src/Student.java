public class Student {
    private String id;
    private String fullName;
    private String groupName;
    private int loyaltyPoints;

    public Student(String id, String fullName, String groupName, int loyaltyPoints) {
        this.id = id;
        this.fullName = fullName;
        this.groupName = groupName;
        this.loyaltyPoints = loyaltyPoints;
    }

    public String getId() {
        return this.id;
    }

    public String getFullName() {
        return this.fullName;
    }

    public int getLoyaltyPoints() {
        return this.loyaltyPoints;
    }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints = this.loyaltyPoints + points;
    }
    public String getGroupName() {
        return groupName;
    }
}