import java.io.*;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
public class FileHandling {
    private static String encode(String text) {
        return Base64.getEncoder().encodeToString(
            text.getBytes(StandardCharsets.UTF_8)
        );
    }
    private static String decode(String text) {
        return new String(
            Base64.getDecoder().decode(text),
            StandardCharsets.UTF_8
        );
    }
    public static void saveData() {
        try {
            BufferedWriter bw = new BufferedWriter(
                new FileWriter("books.txt")
            );
            for (int i = 0; i < Main.bookCount; i++) {
                bw.write(
                    encode(Main.bookId[i]) + "," +
                    encode(Main.title[i]) + "," +
                    encode(Main.author[i]) + "," +
                    Main.available[i] + "," +
                    encode(Main.borrowedBy[i])
                );
                bw.newLine();
            }
            bw.close();
            bw = new BufferedWriter(
                new FileWriter("members.txt")
            );
            for (int i = 0; i < Main.memberCount; i++) {
                bw.write(
                    encode(Main.memberId[i]) + "," +
                    encode(Main.memberName[i]) + "," +
                    encode(Main.memberPhone[i])
                );
                bw.newLine();
            }
            bw.close();
            bw = new BufferedWriter(
                new FileWriter("users.txt")
            );
            for (int i = 0; i < Main.userCount; i++) {
                bw.write(
                    encode(Main.username[i]) + "," +
                    encode(Main.password[i]) + "," +
                    encode(Main.userPhone[i])
                );
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }
    public static void loadData() {
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("books.txt")
            );
            String line;
            while ((line = br.readLine()) != null &&
                    Main.bookCount < 100) {
                String[] data = line.split(",", -1);
                if (data.length != 5) {
                    continue;
                }
                int i = Main.bookCount;
                Main.bookId[i] = decode(data[0]);
                Main.title[i] = decode(data[1]);
                Main.author[i] = decode(data[2]);
                Main.available[i] = Boolean.parseBoolean(data[3]);
                Main.borrowedBy[i] = decode(data[4]);
                Main.bookCount++;
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Books file not found. Starting fresh.");
        }
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("members.txt")
            );
            String line;
            while ((line = br.readLine()) != null &&
                    Main.memberCount < 100) {
                String[] data = line.split(",", -1);
                if (data.length != 3) {
                    continue;
                }
                int i = Main.memberCount;
                Main.memberId[i] = decode(data[0]);
                Main.memberName[i] = decode(data[1]);
                Main.memberPhone[i] = decode(data[2]);
                Main.memberCount++;
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Members file not found. Starting fresh.");
        }
        try {
            BufferedReader br = new BufferedReader(
                new FileReader("users.txt")
            );
            String line;
            while ((line = br.readLine()) != null &&
                    Main.userCount < 100) {
                String[] data = line.split(",", -1);
                if (data.length != 3) {
                    continue;
                }
                int i = Main.userCount;
                Main.username[i] = decode(data[0]);
                Main.password[i] = decode(data[1]);
                Main.userPhone[i] = decode(data[2]);
                Main.userCount++;
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Users file not found. Starting fresh.");
        }
    }
}

