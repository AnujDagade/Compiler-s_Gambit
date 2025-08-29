package in.gambit.core;

import in.gambit.fileLister.FileNameLister;

import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException {
        CommandRunner commandRunner = new CommandRunner();
        FileNameLister fileNameLister = new FileNameLister();
        fileNameLister.genrateList();

        boolean isCmpltnFailed = false;
        try {
           isCmpltnFailed = commandRunner.isFailed(args[0]);
           System.out.println("Compilation "+ isCmpltnFailed+ " " + args[0]);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
