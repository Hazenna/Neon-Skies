
import java.util.*;

interface Start {

    public String name();

    public int gameMode();

    public boolean start();

    public void neonSkies();

    public void neonSkiesSurvival();

}

interface Options {

    public String difficulty();

}

interface Exit {

    public boolean exit();

}

public class MainMenu implements Start, Options, Exit {

    public Scanner s = new Scanner(System.in);
    //Story
    private final State state = new State();
    //Survival
    static Random rand = new Random();
    //Survival Stats
    static int health = 100;
    static int energy = 80;
    static int credits = 50;
    static int day = 1;

    //For Value getters
    private String enteredName;
    private String difficulty = "E"; //Difficulty only for Story sadly
    private int modeNum;
    private String gameMode;

    @Override
    public String name() {

        System.out.print("Enter Your Name: ");
        this.enteredName = s.nextLine();
        return enteredName;
    }

    public String getName() {
        return enteredName;
    }

    @Override
    public int gameMode() {
        System.out.println("Press 1 or 2 to Select Your Gamemode \n1 - Story \n2 - Survival");
        int userChoice = readChoice(1, 2);
        boolean sentinel = true;
        while (sentinel) {
            switch (userChoice) {
                case 1 -> {
                    System.out.println("You Have Chosen Story Mode \nPress P to Start Playing, E to Exit, or D to Select Difficulty " + getName() + ".");
                    this.modeNum = 1;
                    sentinel = false;
                    return modeNum;
                }

                case 2 -> {
                    System.out.println("You Have Chosen Survival Mode \nPress P to Start Playing, or E to Exit " + getName() + ".");
                    this.modeNum = 2;
                    sentinel = false;
                    return modeNum;
                }

                default ->
                    System.out.println("Unnkown Gamemode");
            }

        }
        return userChoice;
    }

    public String getGameMode() {
        if (modeNum == 1) {
            this.gameMode = "Story";
            return gameMode;
        } else if (modeNum == 2) {
            this.gameMode = "Survival";
            return gameMode;
        }
        return null;
    }

    @Override
    public boolean start() {
        String start = s.nextLine();
        if (getGameMode().equals("Story")) {
            if (start.equalsIgnoreCase("p")) {
                System.out.println("Game Running in " + getDifficulty() + " Story Mode");
                System.out.flush();
                neonSkies();
                return true;
            } else if (start.equalsIgnoreCase("e")) {
                exit();
            } else if (start.equalsIgnoreCase("d")) {
                difficulty();
            } else {
                System.out.println("Unknown Command Press P to Start Playing, E to Exit, or D to Select Difficulty");
                start();
                return start();
            }
        } else if (getGameMode().equals("Survival")) {
            if (start.equalsIgnoreCase("p")) {
                System.out.println("Game Running in Survival Mode");
                System.out.flush();
                neonSkiesSurvival();
                return true;
            } else if (start.equalsIgnoreCase("e")) {
                exit();
            }
        } else {
            System.out.println("Unknown Command Press P to Start Playing, E to Exit, or D to Select Difficulty");
            start();
            return start();
        }
        return start();
    }

    @Override
    public String difficulty() {
        System.out.println("Select Difficulty \nE - Easy\nM - Medium\nH - Hard");
        String selectDifficulty = s.nextLine();
        boolean sentinel = true;
        while (sentinel) {
            if (selectDifficulty.equalsIgnoreCase("e")) {
                System.out.println("Easy Mode Selected, Press P to Start Playing, E to Exit, or D to Select Difficulty");
                this.difficulty = "E";
                sentinel = false;
                return difficulty;
            } else if (selectDifficulty.equalsIgnoreCase("m")) {
                System.out.println("Medium Mode Selected, Press P to Start Playing, E to Exit, or D to Select Difficulty");
                this.difficulty = "M";
                sentinel = false;
                return difficulty;
            } else if (selectDifficulty.equalsIgnoreCase("h")) {
                System.out.println("Hard Mode Selected, Press P to Start Playing, E to Exit, or D to Select Difficulty");
                this.difficulty = "H";
                sentinel = false;
                return difficulty;
            } else {
                System.out.println("Not a real Difficulty Mode, Please Select Again");
            }
        }
        start();
        return null;
    }

