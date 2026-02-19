import weapons.Sniper;
import space.Earth;
import structures.House;
import waters.PacificOcean;
import minerals.Opal;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numChoosed = 0;
        // Each object below demonstrates how a child class can call methods
        // from its parent and grandparent classes.

        String[] categories = {
                "Weapon",
                "Celestial Body",
                "Structure",
                "Bodies of Water",
                "Mineraloid",
                "Exit" };

        while (numChoosed != 6) {

            System.out.println(" Welcome to Multilevel Encyclopedia");
            System.out.println("Where we present examples of Multilevel Inheritance");

            for (int i = 0; i < categories.length; i++) {
                System.out.println((i + 1) + ". " + categories[i]);
            }

            System.out.print("Select a number: ");
            numChoosed = scanner.nextInt();

            switch (numChoosed) {
                case 1:
                    System.out.println("\n\nWeapon - Gun - Sniper\n");
                    // For Weapons / Sniper
                    // Sniper object accessing methods from Gun and Weapon
                    Sniper sniper = new Sniper();
                    sniper.fire();
                    sniper.reload();
                    sniper.zoom();
                    System.out.println(" \n");
                    break;

                case 2:
                    System.out.println("\n\nCelestial Body - Planet - Earth\n");
                    // For Celestial Body / Earth
                    // Earth object accessing methods from Planet and celestialBody
                    Earth earth = new Earth();
                    earth.rotate();
                    earth.orbit();
                    earth.supportLife();
                    System.out.println(" \n");
                    break;

                case 3:
                    System.out.println("\n\nStructure - Building - House\n");
                    // For Structure / House
                    // House object accessing methods from Building and Structure
                    House house = new House();
                    house.build();
                    house.openDoor();
                    house.liveIn();
                    System.out.println(" \n");
                    break;

                case 4:

                    System.out.println("\n\nBody of Water - Ocean - Pacific Ocean\n");
                    // Body of Water / Pacific Ocean
                    // pacificOcean object accessing methods from Ocean and bodyOfWater
                    PacificOcean pacificOcean = new PacificOcean();
                    pacificOcean.flow();
                    pacificOcean.wave();
                    pacificOcean.largestOcean();
                    System.out.println(" \n");
                    break;

                case 5:

                    System.out.println("\n\nMineral - Mineraloid - Opal\n");
                    // Mineraloid / Opal
                    // Opal object accessing methods from Gemstone and Mineraloid
                    Opal opal = new Opal();
                    opal.isSolid();
                    opal.isShiny();
                    opal.isIridescent();
                    System.out.println(" \n");
                    break;

                case 6:
                    System.out.println("Exiting");
                    System.out.println(" \n");
                    break;

                default:
                    System.out.println("Invalid input... Please, try again\\n");
                    System.out.println(" \n");
                    break;
            }

        }

    }

}
