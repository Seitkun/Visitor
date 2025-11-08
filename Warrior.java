public class Warrior implements Unit{

    @Override
    public void accept(Visitor visitor) {
        visitor.visitWarrior(this);
    }
}
