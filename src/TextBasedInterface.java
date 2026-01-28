import java.util.Scanner;

public class TextBasedInterface implements UserInterface {
    UIeventHandler handler = null;

    @Override
    public void displayMessage(String message){
        System.out.println(message);
    }
    @Override
    public void start(){
        System.out.println("File Manager Menu:");
        System.out.println("1. List files and directories");
        System.out.println("2. Create a directory");
        System.out.println("3. Delete a file or directory");
        System.out.println("4. Exit program");
        System.out.println("Please enter your choice (1-4)");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter the directory path to list:");
                    String listPath = scanner.next();
                    handler.onList(listPath);
                    break;
                case 2:
                    System.out.println("Enter the directory path to create:");
                    String createPath = scanner.next();
                    handler.onCreate(createPath);
                    break;
                case 3:
                    System.out.println("Enter the file or directory path to delete:");
                    String deletePath = scanner.next();
                    handler.onDelete(deletePath);
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;
            
                default:
                    break;
            }
        }
        
    }
    @Override
    public void suscribe(UIeventHandler handler){
        if(this.handler == null){
            this.handler = handler;
        }
        
    }

}
