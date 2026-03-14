package uniqueemail;

import java.util.HashSet;
import java.util.Set;

public class Email {

    private Set<String> email = new HashSet<>();

    public Email(Set<String> email) {
        this.email = email;
    }

    public Set<String> getEmail() {
        return email;
    }

    public void setEmail(Set<String> email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Email{" +
                "email=" + email +
                '}';
    }

    public void register(String newEmail) {
        if (newEmail.equals(getEmail())) {
            System.out.println("Email already registered");
        } else {
            System.out.println("Registered successfully");
            email.add(newEmail);
        }
    }

    public void registeredEmails() {
        for (String Email : email) {
            System.out.println(Email);
        }
    }
}
