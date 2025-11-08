package Visitor;

import Heroes.Archer;

import Heroes.Mage;
import Heroes.Warrior;

public class BuffVisitor implements Visitor {

    @Override
    public void visitArcher(Archer archer) {
        System.out.println("Buffs for:"+ archer.getHeroName());
        archer.buffDmg(10);;
    }

    @Override
    public void visitWarrior(Warrior warrior) {
        System.out.println("Buffs for:"+ warrior.getHeroName());
        warrior.buffDmg(12);;
    }

    @Override
    public void visitMage(Mage mage) {
        System.out.println("Buffs for:"+ mage.getHeroName());
        mage.buffDmg(17);;
    }
}
