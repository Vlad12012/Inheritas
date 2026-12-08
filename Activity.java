class vehicle {
    int wheels;

    void displayWheels(int wheels){
        this.wheels = wheels;
        System.out.println("Number of wheels: " + wheels);
    }
}

class car extends vehicle {
    int dors;

    void displaydors(int dors){ 
        System.out.println("Number of doors: " + dors);
    }
}

class Volkswagen extends car {
    String brand;
    String model;
    
    void displayBrandModel(String brand, String model) {
        this.model = model;
        this.brand = brand;
        System.out.println("Car brand: " + brand);
        System.out.println("Car model: " + model);
    }
}

public class Activity {
    public static void main(String[] args) {
        Volkswagen volkswagen = new Volkswagen();
        volkswagen.displayWheels(4);
        volkswagen.displayBrandModel("Volkswagen", "Golf");
        volkswagen.displaydors(4);
    }
}