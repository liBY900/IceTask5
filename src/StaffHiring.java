public class StaffHiring extends Staff {

    public StaffHiring(int staffNumber, String staffLocation) {
        super(staffNumber, staffLocation);
    }

    public void printStaffHiring() {
        System.out.println("----------------------------------------");
        System.out.println("          STAFF HIRING REPORT           ");
        System.out.println("----------------------------------------");
        System.out.println("Staff Location      : " + getStaffLocation());
        System.out.println("Number of Staff     : " + getStaffNumber());
        System.out.println(getStaffHiringProcess());
        System.out.println("----------------------------------------");
    }
}