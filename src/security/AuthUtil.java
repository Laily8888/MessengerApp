package security;

import java.io.BufferedReader;
import java.io.FileReader;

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

        } catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }
}