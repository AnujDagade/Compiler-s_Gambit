package in.gambit.fileLister;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileNameLister {
    String userHome = System.getProperty("user.home");

    public void genrateList() throws IOException {
        List<Path> paths = Files.list(Path.of(userHome)).toList();
        System.out.println(paths);
    }

}
