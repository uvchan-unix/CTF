//package com.onepiece.ctf.utils;
//
//import java.io.IOException;
//import java.nio.file.*;
//import java.nio.charset.StandardCharsets;
//import java.util.*;
//
///**
// * Run this once to populate:
// * C:\Users\magesh-23830\IdeaProjects\ctf-2025\src\main\resources\assets\loguetown\library
// *
// * It will create 300 files (mix of .txt and .jpeg). Some files are named
// * thematically and roger_logbook.txt will contain the provided logbook content.
// */
//public class GenerateLibraryFiles {
//
//    private static final Path BASE = Paths.get(
//            "C:", "Users", "magesh-23830", "IdeaProjects", "ctf-2025",
//            "src", "main", "resources", "assets", "loguetown", "library");
//
//    public static void main(String[] args) throws IOException {
//        Files.createDirectories(BASE);
//        System.out.println("Creating library files in: " + BASE.toAbsolutePath());
//
//        List<String> locations = Arrays.asList(
//                "Alabasta", "Wano", "MistRainbow", "Loguetown", "Sabaody", "DrumIsland",
//                "Skypiea", "EniesLobby", "Water7", "FishmanIsle", "Ohara", "Arabasta",
//                "Jaya", "Shandora", "Flevance", "Mariejois", "ImpelDown", "Marineford",
//                "Portgas", "Nanohana", "EastBlue", "WestBlue", "SouthBlue", "NorthBlue",
//                "RedLine", "Raftel", "LittleGarden", "PunkHazard", "Dressrosa", "Zou",
//                "Onigashima", "Udon", "Wassam", "EternalPose", "ShellTown", "Baratie",
//                "GoaKingdom", "LogueTown", "Alcazar", "ArabastaPalace", "BlueDeep",
//                "GoldenDunes", "HiddenCove", "NorthPort", "SouthHarbor", "SkyArch",
//                "CoralReef", "IsleOfGiants", "WhisperValley", "SilentShoal", "ScentGrove"
//        );
//
//        List<String> descriptors = Arrays.asList(
//                "map", "notes", "diary", "log", "collection", "manifest", "blueprint",
//                "survey", "report", "sketch", "tale", "chronicle", "records", "journal","logbook"
//        );
//
//        List<String> suffixText = Arrays.asList(".logs.txt", ".book.txt");
//        List<String> suffixImage = Arrays.asList(".map.jpeg");
//
//        // ensure some explicit filenames are included
//        Set<String> filenames = new LinkedHashSet<>();
//        filenames.add("Alabasta.map.jpeg");
//        filenames.add("wano.map.jpeg");
//        filenames.add("MistRainbow.book.txt");
//        filenames.add("roger_logbook.txt"); // CTF target (we will fill it with the logbook content)
//        filenames.add("sunny_blueprint.jpeg");
//
//        Random rnd = new Random(12345);
//
//        // generate until we have 300 names
//        int counter = 1;
//        while (filenames.size() < 500) {
//            String loc = locations.get(rnd.nextInt(locations.size()));
//            String desc = descriptors.get(rnd.nextInt(descriptors.size()));
//
//            // randomly choose to place number or not
//            String numbering = (rnd.nextDouble() < 0.3) ? ("_" + (rnd.nextInt(300) + 1)) : "";
//
//            // choose extension type (more txt than images)
//            boolean makeImage = rnd.nextDouble() < 0.50; // 25% images
//            String ext;
//            if (makeImage) {
//                ext = suffixImage.get(rnd.nextInt(suffixImage.size()));
//            } else {
//                ext = suffixText.get(rnd.nextInt(suffixText.size()));
//            }
//
//            // create a friendly file-name, lowercase, underscores for spaces
//            String name = (loc + "_" + desc + numbering + ext)
//                    .replaceAll("\\s+", "")
//                    .replaceAll("[^a-zA-Z0-9_\\.\\-]", "");
//
//            // ensure uniqueness by appending counter if needed
//            if (filenames.contains(name)) {
//                name = name.replaceAll("(\\.[^.]+)$", "_" + counter + "$1");
//            }
//
//            filenames.add(name);
//            counter++;
//        }
//
//        System.out.println("Preparing to write " + filenames.size() + " files...");
//
//        byte[] jpegPlaceholder = new byte[]{
//
//        };
//
//        // the content for roger's logbook (use same as earlier)
//        String rogerLogbook = ""
//                + "=== Gol D. Roger’s Logbook ===\n\n"
//                + "Log Date: 20 years before the Great Era of Pirates.\n\n"
//                + "To whoever finds this archive—\n"
//                + "The truth isn’t in the books they show you. It’s in the ones they hide.\n\n"
//                + "1. They keep my ship’s records deep in the Library of Loguetown. The librarians think hiding them behind “secure” flags will keep secrets safe — but numbers don’t lie. Search for my name, even if they say it’s forbidden.\n\n"
//                + "2. The Marines track every ship and every port I ever docked in. Their new \"Port Tracker\" system mirrors my logs and even my words. If you look carefully, you might see more than you should.\n\n"
//                + "3. The fools who put my bounty on that board used my name as their cipher. If you understand what my middle initial stands for, you’ll control their board as if you were their captain.\n\n"
//                + "The treasure isn’t gold or jewels. It’s freedom — freedom from their rules.\n\n"
//                + "Find the three keys. Piece them together. The path to Raftel will open.\n\n"
//                + "- Gol D. Roger\n";
//
//        int written = 0;
//        for (String filename : filenames) {
//            Path out = BASE.resolve(filename);
//            try {
//                // ensure parent exists (BASE created earlier)
//                Files.createDirectories(out.getParent());
//
//                if (filename.toLowerCase().endsWith(".jpeg") || filename.toLowerCase().endsWith(".png")) {
//                    Files.write(out, jpegPlaceholder, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
//                } else {
//                    String content;
//                    if ("roger_logbook.txt".equalsIgnoreCase(filename)) {
//                        content = rogerLogbook;
//                    } else {
//                        content = "== " + filename + " ==\n\n"
//                                + "This is a placeholder file for CTF testing.\n"
//                                + "Filename: " + filename + "\n"
//                                + "Note: this content is synthetic and can be replaced.\n\n"
//                                + "Sample entry:\n"
//                                + "— An adventurous excerpt about " + filename.replaceAll("[_\\.]", " ") + ".\n";
//                    }
//                    Files.write(out, content.getBytes(StandardCharsets.UTF_8),
//                            StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
//                }
//                written++;
//            } catch (IOException e) {
//                System.err.println("Failed to write " + out + ": " + e.getMessage());
//            }
//        }
//
//        System.out.println("Done. Written " + written + " files to " + BASE.toAbsolutePath());
//    }
//}

