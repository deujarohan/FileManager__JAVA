import java.io.File;

public class FileManager {
    public void listFiles(String directoryPath) {
        File dir = new File(directoryPath);
        if(dir.isDirectory() && dir.exists()) {
            File[] contents = dir.listFiles();
            if(contents != null) {
                for(File file : contents) {
                    if(file.isDirectory()) {
                        System.out.println("[DIR] " + file.getName());
                    } else {
                        System.out.println("[FILE] " + file.getName());
                    }
                }
            }
            else {
                System.out.println("The directory is empty or cannot be read.");
            }
        }
        else {
            System.out.println("The specified path is not a valid directory.");
        }
    }
    public void createDir(String directoryPath) {
        File dir = new File(directoryPath);
        if(dir.mkdir()) {
            System.out.println("Directory created successfully: " + directoryPath);
        }
        else {
            System.out.println("Failed to create directory: " + directoryPath); 
        }
    }
    public void deleteDirORfile(String dirORfile) {
        File file = new File(dirORfile);
        if(file.delete()) {
            System.out.println("Deleted successfully: " + dirORfile);
        }
        else {
            System.out.println("Failed to delete: " + dirORfile);
        }
    }
}
