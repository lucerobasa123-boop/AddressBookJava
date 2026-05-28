import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {

    // HashMap para almacenar contactos
    private HashMap<String, String> contacts;

    // Nombre del archivo CSV
    private final String fileName = "contacts.csv";

    // Constructor
    public AddressBook() {
        contacts = new HashMap<>();
    }

    // Cargar contactos desde archivo
    public void load() {

        try {

            File file = new File(fileName);

            // Si el archivo no existe, lo crea
            if (!file.exists()) {
                file.createNewFile();
                return;
            }

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 2) {

                    String phone = data[0];
                    String name = data[1];

                    contacts.put(phone, name);
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error al cargar contactos.");
        }
    }

    // Guardar contactos en archivo CSV
    public void save() {

        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));

            for (Map.Entry<String, String> contact : contacts.entrySet()) {

                writer.write(contact.getKey() + "," + contact.getValue());

                writer.newLine();
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error al guardar contactos.");
        }
    }

    // Mostrar contactos
    public void list() {

        System.out.println("\nContactos:");

        if (contacts.isEmpty()) {

            System.out.println("No hay contactos guardados.");

        } else {

            for (Map.Entry<String, String> contact : contacts.entrySet()) {

                System.out.println(contact.getKey() + " : " + contact.getValue());
            }
        }
    }

    // Crear contacto
    public void create(String phone, String name) {

        contacts.put(phone, name);

        save();

        System.out.println("Contacto guardado correctamente.");
    }

    // Eliminar contacto
    public void delete(String phone) {

        if (contacts.containsKey(phone)) {

            contacts.remove(phone);

            save();

            System.out.println("Contacto eliminado correctamente.");

        } else {

            System.out.println("No existe un contacto con ese número.");
        }
    }
}