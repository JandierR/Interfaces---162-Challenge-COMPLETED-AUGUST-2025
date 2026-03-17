import java.util.ArrayList;
import java.util.List;

public class Test implements TestInterface {
    String name;
    String weapon; //Might be private
    int hitPoints;
    int strength;




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    @Override
    public String toString() {
        return "Test{" +
                "name='" + name + '\'' +
                ", weapon='" + weapon + '\'' +
                ", hitPoints=" + hitPoints +
                ", strength=" + strength +
                '}';
    }

    @Override
    public List<String> write() {
        List<String> values = new ArrayList<>();
        values.add(0, this.name);
        values.add(1, this.weapon);
        values.add(2, " " + this.hitPoints);
        values.add(3, " " + this.strength);
        return values;
    }

    @Override
    public void read(List<String> list) {
        if (list != null && !list.isEmpty()) {
            this.name = list.get(0);
            this.weapon = list.get(1);
            this.hitPoints = Integer.parseInt(list.get(2));
            this.strength = Integer.parseInt(list.get(3));

        }
    }
}
