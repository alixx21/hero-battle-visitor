package Visitor;

import Heroes.Archer;
import Heroes.Mage;
import Heroes.Warrior;

public class TrainingVisitor implements Visitor {
    @Override
    public void visitArcher(Archer archer) {
        System.out.println(archer.getHeroName()+" trains for years and improve his/her mastery");
        archer.train();

    }

    @Override
    public void visitWarrior(Warrior warrior) {
        System.out.println(warrior.getHeroName()+" trains for years and improve his/her mastery");
        warrior.train();
    }

    @Override
    public void visitMage(Mage mage) {
        System.out.println(mage.getHeroName()+" trains for years and improve his/her mastery");
        mage.train();
    }
}
