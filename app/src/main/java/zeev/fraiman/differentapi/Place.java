package zeev.fraiman.differentapi;

public class Place {
    private final String name;
    private final String address;
    private final int distance;

    public Place(String name, String address, int distance) {
        this.name = name;
        this.address = address;
        this.distance = distance;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getDistance() {
        return distance;
    }
}
