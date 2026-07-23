public class Seatbeltrule implements rule{
    @Override
    public violation check(observation obs){
        if(  !obs.getseatbeltfastened()) {
            return new violation("seatbeltfastened rule ",100,"Seatbelt not fastned ");

        }

        return null;
    }
}
