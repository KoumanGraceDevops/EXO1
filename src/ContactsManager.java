public class ContactsManager {

    private Contact[] contactList = new Contact[100];
    private int totalContacts = 0;

    // Ajouter un contact
    public void addContact(Contact contact) {
        if (totalContacts < contactList.length) {
            contactList[totalContacts] = contact;
            totalContacts++;
        }
    }

    // Rechercher un contact
    public Contact findContactByName(String name) {
        for (int i = 0; i < totalContacts; i++) {
            if (contactList[i].fullName.equalsIgnoreCase(name)) {
                return contactList[i];
            }
        }
        return null;
    }

    // Afficher tous les contacts
    public void showAllContacts() {
        for (int i = 0; i < totalContacts; i++) {
            contactList[i].display();
        }
    }
}