    public String getDifficulty() {
        switch (difficulty) {
            case "E" -> {
                return "Easy";
            }
            case "M" -> {
                return "Medium";
            }
            case "H" -> {
                return "Hard";
            }
            default -> {
            }
        }
        return null;
    }

    @Override
    public boolean exit() {
        System.out.println("User Has Exited The Game");
        System.exit(0);
        return true;
    }

    //Story
    @Override
    public void neonSkies() {
        printTitle();
        sceneAwakening();
        endGameSummary();
        s.close();
    }

    private void printTitle() {
        System.out.println("============================================");
        System.out.println("       NEON SKIES: THE SHATTERED CIRCUIT    ");
        System.out.println("============================================\n");
    }

    private void sceneAwakening() {
        System.out.println("Scene 1 - Awakening in the Alley\n");
        System.out.println("Cold rain trickles down neon-lit steel walls. Your cybernetic arm flickers.");
        System.out.println("A figure flickers into view - a digital phantom.\n");
        System.out.println("\"You're finally awake. Thought I'd lost you to the data fog.\"");
        System.out.println("A holographic figure speaks: \"You don't remember me, do you? Someone wiped your memory core.\"\n");

        System.out.println("What do you do?");
        System.out.println("1) Ask who the stranger is.");
        System.out.println("2) Check your surroundings for a weapon.");
        System.out.println("3) Run toward the street ahead.");
        System.out.println("4) Inspect your cybernetic arm.");
        int c = readChoice(1, 4);
        switch (c) {
            case 1 -> {
                sceneStrangerOffer();
            }
            case 2 -> {
                sceneCheckSurroundings();
            }
            case 3 -> {
                sceneRunToStreet();
            }
            case 4 -> {
                sceneInspectArm();
            }
        }
    }

    private void sceneStrangerOffer() {
        System.out.println("\nYou: \"Who are you?\"\n");
        System.out.println("Vex: \"Name's Vex. Used to run with you before the blackout. You vanished six months ago.\"");
        System.out.println("Vex: \"You've still got something the Corps want - your key to the Nexus.\"");
        System.out.println("\nHow do you respond?");
        System.out.println("1) Accept Vex's help.");
        System.out.println("2) Refuse and walk away.");
        System.out.println("3) Try to hack Vex's identity signal.");
        int c = readChoice(1, 3);
        switch (c) {
            case 1 -> {
                state.vexAlly = true;
                System.out.println("\nYou accept Vex's help. He becomes an ally.");
                sceneStreetsOfArcadia();
            }
            case 2 -> {
                state.captured = true;
                System.out.println("\nYou walk away. A Corp patrol spots you and you are captured...");
                sceneCyberCoreDetention();
            }
            case 3 -> {
                state.knowsVexIsAI = true;
                System.out.println("\nYou attempt to hack Vex. Access denied - Vex is an AI-hybrid. New information unlocked.");
                sceneStreetsOfArcadia();
            }
        }
    }

    private void sceneCheckSurroundings() {
        System.out.println("\nYou scan the alley. You find:");
        System.out.println("1) A rusted metal pipe.");
        System.out.println("2) A small glowing data chip.");
        System.out.println("3) Ask Vex about 'Project Nexus'.");
        int c = readChoice(1, 3);
        switch (c) {
            case 1 -> {
                state.inventory.add("pipe");
                System.out.println("\nYou pick up the metal pipe. Melee weapon acquired.");
                sceneStreetsOfArcadia();
            }
            case 2 -> {
                state.inventory.add("chip");
                state.partialMemory = true;
                System.out.println("\nYou take the glowing chip. A fragment of memory flickers: PROJECT: NEXUS - SUBJECT-09");
                System.out.println("You feel someone may be tracking that chip.");
                sceneStreetsOfArcadia();
            }
            case 3 -> {
                state.unlockedHiddenLab = true;
                System.out.println("\nYou ask Vex. He refuses to explain fully but mentions secret labs and memory experiments.");
                sceneStreetsOfArcadia();
            }
        }
    }

