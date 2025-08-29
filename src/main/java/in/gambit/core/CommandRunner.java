package in.gambit.core;

import java.io.IOException;

public class CommandRunner {
    private int run(String command) throws IOException, InterruptedException {
        Process process = Runtime.getRuntime().exec(command);
        return process.waitFor();
    }

    public boolean isFailed(String command) throws IOException, InterruptedException {
        int returnCode = run(command);
        return returnCode != 0;
    }
}
