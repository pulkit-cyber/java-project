import java.util.*;

class Candidate {
    private String candidateName;
    private int voteCount;

    public Candidate(String name) {
        this.candidateName = name;
        this.voteCount = 0;
    }

    public void vote() {
        voteCount++;
    }

    public String getName() {
        return candidateName;
    }

    public int getVoteCount() {
        return voteCount;
    }
}

public class VotingSystem {
    private ArrayList<Candidate> candidates = new ArrayList<>();
    private HashSet<String> voterIds = new HashSet<>();

    public void addCandidate(Candidate c) {
        candidates.add(c);
    }

    public void castVote(String voterId, int choice) {
        if (voterIds.contains(voterId)) {
            System.out.println("You have already voted.");
            return;
        }
        if (choice < 1 || choice > candidates.size()) {
            System.out.println("Invalid choice.");
            return;
        }
        candidates.get(choice - 1).vote();
        voterIds.add(voterId);
        System.out.println("Vote cast successfully!");
    }

    public void displayResults() {
        System.out.println("\n--- Final Results ---");
        Candidate winner = candidates.get(0);
        for (Candidate c : candidates) {
            System.out.println(c.getName() + ": " + c.getVoteCount() + " votes");
            if (c.getVoteCount() > winner.getVoteCount()) winner = c;
        }
        System.out.println("Winner: " + winner.getName());
    }

    public static void main(String[] args) {
        VotingSystem vs = new VotingSystem();
        vs.addCandidate(new Candidate("Alice"));
        vs.addCandidate(new Candidate("Bob"));
        vs.addCandidate(new Candidate("Charlie"));

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1. Vote\t2. View Results\t3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Enter Voter ID: ");
                String vid = sc.next();
                System.out.println("1.Alice\t2.Bob\t3.Charlie");
                System.out.print("Choose candidate: ");
                vs.castVote(vid, sc.nextInt());
            } else if (choice == 2) {
                vs.displayResults();
            }
        } while (choice != 3);
        sc.close();
    }
}
