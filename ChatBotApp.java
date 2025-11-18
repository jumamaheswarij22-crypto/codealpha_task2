import java.util.*;

// ----- Class: ChatBot -----
class ChatBot {
    private String name;
    private Map<String, String> responses;

    public ChatBot(String name) {
        this.name = name;
        responses = new HashMap<>();
        initializeResponses();
    }

    // Initialize common responses
    private void initializeResponses() {
        responses.put("hi", "Hello! How can I help you today?");
        responses.put("hello", "Hi there! How are you?");
        responses.put("how are you", "I'm just a bot, but I'm doing great! How about you?");
        responses.put("your name", "I am " + name + ", your friendly chatbot.");
        responses.put("help", "Sure! You can ask me about the weather, time, or simple questions.");
        responses.put("bye", "Goodbye! Have a nice day!");
        responses.put("time", "I can tell you the current time. Just ask!");
        responses.put("date", "I can tell you today's date. Just ask!");
    }

    // Generate response based on user input
    public String getResponse(String input) {
        input = input.toLowerCase();

        // Check for keywords
        for(String key : responses.keySet()) {
            if(input.contains(key)) {
                if(key.equals("time")) {
                    return "Current time: " + java.time.LocalTime.now().withNano(0);
                }
                if(key.equals("date")) {
                    return "Today's date: " + java.time.LocalDate.now();
                }
                return responses.get(key);
            }
        }
        return "Sorry, I didn't understand that. Can you rephrase?";
    }
}

// ----- Main Class -----
public class ChatBotApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ChatBot bot = new ChatBot("CodeAlphaBot");

        System.out.println("🤖 Welcome to " + bot.getResponse("your name"));
        System.out.println("Type 'bye' to exit.");

        while(true) {
            System.out.print("\nYou: ");
            String userInput = sc.nextLine();

            String botReply = bot.getResponse(userInput);
            System.out.println("Bot: " + botReply);

            if(userInput.equalsIgnoreCase("bye")) break;
        }

        System.out.println("Chat ended. 👋");
        sc.close();
    }
}