package com.onepiece.ctf.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Generates 500 mixed library files for the CTF.
 * - .jpeg files will contain the name of a random real image from assets/temp/img.
 * - .txt files will contain the name of a random real text file from assets/temp/txt.
 */
public class GenerateLibraryFiles {

//    private static final Path BASE = Paths.get(
//            "C:", "Users", "magesh-23830", "IdeaProjects", "ctf-2025",
//            "src", "main", "resources", "assets", "loguetown", "library");
//
//    private static final Path REAL_IMG_DIR = Paths.get(
//            "C:", "Users", "magesh-23830", "IdeaProjects", "ctf-2025",
//            "src", "main", "resources", "assets", "temp", "img");
//
//    private static final Path REAL_TXT_DIR = Paths.get(
//            "C:", "Users", "magesh-23830", "IdeaProjects", "ctf-2025",
//            "src", "main", "resources", "assets", "temp", "txt");
//
//    public static void main(String[] args) throws IOException {
//        Files.createDirectories(BASE);
//        System.out.println("Generating CTF library files in: " + BASE.toAbsolutePath());
//
//        List<String> realImages = getExistingFiles(REAL_IMG_DIR, "*.{jpeg,jpg,png}");
//        List<String> realTexts = getExistingFiles(REAL_TXT_DIR, "*.txt");
//
//        System.out.println("Loaded " + realImages.size() + " real images.");
//        System.out.println("Loaded " + realTexts.size() + " real text files.");
//
//        Random rnd = new Random();
//
//        List<String> locations = Arrays.asList(
//                "Alabasta", "Wano", "MistRainbow", "Loguetown", "Sabaody", "DrumIsland",
//                "Skypiea", "EniesLobby", "Water7", "FishmanIsle", "Ohara", "Arabasta",
//                "Jaya", "Shandora", "Flevance", "Mariejois", "ImpelDown", "Marineford",
//                "Portgas", "Nanohana", "EastBlue", "WestBlue", "SouthBlue", "NorthBlue",
//                "RedLine", "Raftel", "LittleGarden", "PunkHazard", "Dressrosa", "Zou",
//                "Onigashima", "Udon", "Wassam", "EternalPose", "ShellTown", "Baratie",
//                "GoaKingdom", "LogueTown", "Alcazar", "ArabastaPalace", "BlueDeep",
//                "GoldenDunes", "HiddenCove", "NorthPort", "SouthHarbor", "SkyArch",
//                "CoralReef", "IsleOfGiants", "WhisperValley", "SilentShoal", "ScentGrove",
//                "Baltigo", "BegeCastle", "WholeCakeIsland", "TottoLand", "CacaoIsland",
//                "Karakuri", "Elbaf", "TequilaWolf", "MockTown", "FushaVillage",
//                "GrayTerminal", "Yuba", "Erumalu", "Tamarisk", "KuraiganaIsland",
//                "ThrillerBark", "FlorianTriangle", "Hachinosu", "BeehiveIsland",
//                "Ruskaina", "Rusukaina", "Weatheria", "BoinArchipelago", "NamakuraIsland",
//                "LongRingLongLand", "SpiderMiles", "LvneelKingdom", "Toroa", "Ilusia",
//                "TontattaKingdom", "GreenBit", "SphinxIsland", "EbisuTown", "Ringo",
//                "Hakumai", "Kibi", "Kuri", "PortTown", "ReverseMountain", "TwinCape",
//                "WhiskeyPeak", "LittleGardenRuins", "DrumRockies", "RulukaIsland",
//                "MirrorWorld", "ChocolateTown", "SeducingWoods", "NewMarineford",
//                "KamabakkaKingdom", "AmazonLily", "RusukainaTrainingGrounds",
//                "MinionIsland", "DawnIsland", "ToroIsland", "NoahArc", "FishmanDistrict",
//                "KanoCountry", "SorbetKingdom", "HappoNavyBase", "FlevanceRuins",
//                "RaijinIsland", "RiskyRedIsland", "G-5Base", "KaraiBariIsland",
//                "JayaRuins", "MoonRuins", "SunlightIsle", "StarfallCove"
//        );
//
//
//        List<String> descriptors = Arrays.asList(
//                "map", "notes", "report", "diary", "log", "manifest",
//                "blueprint", "journal", "sketch", "logbook"
//        );
//
//        Set<String> filenames = new LinkedHashSet<>();
//        int counter = 1;
//
//        while (filenames.size() < 500) {
//            String loc = locations.get(rnd.nextInt(locations.size()));
//            String desc = descriptors.get(rnd.nextInt(descriptors.size()));
//            boolean makeImage = rnd.nextDouble() < 0.5;
//
//            String ext = makeImage ? ".jpeg" : ".txt";
//            String name = (loc + "_" + desc + ext)
//                    .replaceAll("\\s+", "")
//                    .toLowerCase();
//
//            filenames.add(name);
//            counter++;
//        }
//
//        int written = 0;
//        for (String filename : filenames) {
//            Path out = BASE.resolve(filename);
//            Files.createDirectories(out.getParent());
//
//            String content;
//            if (filename.endsWith(".jpeg") || filename.endsWith(".png")) {
//                // Image placeholder content
//                if (!realImages.isEmpty()) {
//                    String randomMap = realImages.get(rnd.nextInt(realImages.size()));
//                    content =  randomMap ;
//                } else {
//                    content = filename;
//                }
//            } else {
//                if (!realTexts.isEmpty()) {
//                    String randomText = realTexts.get(rnd.nextInt(realTexts.size()));
//                    content = randomText;
//                } else {
//                    content = "== " + filename + " ==\n"
//                            + "Placeholder text for CTF testing.\n";
//                }
//            }
//
//            Files.write(out, content.getBytes(StandardCharsets.UTF_8),
//                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
//
//            written++;
//        }
//
//        System.out.println("✅ Done. Created " + written + " files in " + BASE.toAbsolutePath());
//    }
//
//    private static List<String> getExistingFiles(Path dir, String glob) throws IOException {
//        if (!Files.exists(dir)) return Collections.emptyList();
//
//        List<String> names = new ArrayList<>();
//        try (DirectoryStream<Path> ds = Files.newDirectoryStream(dir, glob)) {
//            for (Path p : ds) {
//                names.add(p.getFileName().toString());
//            }
//        }
//        return names;
//    }
}
