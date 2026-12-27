package it.maltempo.atacsim.objs;

import java.util.HashMap;
import java.util.Optional;

public class Depot {
    private static Depot instance = null;

    private String name;
    private String address;
    private HashMap<String,Train> trains;

    private Depot(String name, String address) {
        this.name = name;
        this.address = address;
        this.trains = new HashMap<>();
    }

    public static void initialize(String name, String address) {
        if (instance != null)
            throw new RuntimeException("Depot already initialized");
        else
            update(name, address);
    }

    public static void update(String name, String address) {
        instance = new Depot(name, address);
    }

    public static Depot getInstance() {
        if (instance == null)
            throw new RuntimeException("Depot instance not initialized");
        return instance;
    }

    public static boolean isInitialized() {
        return instance != null;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }
    public HashMap<String, Train> getTrains() {
        return trains;
    }

    public void addTrain(Train train) {
        if (trains.containsKey(train.getRegistrationNumber())) {
            System.out.printf("c'è gia un treno nel deposito con matricola: %s!\n",train.getRegistrationNumber());
            return;
        }
        System.out.printf("il treno: %s è stato aggiunto in deposito!\n",train.getRegistrationNumber());
        trains.put(train.getRegistrationNumber(),train);
    }

    public void removeTrain(String registrationNumber) {
        if (!trains.containsKey(registrationNumber)) {
            System.out.printf("Non puoi rottamarlo! Il treno: %s non è presente in deposito!\n", registrationNumber);
            return;
        }
        System.out.printf("Il treno: %s è stato rottamato\n", registrationNumber);
        trains.remove(registrationNumber);
    }

    public void removeTrain(Train train) {
        removeTrain(train.getRegistrationNumber());
    }

    public Optional<Train> getTrain(String registrationNumber) {
        if(!trains.containsKey(registrationNumber)) {
            System.out.printf("In deposito non risulta alcun treno con matricola %s\n", registrationNumber);
            return Optional.empty();
        }
        return Optional.of(trains.get(registrationNumber));
    }

}
