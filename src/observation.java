public class observation {
    private  String plat_number;
    private String date;
    private  int speed;
    private boolean  seatbeltfastened;
    private cartype type;
    public observation(String plat_number,String date,int speed,boolean seatbeltfastened,cartype type){
        this.plat_number=plat_number;
        this.date=date;
        this.speed=speed;
        this.seatbeltfastened=seatbeltfastened;
        this.type=type;

    }
    public String getPlat_number(){
        return plat_number;
    }
    public String getDate(){
        return date;
    }
    public int getSpeed(){
        return speed;
    }
    public boolean getseatbeltfastened(){
        return seatbeltfastened;
    }
public  cartype getcartype(){
        return type;
    }



}
