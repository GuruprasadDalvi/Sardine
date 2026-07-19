package org.sardine.logger.util.appender;

import org.sardine.logger.model.LogRecord;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;

public class FileAppender implements IAppender, Closeable {


    private String filename = "sardine.txt";
    private Path filePath = Path.of(filename);
    private final BufferedWriter writer;

    public FileAppender () throws IOException {
        System.out.println("Saving logs: "+filePath);
        this.writer = new BufferedWriter(new FileWriter(filePath.toFile(), true));

    }

    public FileAppender(Path path) throws IOException {
        this.filePath = path;
        System.out.println("Saving logs: "+filePath);
        this.writer = new BufferedWriter(new FileWriter(filePath.toFile(), true));
    }


    @Override
    public void append(String data, LogRecord record) {
        try{
            writer.write(data);
            writer.newLine();
            writer.flush();
        }
        catch (Exception e){
            System.out.println("Exception Occurred Writing logs "+e);
            e.printStackTrace();

        }
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }
}