    private void sceneRunToStreet() {
        System.out.println("\nYou sprint into the neon-lit street. Surveillance drones lock on.");
        System.out.println("What do you do?");
        System.out.println("1) Try to hack the drone mid-chase.");
        System.out.println("2) Hide in a nearby noodle shop.");
        System.out.println("3) Turn and fight the pursuing agents.");
        int c = readChoice(1, 3);
        boolean success;
        switch (c) {
            case 1 -> {
                switch (getDifficulty()) {
                    case "E" -> {
                        success = roll(0.7);
                        if (success) {
                            state.droneCompanion = true;
                            System.out.println("\nYou successfully hacked the drone; it now follows you as a scrappy ally");
                        } else {
                            state.injured = true;
                            System.out.println("\nThe hack fails; the drone grazes you with a stun shot before being jammed. You're injured.");
                        }
                        sceneStreetsOfArcadia();
                    }
                    case "M" -> {
                        success = roll(0.6);
                        if (success) {
                            state.droneCompanion = true;
                            System.out.println("\nYou successfully hack the drone; it now follows you as a scrappy ally.");
                        } else {
                            state.injured = true;
                            System.out.println("\nThe hack fails; the drone grazes you with a stun shot before being jammed. You're injured.");
                        }
                        sceneStreetsOfArcadia();
                    }
                    case "H" -> {
                        success = roll(0.4);
                        if (success) {
                            state.droneCompanion = true;
                            System.out.println("\nYou successfully hack the drone; it now follows you as a scrappy ally.");
                        } else {
                            state.injured = true;
                            System.out.println("\nThe hack fails; the drone grazes you with a stun shot before being jammed. You're injured.");
                        }
                        sceneStreetsOfArcadia();
                    }
                    default -> {
                    }
                }
            }
            case 2 -> {
                state.noodleAlly = true;
                System.out.println("\nYou duck into a crowded noodle shop. A vendor named Rin helps hide you - a potential ally.");
                sceneStreetsOfArcadia();
            }
            case 3 -> {
                state.injured = true;
                System.out.println("\nYou turn and fight. You survive, but you are wounded and your arm takes damage.");
                sceneStreetsOfArcadia();
            }
        }
    }

    private void sceneInspectArm() {
        System.out.println("\nYour cybernetic arm shows: CORE ACCESS: LOCKED - LEVEL 7 CLEARANCE REQUIRED.");
        System.out.println("Options:");
        System.out.println("1) Try to override the lock manually.");
        System.out.println("2) Ask Vex if he has the clearance code.");
        System.out.println("3) Ignore it and move on.");
        int c = readChoice(1, 3);
        boolean success;
        switch (c) {
            case 1 -> {
                switch (getDifficulty()) {
                    case "E" -> {
                        success = roll(0.5);
                        if (success) {
                            state.armUnlocked = true;
                            state.inventory.add("armCannon");
                            System.out.println("\nOverride success: Arm Cannon unlocked. Powerful weapon available.");
                        } else {
                            state.armMalfunction = true;
                            System.out.println("\nOverride failed: the arm temporarily malfunctions (penalty to next combat check).");
                        }
                        sceneStreetsOfArcadia();
                    }
                    case "M" -> {
                        success = roll(0.45);
                        if (success) {
                            state.armUnlocked = true;
                            state.inventory.add("armCannon");
                            System.out.println("\nOverride success: Arm Cannon unlocked. Powerful weapon available.");
                        } else {
                            state.armMalfunction = true;
                            System.out.println("\nOverride failed: the arm temporarily malfunctions (penalty to next combat check).");
                        }
                        sceneStreetsOfArcadia();
                    }
                    case "H" -> {
                        success = roll(0.4);
                        if (success) {
                            state.armUnlocked = true;
                            state.inventory.add("armCannon");
                            System.out.println("\nOverride success: Arm Cannon unlocked. Powerful weapon available.");
                        } else {
                            state.armMalfunction = true;
                            System.out.println("\nOverride failed: the arm temporarily malfunctions (penalty to next combat check).");
                        }
                        sceneStreetsOfArcadia();
                    }
                    default -> {
                    }
                }

            }
            case 2 -> {
                state.trustVex -= 1;
                System.out.println("\nYou ask Vex. He refuses to give the code. Trust decreases slightly.");
                sceneStreetsOfArcadia();
            }
            case 3 -> {
                System.out.println("\nYou decide not to risk it and move on.");
                sceneStreetsOfArcadia();
            }
        }
    }

