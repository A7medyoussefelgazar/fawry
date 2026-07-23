public class truckrule implements rule{
    @Override
    public violation check(observation obs){
        if(  obs.getcartype()==cartype.TRUCK && obs.getSpeed()>60) {
            return new violation("truck rule ",300,"speed of " + obs.getSpeed() +
                                             " exceeded max allowed 60");

        }

     return null;
    }

}
