import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

        addressBook.load();

        int option;

        do {

            System.out.println("\n===== AGENDA TELEFÓNICA =====");
            System.out.println("1. Mostrar contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:

                    addressBook.list();

                    break;

                case 2:

                    System.out.print("Ingresa el número telefónico: ");
                    String phone = scanner.nextLine();

                    System.out.print("Ingresa el nombre: ");
                    String name = scanner.nextLine();

                    addressBook.create(phone, name);

                    break;

                case 3:

                    System.out.print("Ingresa el número telefónico a eliminar: ");
                    String deletePhone = scanner.nextLine();

                    addressBook.delete(deletePhone);

                    break;

                case 4:

                    System.out.println("Programa finalizado.");

                    break;

                default:

                    System.out.println("Opción no válida.");
            }

        } while (option != 4);

        scanner.close();
    }
}