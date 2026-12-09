package com.hexaware.payment;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class AuditWriter implements AutoCloseable {
    private final BufferedWriter writer;

    public AuditWriter(String path) throws IOException {
        this.writer = new BufferedWriter(new FileWriter(path));
    }

    public void writeError(String line) throws IOException {
        writer.write(line);
        writer.newLine();
    }

    @Override
    public void close() throws IOException {
        System.out.println("[AuditWriter] Closing audit writer...");
        writer.close();
    }
}
