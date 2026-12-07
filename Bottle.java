public class Bottle {

    private double oCapacity;
    private double nCapacity;

    public Bottle(double c) {
        oCapacity = c;
        nCapacity = oCapacity;
    }

    public double updateAmount(double r){
        nCapacity -= r;
        if (nCapacity < (oCapacity * 0.25)){
            return oCapacity;
        }
        return nCapacity;
    }

}
