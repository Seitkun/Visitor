public class Ranger implements Unit {


    @Override
    public void accept(Visitor visitor) {
        visitor.visitRanger(this);
    }
}
