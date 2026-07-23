public class violation {
   private String rulename;
    private int fee;
     private    String details;
     public violation(String rulename,int fee,String details){
         this.rulename=rulename;
         this.fee=fee;
         this.details=details;
     }

    public String getrulename() {
        return rulename;
    }
    public int getfee(){
         return fee;

    }
    public String getdetails(){
         return details;
    }
}
