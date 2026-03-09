package exchange;

import java.io.*;
import java.util.*;

public class Command {

    public static void main(String[] args) {

        Exchange ex = new Exchange();
        double sum = 0;

        try {

            FileReader fr = new FileReader("ExchangeList.txt");
            BufferedReader br = new BufferedReader(fr);

            FileWriter fw = new FileWriter("ThaiBaht.txt");
            PrintWriter pw = new PrintWriter(fw);

            String line;

            while((line = br.readLine()) != null){

                String[] data = line.split(" ");

                double amount = Double.parseDouble(data[0]);
                String currency = data[1];

                double result = 0;

                if(currency.equals("USD")){
                    result = ex.exchangeUSD(amount);
                }
                else if(currency.equals("EURO")){
                    result = ex.exchangeEURO(amount);
                }
                else if(currency.equals("YEN")){
                    result = ex.exchangeYEN(amount);
                }
                else if(currency.equals("POUND")){
                    result = ex.exchangePOUND(amount);
                }

                sum += result;

                pw.printf("%.2f %s = %.2f Baht\n", amount, currency, result);
            }

            pw.printf(">>> Summation = %.2f Baht", sum);

            br.close();
            pw.close();

        } catch(Exception e){
            System.out.println(e);
        }

    }
}