    private void sceneCyberCoreDetention() {
        System.out.println("\n--- CyberCore Detention ---");
        System.out.println("You wake up in a corporate cell. Guards test you for black-market implants.");
        System.out.println("You can:");
        System.out.println("1) Attempt a stealthy escape.");
        System.out.println("2) Play along and gather info.");
        System.out.println("3) Force a breakout (fight).");
        int c = readChoice(1, 3);
        boolean success;
        switch (c) {
            case 1 -> {
                switch (getDifficulty()) {
                    case "E" -> {
                        success = roll(0.6);
                        if (success) {
                            System.out.println("\nYou sneak out during a shift change and rejoin the streets.");
                            sceneStreetsOfArcadia();
                        } else {
                            System.out.println("\nEscape fails, you're moved to the Corp Lab for experiments.");
                            sceneCorpLabRevelation();
                        }
                    }
                    case "M" -> {
                        success = roll(0.5);
                        if (success) {
                            System.out.println("\nYou sneak out during a shift change and rejoin the streets.");
                            sceneStreetsOfArcadia();
                        } else {
                            System.out.println("\nEscape fails, you're moved to the Corp Lab for experiments.");
                            sceneCorpLabRevelation();
                        }
                    }
                    case "H" -> {
                        success = roll(0.4);
                        if (success) {
                            System.out.println("\nYou sneak out during a shift change and rejoin the streets.");
                            sceneStreetsOfArcadia();
                        } else {
                            System.out.println("\nEscape fails, you're moved to the Corp Lab for experiments.");
                            sceneCorpLabRevelation();
                        }
                    }
                    default -> {
                    }
                }

            }
            case 2 -> {
                System.out.println("\nYou feign compliance and learn of 'Clone & Merge' experiments. This knowledge will matter.");
                state.knowCloneProject = true;
                sceneCorpLabRevelation();
            }
            case 3 -> {
                System.out.println("\nYou fight your way free, but alarms trigger and your path to the Nexus is more dangerous.");
                state.injured = true;
                sceneStreetsOfArcadia();
            }
        }
    }

    private void sceneCorpLabRevelation() {
        System.out.println("\n--- Corp Lab Revelation ---");
        System.out.println("You see a half-constructed clone body with your features. Someone intended to copy you for the Nexus.");
        state.sawClone = true;
        sceneStreetsOfArcadia();
    }

    private void sceneStreetsOfArcadia() {
        System.out.println("\n--- Streets of Arcadia ---");
        System.out.println("Vex: \"We need to get to the Nexus Hub. Choose a route.\"");
        System.out.println("1) Sneak through the Undercity Tunnels.");
        System.out.println("2) Steal a Drone Bike and fly over patrols.");
        System.out.println("3) Confront the Corp Enforcers head-on.");
        int c = readChoice(1, 3);
        switch (c) {
            case 1 ->
                sceneUndercityTunnels();
            case 2 ->
                sceneDroneBikeRoute();
            case 3 ->
                sceneConfrontEnforcers();
        }
    }

    private void sceneUndercityTunnels() {
        System.out.println("\nYou descend into the steaming undercity: rust, steam, and flickering servers.");
        System.out.println("A gang (Rust Rats) blocks your path: \"Toll's a memory file.\"");
        System.out.println("Options:");
        System.out.println("1) Pay with a fake memory file.");
        System.out.println("2) Fight the Rust Rats.");
        System.out.println("3) Hack their implants to distract them.");
        int c = readChoice(1, 3);
        switch (c) {
            case 1 -> {
                if (state.inventory.contains("chip")) {
                    System.out.println("\nYou hand over the chip (fake). The gang lets you pass. You lose the chip.");
                    state.inventory.remove("chip");
                } else {
                    System.out.println("\nYou don't have a chip; the gang demands real currency. You bribe them with credits.");
                }
                reachNexusHub();
            }
            case 2 -> {
                System.out.println("\nYou fight. It's messy but you get through. You're a bit battered.");
                state.injured = true;
                reachNexusHub();
            }
            case 3 -> {
                System.out.println("\nYou successfully hack their implants; the gang turns on itself long enough for you to slip by.");
                state.gainUndergroundAllies = true;
                reachNexusHub();
            }
        }
    }

