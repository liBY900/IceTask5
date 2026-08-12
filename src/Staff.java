
public abstract class Staff implements IStaff {

    protected int staffNumber;
    protected String staffLocation;

    public Staff(int staffNumber, String staffLocation) {
        this.staffNumber = staffNumber;
        this.staffLocation = staffLocation;
    }

    // Get method for staff number
    @Override
    public int getStaffNumber() {
        return staffNumber;
    }

    @Override
    public String getStaffLocation() {
        return staffLocation;
    }


    @Override
    public String getStaffHiringProcess() {
        if (staffNumber < 20) {
            return "Hiring Process: YES (Staff level is below 20)";
        } else {
            return "Hiring Process: NO (Staff level is sufficient)";
        }
    }
}