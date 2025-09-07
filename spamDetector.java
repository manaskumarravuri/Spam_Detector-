import java.util.*;

public class spamDetector {

    private static final String[] SPAM_KEYWORDS = {
            "lottery", "winner", "free", "money", "prize",
            "cash", "offer", "urgent", "click", "buy now","check"
    };

    public static boolean isSpam(String message) {

        String lowerMessage = message.toLowerCase();


        for (String keyword : SPAM_KEYWORDS) {
            if (lowerMessage.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a message to check if it's spam:");
        String input = sc.nextLine();

        if (isSpam(input)) {
            System.out.println("⚠️ This message is SPAM.");
        } else {
            System.out.println("✅ This message is NOT spam.");
        }

    }
}
