package task;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class csvDataReader {

    public static void csvData() throws IOException {

        String path = "target/Image/data.csv";
        BufferedReader br = new BufferedReader(new FileReader(path));
        String row ;
        br.readLine();
        String[] product;
        while ((row=br.readLine()) != null){
            product = row.split(",");
            System.out.println(product[0]+", "+product[1]);

        }
        br.close();
    }

    public static void main(String[] args) throws IOException {
        csvData();
    }
}
