import org.apache.commons.io.FileUtils;

import java.io.*;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws IOException {
//        DecimalFormat dfForMoney = new DecimalFormat("#,##0.00");
//        System.out.println(dfForMoney.format(Double.parseDouble("123456789.123")));
//        Pattern pattern = Pattern.compile("android:textSize=\"([0-9.]+)sp\"");
//        Matcher matcher = pattern.matcher("                 android:textSize=\"21.0sp\"");
//        if (matcher.find()) {
//            String value = matcher.group(1);
//            System.out.println(value);
//            list.add("android:textSize=\"@dimen/sp_" + (int)(Integer.parseInt(value) * 1.375) + "\"");
//        }

        File dir = new File("D:\\q");
        File dir1 = new File("D:\\Code\\AndroidBankMADP3\\app\\src\\ddbank\\res\\layout");
        for (File f : Objects.requireNonNull(dir.listFiles())) {
            if (f.getName().contains("desktop")) continue;
//            FileUtils.copyFile(f, new File(f.getAbsolutePath().replace("_for_big.xml", ".xml")));
//            for (File f1 : Objects.requireNonNull(dir1.listFiles())) {
//                if (f1.getName().equals(f.getName())) {
//                    FileUtils.copyFile(f1, new File(Paths.get(dir.getAbsolutePath(), f1.getName().replace(".xml", "_for_big.xml")).toString()));
//                }
//            }
            List<String> list = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.contains("android:textSize")) {
                        Pattern pattern = Pattern.compile("android:textSize=\"@dimen/sp_([0-9]+)\"");
                        Matcher matcher = pattern.matcher(line);
                        if (matcher.find()) {
                            String value = matcher.group(1);
                            String s = "android:textSize=\"@dimen/sp_" + (int)(Double.parseDouble(value) * 1.375) + "\"";
                            if (line.contains("/>")) {
                                s = s + " />";
                            }
                            System.out.println("replace " + line.trim() + " with " + s);
                            list.add(s);
                        } else {
                            pattern = Pattern.compile("android:textSize=\"([0-9.]+)sp\"");
                            matcher = pattern.matcher(line);
                            if (matcher.find()) {
                                String value = matcher.group(1);
                                String s = "android:textSize=\"@dimen/sp_" + (int)(Double.parseDouble(value) * 1.375) + "\"";
                                if (line.contains("/>")) {
                                    s = s + " />";
                                }
                                System.out.println("replace " + line.trim() + " with " + s);
                                list.add(s);
                            } else {
                                list.add(line);
                            }
                        }
                    } else {
                        list.add(line);
                    }
                }
            }
            if (!list.isEmpty()) {
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(f))) {
                    for (String item : list) {
                        writer.write(item);
                        writer.newLine(); // Write each item on a new line
                    }
                    System.out.println("ArrayList successfully written to " + f.getAbsolutePath());
                } catch (IOException e) {
                    System.err.println("Error writing ArrayList to file: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
    }
}