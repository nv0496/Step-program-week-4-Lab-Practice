import java.util.*;

abstract class MagicalStructure {
    protected String structureName;
    protected int magicPower;
    protected String location;
    protected boolean isActive;

    // Base constructor
    public MagicalStructure(String structureName, int magicPower, String location, boolean isActive) {
        this.structureName = structureName;
        this.magicPower = magicPower;
        this.location = location;
        this.isActive = isActive;
    }

    // Overloaded constructor with chaining
    public MagicalStructure(String structureName, int magicPower, String location) {
        this(structureName, magicPower, location, true);
    }

    public MagicalStructure(String structureName, int magicPower) {
        this(structureName, magicPower, "Unknown", true);
    }

    public abstract void castMagicSpell();

    public String getName() {
        return structureName;
    }

    public int getMagicPower() {
        return magicPower;
    }
}

// ================= Subclasses ================= //

class WizardTower extends MagicalStructure {
    private int spellCapacity;
    private String[] knownSpells;

    // Empty tower
    public WizardTower(String name, String location) {
        this(name, 50, location, 5, new String[]{"Fireball"});
    }

    // Tower with basic spells
    public WizardTower(String name, String location, String[] spells) {
        this(name, 80, location, spells.length, spells);
    }

    // Fully equipped
    public WizardTower(String name, int magicPower, String location, int spellCapacity, String[] knownSpells) {
        super(name, magicPower, location);
        this.spellCapacity = spellCapacity;
        this.knownSpells = knownSpells;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " casts a mighty spell from its tower!");
    }

    public int getSpellCapacity() {
        return spellCapacity;
    }

    public void doubleSpellCapacity() {
        this.spellCapacity *= 2;
        System.out.println(structureName + " gains knowledge boost! Capacity doubled.");
    }
}

class EnchantedCastle extends MagicalStructure {
    private int defenseRating;
    private boolean hasDrawbridge;

    // Simple fort
    public EnchantedCastle(String name) {
        this(name, 30, "Central Plains", 100, false);
    }

    // Royal castle
    public EnchantedCastle(String name, String location, int defenseRating) {
        this(name, 50, location, defenseRating, true);
    }

    // Impregnable fortress
    public EnchantedCastle(String name, int magicPower, String location, int defenseRating, boolean hasDrawbridge) {
        super(name, magicPower, location);
        this.defenseRating = defenseRating;
        this.hasDrawbridge = hasDrawbridge;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " radiates protective magic over the land!");
    }

    public void tripleDefense() {
        this.defenseRating *= 3;
        System.out.println(structureName + " gains dragon guard! Defense tripled.");
    }
}

class MysticLibrary extends MagicalStructure {
    private int bookCount;
    private String ancientLanguage;

    // Small library
    public MysticLibrary(String name, int bookCount) {
        this(name, 40, "Hidden Grove", bookCount, "Latin");
    }

    // Ancient collection
    public MysticLibrary(String name, int magicPower, String location, int bookCount, String ancientLanguage) {
        super(name, magicPower, location);
        this.bookCount = bookCount;
        this.ancientLanguage = ancientLanguage;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " whispers ancient incantations...");
    }
}

class DragonLair extends MagicalStructure {
    private String dragonType;
    private int treasureValue;

    // Default lair
    public DragonLair(String dragonType) {
        this(dragonType + " Lair", 100, "Mountain Peaks", dragonType, 500);
    }

    // Custom lair
    public DragonLair(String name, int magicPower, String location, String dragonType, int treasureValue) {
        super(name, magicPower, location);
        this.dragonType = dragonType;
        this.treasureValue = treasureValue;
    }

    @Override
    public void castMagicSpell() {
        System.out.println(structureName + " breathes fiery magic from its dragon guardian!");
    }
}

// ================= Interactions ================= //

class StructureInteractions {
    // Check if two structures can interact
    public static boolean canStructuresInteract(MagicalStructure s1, MagicalStructure s2) {
        if ((s1 instanceof WizardTower && s2 instanceof MysticLibrary) ||
            (s1 instanceof MysticLibrary && s2 instanceof WizardTower)) {
            return true;
        }
        if ((s1 instanceof EnchantedCastle && s2 instanceof DragonLair) ||
            (s1 instanceof DragonLair && s2 instanceof EnchantedCastle)) {
            return true;
        }
        if (s1 instanceof WizardTower && s2 instanceof WizardTower) {
            return true;
        }
        return false;
    }