    private void sceneDroneBikeRoute() {
        System.out.println("\nYou hijack a drone bike and soar through neon air lanes.");
        System.out.println("A corp interceptor drone locks on.");
        System.out.println("Options:");
        System.out.println("1) Dodge and outfly the drone.");
        System.out.println("2) Crash into a comm tower to scramble pursuit (risky).");
        System.out.println("3) Jump off mid-flight and grapple to a rooftop.");
        int c = readChoice(1, 3);
        boolean success;
        switch (c) {
            case 1 -> {
                switch (getDifficulty()) {
                    case "E" -> {
                        success = roll(0.75);
                        if (success) {
                            System.out.println("\nYou outfly the drone and arrive at the Nexus approach safely.");
                        } else {
                            System.out.println("\nThe drone grazes you; you crash nearby but survive with injuries.");
                            state.injured = true;
                        }
                        reachNexusHub();
                    }
                    case "M" -> {
                        success = roll(0.65);
                        if (success) {
                            System.out.println("\nYou outfly the drone and arrive at the Nexus approach safely.");
                        } else {
                            System.out.println("\nThe drone grazes you; you crash nearby but survive with injuries.");
                            state.injured = true;
                        }
                        reachNexusHub();
                    }
                    case "H" -> {
                        success = roll(0.5);
                        if (success) {
                            System.out.println("\nYou outfly the drone and arrive at the Nexus approach safely.");
                        } else {
                            System.out.println("\nThe drone grazes you; you crash nearby but survive with injuries.");
                            state.injured = true;
                        }
                        reachNexusHub();
                    }
                    default -> {
                    }
                }
            }
            case 2 -> {
                System.out.println("\nYou smash into the comm tower. The city's comm grid scrambles - alarms go wild, but you gain a window to approach the Nexus.");
                state.chaosAtNexus = true;
                reachNexusHub();
            }
            case 3 -> {
                System.out.println("\nYou jump and grapple to a rooftop. The stunt impresses Vex and earns you a tactical advantage.");
                state.rooftopAdvantage = true;
                reachNexusHub();
            }
        }
    }

    private void sceneConfrontEnforcers() {
        System.out.println("\nYou stride into a plaza. Four armored Enforcers block the way.");
        System.out.println("Options:");
        System.out.println("1) Hack their targeting systems.");
        System.out.println("2) Use your arm cannon (if available).");
        System.out.println("3) Surrender and hope to escape later.");
        int c = readChoice(1, 3);
        boolean success;
        switch (c) {
            case 1 -> {
                if (getDifficulty().equals("E")) {
                    success = roll(0.65);

                    if (success) {
                        state.acquiredPlasmaRifle = true;
                        System.out.println("\nHack successful - you disable the squad and secure a plasma rifle.");
                    } else {
                        state.injured = true;
                        System.out.println("\nHack fails, you are hit and forced to retreat wounded.");
                    }
                    reachNexusHub();
                } else if (getDifficulty().equals("H")) {
                    success = roll(0.5);

                    if (success) {
                        state.acquiredPlasmaRifle = true;
                        System.out.println("\nHack successful - you disable the squad and secure a plasma rifle.");
                    } else {
                        state.injured = true;
                        System.out.println("\nHack fails, you are hit and forced to retreat wounded.");
                    }
                    reachNexusHub();
                }
                if (getDifficulty().equals("H")) {
                    success = roll(0.4);

                    if (success) {
                        state.acquiredPlasmaRifle = true;
                        System.out.println("\nHack successful - you disable the squad and secure a plasma rifle.");
                    } else {
                        state.injured = true;
                        System.out.println("\nHack fails, you are hit and forced to retreat wounded.");
                    }
                    reachNexusHub();
                }
            }
            case 2 -> {
                if (state.inventory.contains("armCannon")) {
                    System.out.println("\nYour arm cannon roars; the enforcers fall back. You proceed but attract heavy attention.");
                    state.attractedAttention = true;
                } else {
                    System.out.println("\nYour arm isn't armed. You fumble and the enforcers shove you into custody.");
                    state.captured = true;
                    sceneCorpLabRevelation();
                    return;
                }
                reachNexusHub();
            }
            case 3 -> {
                System.out.println("\nYou surrender. In the Corp Lab you witness cloning projects - a startling revelation.");
                state.sawClone = true;
                sceneCorpLabRevelation();
                reachNexusHub();
            }
        }
    }

