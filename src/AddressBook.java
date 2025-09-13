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
        buddies.remove(buddy);
    }

    public static void main(String[] args){
        System.out.println("AddressBook");
    }
}
