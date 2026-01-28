import java.io.File;

public class App implements UIeventHandler {
    FileManager fileManager;

    public App() {
        this.fileManager = new FileManager();
        UserInterface ui = new TextBasedInterface();
        ui.suscribe(this);
        ui.start();
    }
    public static void main(String[] args) throws Exception {
        UserInterface ui = new TextBasedInterface();
        ui.suscribe(new App());
        ui.start();
    }
    @Override
    public void onList(String path) {
        this.fileManager.listFiles(path);
    }
    @Override
    public void onCreate(String path) {
        this.fileManager.createDir(path);
    }
    @Override
    public void onDelete(String path) {
        this.fileManager.deleteDirORfile(path);
    }
}
