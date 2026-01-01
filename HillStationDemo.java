class HillStation {
    void location() {
        System.out.println("Location is:");
    }

    void famousFor() {
        System.out.println("Famous for:");
    }
}

class Manali extends HillStation {
    @Override
    void location() {
        System.out.println("Manali is in Himachal Pradesh");
    }

    @Override
    void famousFor() {
        System.out.println("It is famous for Hadimba Temple and adventure sports");
    }
}

public class HillStationDemo {
    public static void main(String[] args) {
        HillStation a = new HillStation();
        HillStation m = new Manali();   // polymorphism

        a.location();
        a.famousFor();

        m.location();    // calls Manali's methods
        m.famousFor();
    }
}
