package week7.abstract.Latihan;

public class Main {
    public static void main(String[] args) {
        Employ manager = new Manager("Andi", 8000000);
        Employ staff = new Staff("Budi", 4000000);

        manager.displayInfo();
        staff.displayInfo();
    }
}

