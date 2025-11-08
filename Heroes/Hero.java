package Heroes;

import Visitor.Visitor;

public abstract class Hero {
    protected String name;
    protected int HP = 100;
    protected int damage = 10;

    protected Hero(String name) {
        this.name = name;
    }

    public void buffDmg(int dmg) {
        damage = damage+dmg;
        System.out.println(name + " got " + dmg + " dmg boost");
    }

    public String getHeroName() {
        return name;
    }

    public abstract void accept(Visitor visitor);


}
