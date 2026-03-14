package uniqueemail;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<String> emails = new HashSet<>();

        emails.add("priya@gmail.com");

        Email email = new Email(emails);

        email.registeredEmails();

        email.register("banupriya@gmail.com");

        email.registeredEmails();
    }

}
