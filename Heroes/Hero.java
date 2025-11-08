package Heroes;

import Visitor.Visitor;

public abstract class Hero {
    protected String name;
    protected int HP = 100;
    protected int damage = 10;
    protected int masterylvl=7;

    protected Hero(String name) {
        this.name = name;
    }

    public void buffDmg(int dmg) {
        damage = damage+dmg;
        System.out.println(name + " got " + dmg + " dmg boost");
    }

    public void heal(int heal) {
        if(HP<0){
            return;
        } else if(HP>=100){
            HP=100;
            System.out.println("Hero has full HP");
        }else{
            HP=HP+heal;
            System.out.println(name + " got " + HP + " hp heal");
        }

    }

    public void train() {
        masterylvl=masterylvl+3;
        System.out.println(name + " got " + masterylvl + " mastery");
    }

    public String getHeroName() {
        return name;
    }

    public abstract void accept(Visitor visitor);


}
