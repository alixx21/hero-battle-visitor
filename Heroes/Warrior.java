package Heroes;

import Visitor.Visitor;

public class Warrior extends Hero {
    public Warrior(String name) {
        super(name);
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitWarrior(this);
    }
}
