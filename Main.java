import Heroes.*;
import Visitor.*;
public class Main {
    public static void main(String[] args) {
        Visitor visitor1=new HealingVisitor();
        Visitor visitor2=new BuffVisitor();
        Visitor visitor3=new TrainingVisitor();


        Hero thor = new Warrior("Thor");
        Hero merlin = new Mage("Merlin");
        Hero legolas = new Archer("Legolas");

        thor.accept(visitor1);
        thor.accept(visitor2);
        thor.accept(visitor3);
        System.out.println();
        merlin.accept(visitor1);
        merlin.accept(visitor2);
        merlin.accept(visitor3);
        System.out.println();
        legolas.accept(visitor1);
        legolas.accept(visitor2);
        legolas.accept(visitor3);


    }
}
