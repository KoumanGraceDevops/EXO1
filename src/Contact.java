public class Contact {

    String fullName;
    String phoneNumber;

    public Contact(String fullName, String phoneNumber) {
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    public void display() {
        System.out.println(fullName + " : " + phoneNumber);
    }
}
