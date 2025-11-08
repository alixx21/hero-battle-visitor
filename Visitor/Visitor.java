package Visitor;

import Heroes.Archer;
import Heroes.Mage;
import Heroes.Warrior;

public interface Visitor {
    void visitArcher(Archer archer);
    void visitWarrior(Warrior warrior);
    void visitMage(Mage mage);
}
