enum UtilityType{ELECTRICITY, GAS, FIBER_OPTIC, WATER }
public class UtilityLine implements Mappable{
    private String name;
    private UtilityType utilityType;

    public UtilityLine(String name, UtilityType utilityType) {
        this.name = name;
        this.utilityType = utilityType;
    }


    @Override
    public String getLabel() {
        return name + "(" + utilityType + ")";
    }

    @Override
    public Geometry getShape() {
        return Geometry.LINE;
    }

    @Override
    public String getMarker() {
        return switch (utilityType){
            case GAS -> Color.ORANGE + " " + LineMarker.DASHED;
            case WATER -> Color.BLUE + " " + LineMarker.SOLID;
            case ELECTRICITY -> Color.RED + " " + LineMarker.DASHED;
            case FIBER_OPTIC -> Color.GREEN + " " + LineMarker.DASHED;
            default -> Color.BLACK + " " + LineMarker.DOTTED;
        };
    }

    @Override
    public String toJSON() {
        return Mappable.super.toJSON() + """
                "name": "%s", "utility": "%s" """.formatted(name, utilityType);
    }

}
