package Heroes;

import Visitor.Visitor;

public class Archer extends Hero {

    public Archer(String name) {
        super(name);
    }
    @Override
    public void accept(Visitor visitor) {
        visitor.visitArcher(this);
    }
}
