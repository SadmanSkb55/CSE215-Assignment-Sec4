package Q6;
import java.io.*;

public class VoterTest {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("Q6/voters.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("Q6/eligibleVoters.txt"));

            bw.write("Name Age");
            bw.newLine();

            String line = br.readLine(); 

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0].trim();
                int age = Integer.parseInt(parts[1].trim());

                Voter v = new Voter(name, age);
                try {
                    v.checkEligibility();
                    bw.write(name + " " + age);
                    bw.newLine();
                } catch (UnderAgeException e) {
                    System.out.println(name + " is not eligible to vote.");
                    System.out.println("UnderAgeException caught: " + e.getMessage());
                }
            }

            br.close();
            bw.close();

            System.out.println("Voter processing completed.");
            System.out.println("Eligible voters have been written to eligibleVoters.txt.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
