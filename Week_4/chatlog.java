import java.util.*;
import java.util.regex.*;

public class chatlog {
    public static void splitchat(String[] chat, String keyword) {
        for (int i = 0; i < chat.length; i++) 
        {
            String[] log = chat[i].split(" ", 3);
            if (log.length < 3) {
                continue;
            }
            filter(log, keyword);

        }

    }

    public static void filter(String[] log, String keyword) {
        String message = log[2];

        if (message.toLowerCase().contains(keyword.toLowerCase())) {
            System.out.println(log[0] + " " + log[1] + ": " + log[2]);
        }
    }

    public static void main(String[] args) {
        String[] chat = {
    "10:05 alice Hello there",
    "10:10 bob How are you?",
    "10:15 john Good morning",
    "bad line"
    };
        System.out.print("Enter keyword : ");
        Scanner s = new Scanner(System.in);
        String keyword = s.nextLine();
        splitchat(chat, keyword);

    }
}