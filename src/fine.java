import java.util.ArrayList;

public class fine  {
    private String platenumber;
  private   ArrayList<violation> violations;
    public fine(String platenumber,ArrayList<violation> violations){
        this.platenumber=platenumber;
        this.violations=violations;
    }
    public int gettotalamount(){
        int total=0;
        for(violation v :violations){
            total+=v.getfee();
        }
        return total;
    }
    public String getPlateNumber() {
        return platenumber;
    }

    public ArrayList<violation> getViolations() {
        return violations;
    }

    public void print() {

        System.out.println("Traffic for car " + platenumber);
        System.out.println("Total amount: " + gettotalamount() + " EGP");
        System.out.println("Violations:");

        for (violation v : violations) {
            System.out.println("- "
                    + v.getdetails()
                    + " : "
                    + v.getfee()
                    + " EGP");
        }

        System.out.println();
    }
}
