
import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class Main {

    public static void main(String[] args) throws IOException {

        // double amt;

        // Bottle water = new Bottle(1000.0);

        // amt = water.updateAmount(400.0);
        // System.out.println(amt);
        // amt = water.updateAmount(100.0);
        // System.out.println(amt);
        // amt = water.updateAmount(300.0);
        // System.out.println(amt);

        // Bottle shampoo = new Bottle(40.0);

        // amt = shampoo.updateAmount(30);
        // System.out.println(amt);
        // amt = shampoo.updateAmount(1.0);
        // System.out.println(amt);

        Bottle[] bottles = new Bottle[1000];
        File f = new File("bottles.txt");
        Scanner s = new Scanner(f);

        for (int i = 0; i < 1000; i++) {

            String l = s.nextLine();
            Scanner line = new Scanner(l);

            bottles[i] = new Bottle(line.nextDouble());
            while (line.hasNextDouble()) {
                bottles[i].updateAmount(line.nextDouble());
            }

        }

        double total = 0;

        for (int i = 0; i < 1000; i++) {
            total += bottles[i].getCapacity();
        }

        System.out.println(total);

    }

}
