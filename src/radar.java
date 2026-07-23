import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class radar {
    private ArrayList<fine>fines =new ArrayList<>();
   private ArrayList<rule>rules =new ArrayList<>();

    void addrules(){
        rules.add( new privaterule());
        rules.add( new truckrule());
        rules.add( new Seatbeltrule());


    }
    public radar(){
        addrules();
    }
    void observe(observation obs){
        ArrayList<violation> violations=new ArrayList<>();
        for(rule r :rules){
            violation v = r.check(obs);

            if (v != null) {
                violations.add(v);
            }

        }
        if(!violations.isEmpty()){
            fine f=new fine(obs.getPlat_number(),violations );
            fines.add(f);
            f.print();
        }
    }
        public void getfines() {

            System.out.println("All fines:");

            for (fine f: fines) {

                System.out.println(
                        f.getPlateNumber()
                                + " : "
                                + f.gettotalamount()
                                + " EGP");
            }
        }
        public void  getviolatedrulescount(){
            Map<String, Integer> map = new HashMap<>();
            for(fine f :fines) {
                for (violation v : f.getViolations()) {
                    map.put(v.getrulename(), map.getOrDefault(v.getrulename(), 0) + 1);
                }
            }
                System.out.println("Rule statistics:");
                for (String key : map.keySet()) {

                    System.out.println(key + " : " + map.get(key));

                }




        }

}


