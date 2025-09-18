import java.util.*;


public class AddressBook {
    private ArrayList<BuddyInfo> buddies;

    public AddressBook() {
        buddies = new ArrayList<>();
    }
    public void removeBuddy(BuddyInfo buddy) {
        buddies.remove(buddy);
    }
    public void addBuddy(BuddyInfo buddy) {
        buddies.add(buddy);
    }
    public void printBuddy(BuddyInfo buddy) {
        System.out.println("My name is " + buddy.getName());
    }

    public static void main(String[] args){
        System.out.println("AddressBook");
        BuddyInfo buddy1 = new BuddyInfo("Tom", "1999-01-09","613-410-8907");
        AddressBook addressBook1 = new AddressBook();
        addressBook1.addBuddy(buddy1);
        addressBook1.removeBuddy(buddy1);
    }
}
