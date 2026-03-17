import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Mappable> mappables = new ArrayList<>();
        mappables.add(new Building(UsageType.ENTERTAINMENT, "Garrison"));
        mappables.add(new Building(UsageType.GOVERNMENT, "Police Station"));

        mappables.add(new UtilityLine("Chocolate Company", UtilityType.WATER));
        mappables.add(new UtilityLine("Shelby's company", UtilityType.ELECTRICITY));

        for (var m : mappables) {
            Mappable.mapIt(m);
        }
    }
}