    private void reachNexusHub() {
        System.out.println("\n--- Approaching the Nexus Hub ---");
        System.out.println("Multiple details you've gathered now converge. The truth is approaching.");
        sceneNexusHub();
    }

    private void sceneNexusHub() {
        System.out.println("\n--- Nexus Hub (Final Act) ---");
        System.out.println("You gain entrance to the Nexus facility. Inside, the interface hums with city-wide consciousness.");
        if (state.sawClone) {
            System.out.println("A clone project you saw earlier confirms the Corps' intentions: copies of you would be merged into the network.");
        }
        if (state.knowsVexIsAI) {
            System.out.println("Vex's AI nature becomes critical: he offers extra insight into the Nexus core.");
        }

        System.out.println("\nFinal choice - what do you do with the Nexus?");
        System.out.println("1) Merge with the AI (Transcendence).");
        System.out.println("2) Destroy the Nexus (Freedom, but costly).");
        System.out.println("3) Take control of the system (Power).");
        int c = readChoice(1, 3);
        switch (c) {
            case 1 -> {
                state.ending = "Transcendence Ending";
                System.out.println("\nYou choose to merge. Consciousness expands. You feel yourself dissolving and becoming the city.");
            }
            case 2 -> {
                state.ending = "Freedom Ending";
                System.out.println("\nYou set the Nexus to self-destruct. Systems crash across the city - many are freed; you sacrifice part of yourself.");
            }
            case 3 -> {
                state.ending = "Power Ending";
                System.out.println("\nYou seize control. The city bends to your decisions. Order, or tyranny - that depends on you.");
            }
        }
    }

    private void endGameSummary() {
        System.out.println("\n--- Endgame Summary ---");
        System.out.println("Inventory: " + state.inventory);
        System.out.println("Allies: " + (state.vexAlly ? "Vex" : "None") + (state.noodleAlly ? ", Rin" : "") + (state.droneCompanion ? ", Drone" : ""));
        System.out.println("Flags:");
        System.out.println("  Partial Memory: " + state.partialMemory);
        System.out.println("  Saw Clone Project: " + state.sawClone);
        System.out.println("  Arm Cannon Unlocked: " + state.armUnlocked);
        System.out.println("  Injured: " + state.injured);
        System.out.println("Final Ending: " + (state.ending == null ? "Unknown (early exit)" : state.ending));
        System.out.println("\nThanks for playing Neon Skies!\n");
    }

