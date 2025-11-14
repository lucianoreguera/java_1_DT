package HouseExample;

public class HouseMain {
    public static void main(String[] args) {
        House myHouse = new House();
        myHouse.setDoors(2);
        myHouse.setWindows(4);
        myHouse.setSize(10);

        myHouse.openDoor();
        double area = myHouse.calculateArea();
        System.out.println("El area de la casa es: " + area);
        System.out.println("La casa tiene " + myHouse.getDoors() + " puertas");
        System.out.println("La casa tiene " + myHouse.getWindows() + " ventanas");

        House myHouse2 = new House(4, 8 , 20);

        myHouse2.openDoor();
        double area2 = myHouse2.calculateArea();
        System.out.println("El area de la casa es: " + area2);
        System.out.println("La casa tiene " + myHouse2.getDoors() + " puertas");
        System.out.println("La casa tiene " + myHouse2.getWindows() + " ventanas");
    }
}
