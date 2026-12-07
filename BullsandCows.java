import java.net.*;
import java.io.*;
import java.util.Scanner;

public class BullsandCows {
    public static void main(String args[]) {
        try {
            Socket socket = new Socket("localhost", 42212);

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Scanner scnr = new Scanner(System.in);

            int gsCnt = 0;
            String gsStrng = "";

            while(gsCnt < 20 &&!gsStrng.equals("QUIT")) {
                String srvrMsg = in.readLine();

                if (srvrMsg.equals("GO")) {

                    System.out.println("Welcome to Bulls and Cows. You will try to guess a 5 digit code using");
                    System.out.println("only the digits 0-9). You will lose the game if you are unable to guess");
                    System.out.println("the code correctly in 20 guesses. Good Luck!");
                } else if (srvrMsg.equals("BBBBB")) {

                    System.out.println("Congratulations!!! You guessed the code correctly in " + gsCnt + " guesses");
                    socket.close();
                    return;
                } else {

                    System.out.println(gsStrng + " " + srvrMsg);
                }
                do {
                    System.out.print("Please enter your guess for the secret code or \"QUIT\" : ");
                    gsStrng = scnr.nextLine();

                    if (gsStrng.equals("QUIT")) {
                        System.out.println("Goodbye but please play again!");
                        out.println("QUIT");
                        socket.close();
                        return;
                    }

                } while (!verifyInput(gsStrng));

                out.println(gsStrng);
                gsCnt++;

                if (gsCnt == 20) {
                    System.out.println("Sorry – the game is over. You did not guess the code correctly in 20 moves.");
                }


            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static boolean verifyInput(String gs) {
        if (gs.equals("QUIT")) {
            return true;
        }

        if (gs.length() != 5) {
            System.out.println("Improperly formatted guess.");
            return false;
        }

        for (int i = 0; i < 5; i++) {
            char c = gs.charAt(i);

            if (c < '0' || c > '9') {
                System.out.println("Improperly formatted guess.");
                return false;
            }
        }

        return true;
    }
}

