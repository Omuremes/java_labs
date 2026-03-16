package service;

import model.Issue;
import java.util.PriorityQueue;
import java.util.Iterator;

public class IssueService {

    private PriorityQueue<Issue> issues = new PriorityQueue<>();

    public void initializeIssues() {
        if (!issues.isEmpty()) {
            return;
        }
        issues.add(new Issue("Exam conflict with another subject", 2));
        issues.add(new Issue("System cannot submit assignment", 1));
        issues.add(new Issue("Need advisor approval for retake", 3));
        issues.add(new Issue("Scholarship payment delay", 4));
        issues.add(new Issue("Wrong grade displayed in portal", 2));
    }

    public void showMostUrgent() {
        if (issues.isEmpty()) {
            System.out.println("No issues in queue.");
            return;
        }
        System.out.println("Most urgent issue: " + issues.peek());
    }

    public void resolveIssues() {
        for (int i = 0; i < 2; i++) {
            Issue resolved = issues.poll();
            if (resolved == null) {
                System.out.println("No more issues to resolve.");
                return;
            }
            System.out.println("Resolved issue: " + resolved);
        }
    }

    public void printRemainingIssues() {
        if (issues.isEmpty()) {
            System.out.println("No remaining issues.");
            return;
        }
        Iterator<Issue> iterator = issues.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    public void addNewIssue(String description, int urgency) {
        issues.add(new Issue(description, urgency));
        System.out.println("New issue added.");
    }
}
