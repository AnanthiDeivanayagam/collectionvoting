package com.vote;
import java.sql.*;
import java.util.*;

public class VotingSystem {
    private Connection conn;

    public VotingSystem() {
        try {
            conn = Database.getConnection();
        } catch (SQLException e) {
            System.out.println("DB Connection Failed: " + e.getMessage());
            System.exit(1);
        }
    }

    public void addCandidate(String name, String party) {
        try (PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO candidates (name, party) VALUES (?, ?)")) {
            ps.setString(1, name);
            ps.setString(2, party);
            ps.executeUpdate();
            System.out.println("Candidate added successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void registerVoter(String name) {
        try (PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO voters (name) VALUES (?)")) {
            ps.setString(1, name);
            ps.executeUpdate();
            System.out.println("Voter registered successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void castVote(int voterId, int candidateId) {
        try {
            PreparedStatement check = conn.prepareStatement(
                "SELECT has_voted FROM voters WHERE id = ?");
            check.setInt(1, voterId);
            ResultSet rs = check.executeQuery();

            if (!rs.next()) {
                System.out.println("Voter ID not found!");
                return;
            }

            if (rs.getBoolean("has_voted")) {
                System.out.println("You have already voted!");
                return;
            }

            PreparedStatement vote = conn.prepareStatement(
                "INSERT INTO votes (voter_id, candidate_id) VALUES (?, ?)");
            vote.setInt(1, voterId);
            vote.setInt(2, candidateId);
            vote.executeUpdate();

            PreparedStatement update = conn.prepareStatement(
                "UPDATE voters SET has_voted = TRUE WHERE id = ?");
            update.setInt(1, voterId);
            update.executeUpdate();

            System.out.println("Vote cast successfully!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showResults() {
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery(
                "SELECT c.name, c.party, COUNT(v.id) AS votes " +
                "FROM candidates c LEFT JOIN votes v ON c.id = v.candidate_id " +
                "GROUP BY c.id ORDER BY votes DESC");

            System.out.println("\n--- Voting Results ---");
            while (rs.next()) {
                System.out.println(rs.getString("name") + " (" +
                    rs.getString("party") + ") - " + rs.getInt("votes") + " votes");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void listCandidates() {
        try (Statement st = conn.createStatement()) {
            ResultSet rs = st.executeQuery("SELECT * FROM candidates");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " +
                    rs.getString("name") + " (" + rs.getString("party") + ")");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}