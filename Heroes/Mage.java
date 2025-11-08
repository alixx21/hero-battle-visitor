package Heroes;

import Visitor.Visitor;

public class Mage extends Hero {
    public Mage(String name) {
        super(name);
    }
    @Override
    public void accept(Visitor visitor) {
        visitor.visitMage(this);
    }
}
