package practice.application.pets;

import java.util.Scanner;
import java.util.ArrayList;

public class pets {
    String name,mood,hobby,choice, age;
    static Scanner scan = new Scanner (System.in);
    static ArrayList<pets> petList = new ArrayList<>();

    pets(String pname, String pmood, String phobby, String pchoice, String page) {
        name = pname;
        mood = pmood;
        hobby = phobby;
        age = page;
    }

    void addpet () {
        while (true) {
            System.out.print("Pet's name: ");
            this.name = scan.nextLine();

            System.out.print("Pet's mood: ");
            this.mood = scan.nextLine();

            System.out.print("Pet's Hobby: ");
            this.hobby = scan.nextLine();

            System.out.print("Pet's Age: ");
            this.age = scan.nextLine();
            

            petList.add(new pets(name, mood, hobby, choice, age));

            System.out.println("Add another pet? (yes/no) ");
            String choice = scan.nextLine();
            if (choice.equalsIgnoreCase("No")) {
                break;
            }
        }
    }

    void viewpet () {
        if (petList.isEmpty()) {
            System.out.println("No Pets in the list.");
        } else {

            for (pets pet : petList) {
                System.out.println("Pet's Name: " + pet.name);
                System.out.println("Pet's Mood: " + pet.mood);
                System.out.println("Pet's Hobby: " + pet.hobby);
                System.out.println("Pet's Age: " + pet.age);
                System.out.println("-----------------------------");
            }
        }
    }

}

   