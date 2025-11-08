package Visitor;

import Heroes.Archer;
import Heroes.Mage;
import Heroes.Warrior;

public class HealingVisitor implements Visitor {
    @Override
    public void visitArcher(Archer archer) {
        System.out.println("Heal for: " + archer.getHeroName());
        archer.heal(5);

    }

    @Override
    public void visitWarrior(Warrior warrior) {
        System.out.println("Heal for: " + warrior.getHeroName());
        warrior.heal(7);

    }

    @Override
    public void visitMage(Mage mage) {
        System.out.println("Heal for: " + mage.getHeroName());
        mage.heal(10);

    }
}
