public class Main {
    public static void main(String[] args) {

        ContactsManager manager = new ContactsManager();

        // Ajout des contacts
        manager.addContact(new Contact("Jean Dupont", "0102030405"));
        manager.addContact(new Contact("Marie Claire", "0708091011"));
        manager.addContact(new Contact("Paul Martin", "0504030201"));
        manager.addContact(new Contact("Alice Kouassi", "0606060606"));
        manager.addContact(new Contact("David Kone", "0808080808"));

        // Afficher tous les contacts
        System.out.println("Liste des contacts :");
        manager.showAllContacts();

        // Recherche
        System.out.println("\nRecherche d'un contact :");
        Contact result = manager.findContactByName("Alice Kouassi");

        if (result != null) {
            System.out.println("Contact trouvé :");
            result.display();
        } else {
            System.out.println("Contact introuvable");
        }
    }
}
