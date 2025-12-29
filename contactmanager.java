import java.util.HashMap;

public class contactmanager {

    private HashMap<String, String> contacts = new HashMap<>();

    public contactmanager() {
        contacts.put("teacher@gmail.com", "Teacher");
        contacts.put("admin@gmail.com", "Admin");
        contacts.put("virdirajdeepsingh68@gmail.com", "Raj");
        contacts.put("rajdeepsinghvirdi12@gmail.com", "Rajdeep");
    }

    public void searchContact(String email) {
        if (contacts.containsKey(email))
            System.out.println("Contact Found: " + contacts.get(email));
        else
            System.out.println("Contact not found");
    }
}

