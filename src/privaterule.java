public class privaterule implements rule{
    @Override
    public violation check(observation obs){
        if(  obs.getcartype()==cartype.PRIVATE && obs.getSpeed()>80) {
            return new violation("private rule ",300,"speed of " + obs.getSpeed() +
                    " exceeded max allowed 80");

        }

        return null;
    }
}
