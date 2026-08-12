
public class Main {
    public static void main(String[] args) {
        StaffHiring storeOne = new StaffHiring(15, "Cape Town Branch");
        storeOne.printStaffHiring();

        System.out.println();

        StaffHiring storeTwo = new StaffHiring(25, "Johannesburg Branch");
        storeTwo.printStaffHiring();
    }
}