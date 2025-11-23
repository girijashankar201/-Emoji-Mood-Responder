import java.util.*;

public class AdvancedMoodDetector {
    private Scanner scanner;
    private Map<String, String[]> moodResponses;
    
    public AdvancedMoodDetector() {
        scanner = new Scanner(System.in);
        initializeMoodResponses();
    }
    
    private void initializeMoodResponses() {
        moodResponses = new HashMap<>();
        moodResponses.put("happy", new String[]{"You seem cheerful! 😊", "Great to see you smiling! 😄", "Your happiness is contagious! 🌟"});
        moodResponses.put("sad", new String[]{"Cheer up! Here's a virtual hug 🤗", "This too shall pass 💫", "Sending you positive vibes ✨"});
        moodResponses.put("angry", new String[]{"Take a deep breath 🌬️", "Count to ten and breathe 🧘", "Let it go, find your peace ☮️"});
        moodResponses.put("tired", new String[]{"Rest well 😴", "Take a break, you deserve it 💤", "Recharge your batteries 🔋"});
        moodResponses.put("excited", new String[]{"Let's celebrate! 🎉", "That's awesome! 🥳", "Your excitement is electric! ⚡"});
    }
    
    public void run() {
        displayWelcome();
        
        while (true) {
            System.out.print("\nHow are you feeling? ");
            String input = scanner.nextLine().trim();
            
            if (input.equalsIgnoreCase("exit")) {
                break;
            } else if (input.equalsIgnoreCase("help")) {
                displayHelp();
                continue;
            } else if (input.equalsIgnoreCase("moods")) {
                displayAvailableMoods();
                continue;
            }
            
            String response = getSmartResponse(input);
            System.out.println(response);
        }
        
        System.out.println("\n👋 Thanks for using Advanced Mood Detector! 👋");
        scanner.close();
    }
    
    private String getSmartResponse(String input) {
        String lowerInput = input.toLowerCase();
        List<String> detectedMoods = new ArrayList<>();
        
        // Detect all moods in input
        for (String mood : moodResponses.keySet()) {
            if (lowerInput.contains(mood)) {
                detectedMoods.add(mood);
            }
        }
        
        if (detectedMoods.isEmpty()) {
            return "I'm not sure I understand. Type 'help' for assistance. 🤷‍♂️";
        } else if (detectedMoods.size() == 1) {
            String mood = detectedMoods.get(0);
            String[] responses = moodResponses.get(mood);
            return responses[new Random().nextInt(responses.length)]; // Random response
        } else {
            StringBuilder response = new StringBuilder("I detect multiple emotions: ");
            for (String mood : detectedMoods) {
                response.append(mood).append(" ");
            }
            response.append("\nLife is full of mixed feelings! 🌈");
            return response.toString();
        }
    }
    
    private void displayWelcome() {
        System.out.println("🎭 ADVANCED MOOD DETECTOR 🎭");
        System.out.println("=============================");
        System.out.println("Commands:");
        System.out.println("  - Describe your mood");
        System.out.println("  - 'help' - Show help");
        System.out.println("  - 'moods' - List available moods");
        System.out.println("  - 'exit' - Quit application");
        System.out.println("=============================");
    }
    
    private void displayHelp() {
        System.out.println("\n💡 HELP - How to use this app:");
        System.out.println("• Describe your feelings in simple words");
        System.out.println("• Examples: 'I feel happy today', 'I'm tired and sad'");
        System.out.println("• The app will detect your mood and respond");
        System.out.println("• You can express multiple emotions at once");
    }
    
    private void displayAvailableMoods() {
        System.out.println("\n📋 AVAILABLE MOODS:");
        for (String mood : moodResponses.keySet()) {
            System.out.println("• " + mood);
        }
    }
    
    public static void main(String[] args) {
        AdvancedMoodDetector detector = new AdvancedMoodDetector();
        detector.run();
    }
}