package model;

import java.util.Random;

public final class Car {
    private static final Random RANDOM = new Random();

    private final String model;
    private final String brand;
    private final String registration;
    private final VehicleType type;

    public Car(String model, String brand, VehicleType type) {
        this(model, brand, type, generateRegistration());
    }

    private Car(String model, String brand, VehicleType type, String registration) {
        if (model == null || model.isBlank() || brand == null || brand.isBlank() || type == null) {
            throw new IllegalArgumentException("Modelo, marca e tipo são obrigatórios.");
        }
        this.model = model.trim();
        this.brand = brand.trim();
        this.type = type;
        this.registration = registration;
    }

    /** Cria uma versão alterada do mesmo veículo, mantendo a matrícula. */
    public Car edited(String newModel, String newBrand, VehicleType newType) {
        return new Car(newModel, newBrand, newType, registration);
    }

    private static String generateRegistration() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        return "" + letters.charAt(RANDOM.nextInt(26)) + letters.charAt(RANDOM.nextInt(26))
                + "-" + (10 + RANDOM.nextInt(90)) + "-"
                + letters.charAt(RANDOM.nextInt(26)) + letters.charAt(RANDOM.nextInt(26));
    }

    public String getModel() { return model; }
    public String getBrand() { return brand; }
    public String getRegistration() { return registration; }
    public VehicleType getType() { return type; }

    public String shortDescription() {
        return registration + "  ·  " + type.getDisplayName() + "  ·  " + brand + " " + model;
    }

    @Override
    public String toString() {
        return shortDescription();
    }
}
