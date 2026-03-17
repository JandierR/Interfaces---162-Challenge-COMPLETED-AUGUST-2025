    enum Geometry{LINE, POINT, POLYGON}
    enum Color{BLACK, BLUE, GREEN, RED, ORANGE}
    enum PointMarker{CIRCLE, PUSH_PIN, STAR, SQUARE, TRIANGLE}
    enum LineMarker{DASHED, DOTTED, SOLID}

    public interface Mappable {


    String JSON_PROPERTY = """
            "properties":{%s} """;

    String getLabel();

    Geometry getShape();

    String getMarker();



    default String toJSON() {
            return """
                    "Type": "%s", "Label": "%s", "Marker": "%s"  """
                    .formatted(getShape(), getLabel(), getMarker());

    }

    static void mapIt(Mappable mappable){
        System.out.println(JSON_PROPERTY.formatted(mappable.toJSON()));
    }















}
