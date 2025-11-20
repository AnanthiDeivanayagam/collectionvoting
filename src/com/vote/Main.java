package com.vote;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VotingSystem vs = new VotingSystem();

        while (true) {
            System.out.println("\n===== Voting System Menu =====");
            System.out.println("1. Add Candidate");
            System.out.println("2. Register Voter");
            System.out.println("3. Cast Vote");
            System.out.println("4. Show Results");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int ch;
            try {
                ch = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (ch) {
                case 1 -> {
                    System.out.print("Candidate Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Party: ");
                    String party = sc.nextLine();
                    vs.addCandidate(cname, party);
                }
                case 2 -> {
                    System.out.print("Voter Name: ");
                    String vname = sc.nextLine();
                    vs.registerVoter(vname);
                }
                case 3 -> {
                    System.out.print("Enter Voter ID: ");
                    int vid = Integer.parseInt(sc.nextLine());
                    System.out.println("Choose Candidate ID: ");
                    vs.listCandidates();
                    System.out.print("Enter Candidate ID: ");
                    int cid = Integer.parseInt(sc.nextLine());
                    vs.castVote(vid, cid);
                }
                case 4 -> vs.showResults();
                case 5 -> {
                    System.out.println("Thank you for using the Voting System!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}