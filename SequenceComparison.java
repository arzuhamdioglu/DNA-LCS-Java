import java.io.*;
import java.util.*;

public class SequenceComparison {

    static int[][] dp;
    static String human;
    static String chimp;

    public static void main(String[] args) {

        try {
            // Task 1 & 2: read files and combine into single strings
            human = readSequence("homosapiens.txt");
            chimp = readSequence("chimpanzee.txt");

            System.out.println("DNA Sequence Comparison using LCS");
            System.out.println("Human sequence length  : " + human.length());
            System.out.println("Chimp sequence length  : " + chimp.length());
            System.out.println();

            // Task 3: build LCS table using dynamic programming
            int m = human.length();
            int n = chimp.length();

            dp = new int[m + 1][n + 1];

            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    if (human.charAt(i - 1) == chimp.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }

            int lcsLength = dp[m][n];
            System.out.println("LCS Length: " + lcsLength);
            System.out.println();

            // Task 4: reconstruct one complete LCS
            String lcs = reconstructLCS(m, n);

            System.out.println("LCS Reconstruction");
            System.out.println("LCS:");
            int lineWidth = 60;
            for (int k = 0; k < lcs.length(); k += lineWidth) {
                System.out.println(lcs.substring(k, Math.min(k + lineWidth, lcs.length())));
            }
            
            System.out.println("Confirmed LCS Length  : " + lcs.length());
            System.out.println();

            // similarity analysis
            System.out.println("Similarity Analysis");
            int longerLen = Math.max(m, n);
            int shorterLen = Math.min(m, n);

            // similarity based on longer sequence
            double simLonger = (double) lcsLength / longerLen * 100;
            // similarity based on shorter sequence
            double simShorter = (double) lcsLength / shorterLen * 100;
            // average of both
            double simAvg = (simLonger + simShorter) / 2;

            System.out.printf("Similarity (LCS / longer sequence)  : %.2f%%%n", simLonger);
            System.out.printf("Similarity (LCS / shorter sequence) : %.2f%%%n", simShorter);
            System.out.printf("Average Similarity                  : %.2f%%%n", simAvg);

            // how many characters are different
            int diffChars = longerLen - lcsLength;
            System.out.println("Characters not in LCS               : " + diffChars);
            System.out.println();

            // Task 5: print 5 different common subsequences
            System.out.println("5 Different Common Subsequences");
            printCommonSubsequences(lcs);

        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    static String readSequence(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        StringBuilder sequence = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();

            if (line.isEmpty()) {
                continue;
            }

            // skip FASTA header lines that start with '>'
            if (line.startsWith(">")) {
                continue;
            }

            // skip lines that start with numbers (GenBank format)
            if (Character.isDigit(line.charAt(0))) {
                line = line.replaceAll("^\\d+\\s*", "");
            }

            // only keep valid DNA characters A T G C
            for (char c : line.toUpperCase().toCharArray()) {
                if (c == 'A' || c == 'T' || c == 'G' || c == 'C') {
                    sequence.append(c);
                }
            }
        }

        reader.close();
        return sequence.toString();
    }

    // backtrack through dp table to reconstruct the LCS string
    static String reconstructLCS(int i, int j) {
        StringBuilder result = new StringBuilder();

        while (i > 0 && j > 0) {
            if (human.charAt(i - 1) == chimp.charAt(j - 1)) {
                result.append(human.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        // built backwards so reverse it
        return result.reverse().toString();
    }

    // finds and prints 5 different common subsequences from the LCS
    static void printCommonSubsequences(String lcs) {
        int len = lcs.length();

        // subseq 1: first 20 characters
        String s1 = lcs.substring(0, Math.min(20, len));
        System.out.println("1. (length " + s1.length() + ") " + s1);

        // subseq 2: middle section
        int mid = len / 2;
        String s2 = lcs.substring(Math.max(0, mid - 10), Math.min(len, mid + 10));
        System.out.println("2. (length " + s2.length() + ") " + s2);

        // subseq 3: last 20 characters
        String s3 = lcs.substring(Math.max(0, len - 20));
        System.out.println("3. (length " + s3.length() + ") " + s3);

        // subseq 4: every 3rd character (true subsequence, not a substring)
        StringBuilder s4 = new StringBuilder();
        for (int i = 0; i < len; i += 3) {
            s4.append(lcs.charAt(i));
        }
        String s4str = s4.toString();
        System.out.println("4. (length " + s4str.length() + ") " + s4str.substring(0, Math.min(40, s4str.length())));

        // subseq 5: from 1/4 to 1/2 of the lcs
        int q1 = len / 4;
        int q2 = len / 2;
        String s5 = lcs.substring(q1, Math.min(q2, len));
        System.out.println("5. (length " + s5.length() + ") " + s5);

        System.out.println();
        System.out.println("Note: All 5 above are valid common subsequences because they are");
        System.out.println("subsequences of the LCS, which itself is a common subsequence.");
    }
}