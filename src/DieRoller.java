import java.util.Random;

public class DieRoller {

    public static void main(String[] args) {

        Random rand = new Random();

        int Roll, Sum;
        int Die1;
        int Die2;
        int Die3;
        System.out.println("Roll\tDie1\tDie2\tDie3\tSum");
        System.out.println("-------------------------------------");
        Roll = 1;

        do {
            {
                Die1 = rand.nextInt(6) + 1;
                Die2 = rand.nextInt(6) + 1;
                Die3 = rand.nextInt(6) + 1;
                Sum = Die1 + Die2 + Die3;
                System.out.printf("%3d\t%6d\t%6d\t%6d\t%6d\n", Roll, Die1, Die2, Die3, Sum);
                Roll++;
            }
        } while (!(Die1 == Die2 && Die2 == Die3));
    }
 }


