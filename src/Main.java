import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        try {
            System.out.println("паралелепипетин дленасын жаз: ");
            double parallelpipedLength = scanner.nextDouble();

            System.out.println("паралелепипетин шыренасын жаз:");
            double parallelpipedWidth = scanner.nextDouble();

            System.out.println("паралелепипетин высатасын жаз");
            double parallelpipedHeight = scanner.nextDouble();


            if (parallelpipedLength < 0 || parallelpipedWidth < 0 || parallelpipedHeight < 0) {
                throw new RuntimeException();
            }
            Parallelepiped parallelepiped = new Parallelepiped();
            parallelepiped.setWidth(parallelpipedLength);
            parallelepiped.setLength(parallelpipedLength);
            parallelepiped.setHeight(parallelpipedHeight);
            System.out.println(parallelepiped.toString());
            System.out.println("Обеом паралелепипета " + parallelepiped.parallepipedVolumeSum());
            System.out.println("плошать паралелепипета " + parallelepiped.parllepipedSquareSum());
        } catch (InputMismatchException e) {
            System.out.println("Тура мани жаз");
        } catch (RuntimeException e) {
            System.out.println("минус сан жазса болойт: ");
        }

        System.out.println();

        try {
            System.out.println("Целиндордун радиусын жаз:");
            double cylinderRadius = scanner.nextDouble();

            System.out.println("Целиндордун выстасын жаз:");
            double cylinderHeight = scanner.nextDouble();

            if (cylinderRadius < 0 || cylinderHeight < 0) {
                throw new RuntimeException();
        }
            Cylinder cylinder = new Cylinder();
            cylinder.setRadius(cylinderRadius);
            cylinder.setHeight(cylinderHeight);
             System.out.println(cylinder.toString());
            System.out.println("Обеом паралелепипета " + cylinder.cylinderVolumeSum());
            System.out.println("плошать паралелепипета " + cylinder.cylinderSquareSum());

        } catch (InputMismatchException e) {
            System.out.println("Тура мани жаз");
        } catch (RuntimeException e) {
            System.out.println("минус сан жазса болойт: ");
        }
    }
}