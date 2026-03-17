enum UsageType{ENTERTAINMENT, SPORTS, GOVERNMENT, RESIDENTIAL}

public class Building implements Mappable {
    private String name;
    private UsageType usageType;

    public Building(UsageType usageType, String name) {
        this.usageType = usageType;
        this.name = name;
    }

    @Override
    public String getLabel() {
        return name + "(" + usageType + ")";
    }

    @Override
    public Geometry getShape() {
        return Geometry.POINT;
    }

    @Override
    public String getMarker() {
        return switch (usageType) {
            case ENTERTAINMENT -> Color.GREEN + " " + PointMarker.SQUARE;
            case SPORTS -> Color.BLUE + " " + PointMarker.STAR;
            case GOVERNMENT -> Color.RED + " " + PointMarker.PUSH_PIN;
            case RESIDENTIAL -> Color.ORANGE + " " + PointMarker.TRIANGLE;
            default -> Color.BLACK + " " + PointMarker.CIRCLE;
        };
    }

    @Override
    public String toJSON() {
        return Mappable.super.toJSON() + """
                "name": "%s", "usage": "%s" """ .formatted(name, usageType);
    }
}
