import java.net.*;
import java.io.*;
import java.util.Random;

public class gameThread extends Thread {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String code;

    public gameThread(Socket s) {
        socket = s;
    }

    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            //generate code
            Random rand = new Random();
            code = "";
            for (int i = 0; i < 5; i++) {
                code += rand.nextInt(10);
            }

            System.out.println("CODE: " + code);

            // MIGHT BE PROBLEM
            //String result = "";
            String result = "     ";
            int guessCnt = 0;

            while (!result.equals("BBBBB") && guessCnt < 20) {
                if (guessCnt == 0) {
                    out.println("GO");
                    guessCnt++;
                } else {
                    String guess = in.readLine();

                    if (guess == null || guess.equals("QUIT")) {
                        break;
                    }
                    result = processGuess(guess);
                    guessCnt++;
                    out.println(result);
                }
            }
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String processGuess(String guess) {
        int bulls = 0;
        int cows = 0;

        //used to keep track of numbers used, so no duplicates
        boolean[] codeUsed = new boolean[5];
        boolean[] guessUsed = new boolean[5];

        for (int i = 0; i < 5; i++) {
            if (guess.charAt(i) == code.charAt(i)) {
                bulls++;
                codeUsed[i] = true;
                guessUsed[i] = true;
            }
        }

        for (int i = 0; i < 5; i++) {
            if (!guessUsed[i]) {
                for (int j = 0; j < 5; j++) {
                    if (!codeUsed[j] && guess.charAt(i) == code.charAt(j)) {
                        cows++;
                        codeUsed[j] = true;
                        break;
                    }
                }
            }
        }

        String result = "";
        for (int i = 0; i < cows; i++) result += "C";
        for (int i = 0; i < bulls; i++) result += "B";
        while (result.length() < 5) {
            result += " ";
        }

        return result;
    }
}
