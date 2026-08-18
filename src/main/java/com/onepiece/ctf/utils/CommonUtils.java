package com.onepiece.ctf.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;

public class CommonUtils {

    public static String normalize(String input) {
        if (input == null) return "";
        String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
        normalized = normalized.replaceAll("\\p{M}", ""); // remove accents
        return normalized.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    public static String getFileContent(Path path) {
        if (path == null) {
            System.err.println("getFileContent: path is null");
            return null;
        }

        if (!Files.exists(path)) {
            System.err.println("getFileContent: file does not exist -> " + path);
            return null;
        }

        try {
            byte[] bytes = Files.readAllBytes(path);
            return new String(bytes, StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            System.err.println("getFileContent: failed to read " + path + " -> " + e.getMessage());
            return null;
        }
    }

}
