public class Rocket implements Vehicle {
    public String name;

    public Rocket(String name) {
        this.name = name;
    }

    @Override
    public void transport() throws InvalidSendingToSpace {
        if (name.equals("Damaged Rocket")) {
            throw new InvalidSendingToSpace("The rocket is damaged.");
        }

        System.out.println("Sending to space...");
    }
}