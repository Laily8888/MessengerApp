package security;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AuthUtil {

    public static boolean login(
            String username,
            String password) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(
                                    "users.txt"));

            String line;

            while((line = br.readLine()) != null){

                String[] data =
                        line.split(",");

                if(data[0].equals(username)
                        &&
                   data[1].equals(password)){

                    br.close();

                    return true;
                }
            }

            br.close();

        } catch(IOException e){
        }

        return false;
    }
    public static boolean register(String username, String password) {

    try {

        // Check if username already exists
        BufferedReader br = new BufferedReader(new FileReader("users.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            String[] data = line.split(",");

            if (data[0].equals(username)) {
                br.close();
                return false; // Username already exists
            }
        }

        br.close();

        // Save new user
        BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt", true));

        bw.write(username + "," + password);
        bw.newLine();

        bw.close();

        return true;

    } catch (IOException e) {
    }

    return false;
    }
}