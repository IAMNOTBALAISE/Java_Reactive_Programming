package org.example.sec2.Assignment;

import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;

public class FileServiceImpl implements FileService {



    private static final Logger logger = Logger.getLogger(FileServiceImpl.class.getName());

    private static final Path PATH = Path.of("src/main/resources/sec2");



    @Override
    public Mono<String> read(String fileName) {
        return Mono.fromCallable(() -> Files.readString(PATH.resolve(fileName)));
    }

    @Override
    public Mono<Void> write(String fileName, String content) {

        return Mono.fromRunnable(() -> writeFile(fileName, content));

    }

    @Override
    public Mono<Void> delete(String fileName) {

        return Mono.fromRunnable(() -> deleteFile(fileName));
    }

    private void writeFile(String fileName, String content) {

        try {
            Files.writeString(PATH.resolve(fileName), content);
            logger.info("Successfully Written " + fileName + " to " + PATH);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void deleteFile(String fileName) {

        try {
            Files.delete(PATH.resolve(fileName));
            logger.info("Successfully deleted " + fileName + " to " + PATH);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