    // Perform a magic battle
    public static String performMagicBattle(MagicalStructure attacker, MagicalStructure defender) {
        if (attacker.getMagicPower() > defender.getMagicPower()) {
            return attacker.getName() + " wins the magical battle!";
        } else if (attacker.getMagicPower() < defender.getMagicPower()) {
            return defender.getName() + " withstands the attack!";
        } else {
            return "The battle between " + attacker.getName() + " and " + defender.getName() + " ends in a draw!";
        }
    }

    // Calculate total kingdom magic power
    public static int calculateKingdomMagicPower(MagicalStructure[] structures) {
        int total = 0;
        for (MagicalStructure s : structures) {
            total += s.getMagicPower();
        }
        return total;
    }

    // Apply special effects
    public static void applySpecialEffects(MagicalStructure s1, MagicalStructure s2) {
        if (s1 instanceof WizardTower && s2 instanceof MysticLibrary) {
            ((WizardTower) s1).doubleSpellCapacity();
        } else if (s1 instanceof MysticLibrary && s2 instanceof WizardTower) {
            ((WizardTower) s2).doubleSpellCapacity();
        } else if (s1 instanceof EnchantedCastle && s2 instanceof DragonLair) {
            ((EnchantedCastle) s1).tripleDefense();
        } else if (s1 instanceof DragonLair && s2 instanceof EnchantedCastle) {
            ((EnchantedCastle) s2).tripleDefense();
        }
    }
}

// ================= Kingdom Manager ================= //

class KingdomManager {
    public static void categorizeStructures(MagicalStructure[] structures) {
        for (MagicalStructure s : structures) {
            if (s instanceof WizardTower) {
                System.out.println(s.getName() + " is a Wizard Tower.");
            } else if (s instanceof EnchantedCastle) {
                System.out.println(s.getName() + " is an Enchanted Castle.");
            } else if (s instanceof MysticLibrary) {
                System.out.println(s.getName() + " is a Mystic Library.");
            } else if (s instanceof DragonLair) {
                System.out.println(s.getName() + " is a Dragon Lair.");
            }
        }
    }

    public static void calculateTaxes(MagicalStructure[] structures) {
        for (MagicalStructure s : structures) {
            int tax;
            if (s instanceof WizardTower) tax = 50;
            else if (s instanceof EnchantedCastle) tax = 100;
            else if (s instanceof MysticLibrary) tax = 30;
            else tax = 200;
            System.out.println(s.getName() + " pays " + tax + " gold in taxes.");
        }
    }

    public static void determineSpecialization(MagicalStructure[] structures) {
        int magic = 0, defense = 0;
        for (MagicalStructure s : structures) {
            if (s instanceof WizardTower || s instanceof MysticLibrary) magic++;
            if (s instanceof EnchantedCastle || s instanceof DragonLair) defense++;
        }
        if (magic > defense) {
            System.out.println("Kingdom Specialization: Magic-focused");
        } else if (defense > magic) {
            System.out.println("Kingdom Specialization: Defense-focused");
        } else {
            System.out.println("Kingdom Specialization: Balanced");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KINGDOM BUILDER ===");

        MagicalStructure t1 = new WizardTower("Arcane Spire", "North Hill");
        MagicalStructure c1 = new EnchantedCastle("Stormhold");
        MagicalStructure l1 = new MysticLibrary("Ancient Archives", 300);
        MagicalStructure d1 = new DragonLair("Fire Dragon");

        MagicalStructure[] structures = {t1, c1, l1, d1};

        // Categorize
        categorizeStructures(structures);

        // Apply special effects
        if (StructureInteractions.canStructuresInteract(t1, l1)) {
            StructureInteractions.applySpecialEffects(t1, l1);
        }
        if (StructureInteractions.canStructuresInteract(c1, d1)) {
            StructureInteractions.applySpecialEffects(c1, d1);
        }

        // Magic battle
        System.out.println(StructureInteractions.performMagicBattle(t1, d1));

        // Taxes
        calculateTaxes(structures);

        // Kingdom specialization
        determineSpecialization(structures);

        // Total power
        int totalPower = StructureInteractions.calculateKingdomMagicPower(structures);
        System.out.println("Total Kingdom Magic Power: " + totalPower);
    }
}
