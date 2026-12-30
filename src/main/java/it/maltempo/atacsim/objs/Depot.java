package it.maltempo.atacsim.objs;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.*;

public class Depot {
    private static Depot instance = null;

    private static final String FILE_PATH = "deposito.json";
    private static final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);

    @JsonProperty("nome_deposito")
    private String name;
    @JsonProperty("indirizzo_deposito")
    private String address;
    @JsonProperty("treni_in_deposito")
    private HashMap<String,Train> trains;

    private Depot(String name, String address) {
        this.name = name;
        this.address = address;
        this.trains = new HashMap<>();
    }

    private Depot() {
        this.trains = new HashMap<>();
    }

    public static void initialize(String name, String address) {
        if (instance != null)
            throw new RuntimeException("Depot already initialized");
        else
            instance = new Depot(name, address);
    }

    public void update(String name, String address) {
        this.name = name;
        this.address = address;
        saveToJson();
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

    public Map<String, Train> getTrains() {
        return Collections.unmodifiableMap(trains);
    }

    public void addTrain(Train train) {
        Objects.requireNonNull(train, "train cannot be null");

        String registrationNumber = train.getRegistrationNumber();
        if (trains.putIfAbsent(registrationNumber, train) != null) {
            System.out.printf("c'è gia un treno nel deposito con matricola: %s!\n",train.getRegistrationNumber());
            return;
        }

        saveToJson();

        System.out.printf("il treno: %s è stato aggiunto in deposito!\n",train.getRegistrationNumber());

    }

    public void removeTrain(String registrationNumber) {
        Train removedTrain = trains.remove(registrationNumber);

        if (removedTrain == null) {
            System.out.printf("Il treno %s non è presente in deposito!%n", registrationNumber);
            return;
        }

        saveToJson();

        System.out.printf("Il treno: %s è stato rottamato\n", registrationNumber);
    }

    public void removeTrain(Train train) {
        removeTrain(train.getRegistrationNumber());

    }

    public Optional<Train> getTrain(String registrationNumber) {
        return Optional.ofNullable(trains.get(registrationNumber));
    }

    public void saveToJson() {
        try {
            mapper.writeValue(new File(FILE_PATH), this);

            System.out.println("Deposito salvato correttamente!");

        } catch (IOException e) {
            throw new RuntimeException("Errore durante il salvataggio del deposito", e);
        }
    }

    public static void loadFromJson() {
        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                throw new IllegalStateException( "File deposito.json non trovato!");
            }

            Depot loadedDepot = mapper.readValue(file, Depot.class);

            if (loadedDepot.trains == null) {
                loadedDepot.trains = new HashMap<>();
            }

            instance = loadedDepot;

            System.out.println("Deposito caricato correttamente!");

        } catch (IOException e) {
            throw new RuntimeException("Errore durante il caricamento del deposito", e);
        }
    }

}
