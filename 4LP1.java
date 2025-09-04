import java.util.*;

public class VirtualPet {
    // Fields
    private final String petId; // unique per pet
    private String petName;
    private String species;
    private int age;
    private int happiness;
    private int health;
    private int evolutionStageIndex;

    // Static fields
    private static final String[] EVOLUTION_STAGES = {"Egg", "Baby", "Child", "Teen", "Adult", "Elder"};
    private static int totalPetsCreated = 0;

    // ====== Constructors with this() chaining ======

    // Default constructor (egg with random species)
    public VirtualPet() {
        this("Mysterious Egg", randomSpecies(), 0, 50, 50, 0);
    }

    // Constructor with name only (baby stage)
    public VirtualPet(String petName) {
        this(petName, randomSpecies(), 0, 60, 60, 1);
    }

    // Constructor with name + species (child stage)
    public VirtualPet(String petName, String species) {
        this(petName, species, 0, 70, 70, 2);
    }

    // Full constructor
    public VirtualPet(String petName, String species, int age, int happiness, int health, int evolutionStageIndex) {
        this.petId = generatePetId();
        this.petName = petName;
        this.species = species;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.evolutionStageIndex = evolutionStageIndex;
        totalPetsCreated++;
        System.out.println("Pet created: " + petName + " (" + this.petId + ") at stage " + getPetStatus());
    }

    // ====== Methods ======

    // Feeding increases health
    public void feedPet() {
        if (!isGhost()) {
            this.health = Math.min(100, this.health + 10);
            System.out.println(petName + " was fed. Health: " + health);
        }
    }

    // Playing increases happiness but lowers health a bit
    public void playWithPet() {
        if (!isGhost()) {
            this.happiness = Math.min(100, this.happiness + 15);
            this.health = Math.max(0, this.health - 5);
            System.out.println(petName + " played! Happiness: " + happiness + ", Health: " + health);
            checkIfDead();
        }
    }

    // Healing restores health
    public void healPet() {
        if (!isGhost()) {
            this.health = Math.min(100, this.health + 20);
            System.out.println(petName + " was healed. Health: " + health);
        }
    }

    // Simulate a day: pet ages, happiness/health fluctuate
    public void simulateDay() {
        if (!isGhost()) {
            age++;
            Random r = new Random();
            happiness = Math.max(0, happiness + r.nextInt(11) - 5); // random ±5
            health = Math.max(0, health + r.nextInt(11) - 5);
            System.out.println(petName + " lived another day. Age: " + age);
            checkIfDead();
            evolvePet();
        } else {
            System.out.println(petName + " haunts the daycare...");
        }
    }

    // Evolution logic
    public void evolvePet() {
        if (!isGhost() && evolutionStageIndex < EVOLUTION_STAGES.length - 1) {
            if (age > (evolutionStageIndex + 1) * 2 && happiness > 30 && health > 30) {
                evolutionStageIndex++;
                System.out.println(petName + " evolved into " + getPetStatus() + "!");
            }
        }
    }

    // Pet dies and becomes a ghost
    private void checkIfDead() {
        if (health <= 0 && !isGhost()) {
            this.species = "Ghost";
            this.evolutionStageIndex = -1;
            System.out.println(petName + " has died and become a Ghost...");
        }
    }

    public String getPetStatus() {
        if (isGhost()) return "Ghost";
        return EVOLUTION_STAGES[evolutionStageIndex];
    }

    public boolean isGhost() {
        return evolutionStageIndex == -1;
    }

    // ====== Static helper methods ======
    private static String randomSpecies() {
        String[] speciesOptions = {"Dragon", "Phoenix", "Unicorn", "Slime", "Robot"};
        return speciesOptions[new Random().nextInt(speciesOptions.length)];
    }

    public static String generatePetId() {
        return "PET-" + UUID.randomUUID().toString().substring(0, 8);
    }

    // ====== Display ======
    public void displayPetInfo() {
        System.out.println("\n--- PET INFO ---");
        System.out.println("ID: " + petId);
        System.out.println("Name: " + petName);
        System.out.println("Species: " + species);
        System.out.println("Stage: " + getPetStatus());
        System.out.println("Age: " + age);
        System.out.println("Happiness: " + happiness);
        System.out.println("Health: " + health);
        System.out.println("-----------------");
    }

    // ====== Main simulation ======
    public static void main(String[] args) {
        System.out.println("=== VIRTUAL PET DAYCARE ===");

        // Create pets using different constructors
        VirtualPet pet1 = new VirtualPet(); // mysterious egg
        VirtualPet pet2 = new VirtualPet("Fluffy"); // baby
        VirtualPet pet3 = new VirtualPet("Sparky", "Dragon"); // child
        VirtualPet pet4 = new VirtualPet("Shadow", "Phoenix", 3, 80, 90, 3); // full custom

        // Daycare simulation
        List<VirtualPet> daycare = Arrays.asList(pet1, pet2, pet3, pet4);

        for (int day = 1; day <= 5; day++) {
            System.out.println("\n=== Day " + day + " ===");
            for (VirtualPet pet : daycare) {
                pet.simulateDay();
                pet.feedPet();
                pet.playWithPet();
                pet.healPet();
                pet.displayPetInfo();
            }
        }

        System.out.println("\nTotal Pets Created: " + VirtualPet.totalPetsCreated);
    }
}