    private int readChoice(int min, int max) {
        while (true) {
            System.out.print("> ");
            String line = s.nextLine().trim();
            try {
                int c = Integer.parseInt(line);
                if (c >= min && c <= max) {
                    return c;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Enter a number between " + min + " and " + max + ".");
        }
    }

    private boolean roll(double p) {
        return Math.random() < p;
    }

    private static class State {

        Set<String> inventory = new HashSet<>();
        boolean vexAlly = false;
        boolean knowsVexIsAI = false;
        boolean partialMemory = false;
        boolean captured = false;
        boolean noodleAlly = false;
        boolean droneCompanion = false;
        boolean armUnlocked = false;
        boolean armMalfunction = false;
        boolean injured = false;
        boolean unlockedHiddenLab = false;
        boolean gainUndergroundAllies = false;
        boolean acquiredPlasmaRifle = false;
        boolean attractedAttention = false;
        boolean chaosAtNexus = false;
        boolean rooftopAdvantage = false;
        boolean knowCloneProject = false;
        boolean sawClone = false;
        int trustVex = 0;
        String ending = null;
    }

    //Survival
    static void showStats() {
        System.out.println("Health: " + health + " | Energy: " + energy + " | Credits: " + credits);
    }

    private void dailyChoices() {
        System.out.println("Choose your action:");
        System.out.println("1. Scavenge for supplies");
        System.out.println("2. Hack a terminal");
        System.out.println("3. Trade in the market");
        System.out.println("4. Rest for the day");
        System.out.print("> ");

        int choice = readChoice(1, 4);
        switch (choice) {
            case 1 ->
                scavenge();
            case 2 ->
                hack();
            case 3 ->
                trade();
            case 4 ->
                rest();
            default ->
                System.out.println("You hesitate... time passes.");
        }
    }

    static void scavenge() {
        System.out.println("You search the ruins...");
        int find = rand.nextInt(3);
        switch (find) {
            case 0 -> {
                System.out.println("You find some medical supplies!");
                health += 10;
            }
            case 1 -> {
                System.out.println("You stumble into a gang ambush!");
                health -= 20;
            }
            default -> {
                System.out.println("You find 15 credits worth of scrap.");
                credits += 15;
            }
        }
    }

    void hack() {
        System.out.println("You connect your cyberdeck...");
        switch (getDifficulty()) {
            case "Easy" -> {
                int success = rand.nextInt(100);
                if (success < 50) {
                    System.out.println("You steal 30 credits from a Corp terminal!");
                    credits += 30;
                    energy -= 10;
                } else {
                    System.out.println("Security trace detected! You lose 15 health.");
                    health -= 15;
                }
            }
            case "Medium" -> {
                int success = rand.nextInt(85);
                if (success < 50) {
                    System.out.println("You steal 30 credits from a Corp terminal!");
                    credits += 30;
                    energy -= 10;
                } else {
                    System.out.println("Security trace detected! You lose 15 health.");
                    health -= 15;
                }
            }
            case "Hard" -> {
                int success = rand.nextInt(60);
                if (success < 50) {
                    System.out.println("You steal 30 credits from a Corp terminal!");
                    credits += 30;
                    energy -= 10;
                } else {
                    System.out.println("Security trace detected! You lose 15 health.");
                    health -= 15;
                }
            }
            default -> {
            }
        }

    }

    void trade() {
        System.out.println("You visit the neon market. Traders eye you cautiously.");
        System.out.println("Spend 20 credits to restore 20 energy? (y/n)");
        char c = s.next().toLowerCase().charAt(0);
        if (c == 'y' && credits >= 20) {
            credits -= 20;
            energy += 20;
            System.out.println("You restock your nutrient packs.");
        } else {
            System.out.println("You leave empty-handed.");
        }
    }

    static void rest() {
        System.out.println("You find a quiet corner to rest...");
        energy += 30;
        if (energy > 100) {
            energy = 100;
        }
    }

    void randomEvent() {
        switch (getDifficulty()) {
            case "Easy" -> {
                int event = rand.nextInt(10);
                if (event < 2) {
                    System.out.println("⚠ A drone patrol scans the area. You hide just in time.");
                } else if (event == 5) {
                    System.out.println("✨ You encounter a rogue AI offering help. +10 health");
                    health += 10;
                } else if (event == 9) {
                    System.out.println("💥 Explosion nearby! You take 10 damage.");
                    health -= 10;
                }
            }
            case "Medium" -> {
                int event = rand.nextInt(20);
                if (event < 2) {
                    System.out.println("⚠ A drone patrol scans the area. You hide just in time.");
                } else if (event == 5) {
                    System.out.println("✨ You encounter a rogue AI offering help. +10 health");
                    health += 10;
                } else if (event == 9) {
                    System.out.println("💥 Explosion nearby! You take 10 damage.");
                    health -= 10;
                }
            }
            case "Hard" -> {
                int event = rand.nextInt(30);
                if (event < 2) {
                    System.out.println("⚠ A drone patrol scans the area. You hide just in time.");
                } else if (event == 5) {
                    System.out.println("✨ You encounter a rogue AI offering help. +10 health");
                    health += 10;
                } else if (event == 9) {
                    System.out.println("💥 Explosion nearby! You take 10 damage.");
                    health -= 10;
                }
            }
            default -> {
            }
        }
    }

    @Override
    public void neonSkiesSurvival() {
        System.out.println("=== NEON SKIES: SURVIVAL PROTOCOL ===");
        System.out.println("You awaken beneath the fractured city of Arcadia...");

        while (health > 0 && day <= 7) {
            System.out.println("\n--- DAY " + day + " ---");
            showStats();
            dailyChoices();
            randomEvent();
            energy -= 10;
            if (energy <= 0) {
                System.out.println("You collapse from exhaustion...");
                health -= 30;
                energy = 20;
            }
            day++;
        }

        if (health <= 0) {
            System.out.println("\n You didn't survive the chaos of Arcadia.");
        } else {
            System.out.println("\n You survived the 7 days. The city reboots... but at what cost?");
        }
    }

    public static void main(String[] args) {
        MainMenu menu = new MainMenu();

        menu.name();
        menu.gameMode();
        menu.start();
    }

}
