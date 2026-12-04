public class Bottle {

    private double capacity;

    public Bottle(double c) {
        capacity = c;
    }

    public void updateAmount(double r){
        double tempCap = capacity;
        capacity -= r;
        if (capacity < (capacity * 0.25)){
            capacity = tempCap;
        }
    }

    public String toString(){
        return capacity;
    }
}
