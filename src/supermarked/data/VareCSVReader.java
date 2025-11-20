package supermarked.data;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VareCSVReader {

        public static List<Vare> load(String path){
            List<Vare>vare = new ArrayList<>();

            try{
                File file = new File(path);
                Scanner scanner = new Scanner(file);

                while(scanner.hasNextLine()){
                    String line =scanner.nextLine().trim();

                    if(line.isEmpty()) continue;

                    String[]parts = line.split(";");

                    if(parts.length < 9) continue;

                    String id = parts[0].trim();
                    String vareNavn = parts[1].trim();
                    String priceDate = parts[2].trim();
                    int price = parts[3];


                }



            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
}
