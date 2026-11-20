public class Main {
    public static void main(String[] args) {
        TravelMap map = new TravelMap();

        map.addConnection("Sofia", "Plovdiv", 150);
        map.addConnection("Plovdiv", "Burgas", 200);
        map.addConnection("Sofia", "Varna", 300);
        map.addConnection("Plovdiv", "Ruse", 450);
        map.addConnection("Burgas", "Ruse", 200);

        System.out.println(map.getShortestPath("Sofia", "Ruse"));
        System.out.println(map.getShortestDistance("Sofia", "Ruse"));
        System.out.println(map.getShortestPath("Varna", "Burgas"));
    }
}