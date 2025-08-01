package code;

public class DataScienceStatistics {

    public static void main(String[] args) {
        printHeader("DATA SCIENCE AND STATISTICS");

        additionRule();
        System.out.println("\n------------------------------------\n");
        multiplicationRule();
        System.out.println("\n------------------------------------\n");
        bayesTheorem();
    }

    public static void printHeader(String title) {
        System.out.println("====================================");
        System.out.println("         " + title);
        System.out.println("====================================\n");
    }

    public static void additionRule() {
        System.out.println("Addition Rule of Probability:");
        System.out.println("Definition: The probability that A or B will happen (union of A and B) is the sum of the probabilities of A and B, minus the probability that both A and B happen together.");
        System.out.println("Formula: P(A ∪ B) = P(A) + P(B) - P(A ∩ B)");
        System.out.println("If A and B are mutually exclusive (cannot happen together): P(A ∪ B) = P(A) + P(B)");

        System.out.println("\nExample:");
        System.out.println("A card is drawn from a deck. What is the probability that it is a King or a Heart?");
        double pKing = 4.0 / 52;
        double pHeart = 13.0 / 52;
        double pKingAndHeart = 1.0 / 52;
        double result = pKing + pHeart - pKingAndHeart;
        System.out.printf("P(King ∪ Heart) = %.2f\n", result);
    }

    public static void multiplicationRule() {
        System.out.println("Multiplication Rule of Probability:");
        System.out.println("Definition: The probability that both A and B happen together (intersection of A and B) is the product of the probability of A and the conditional probability of B given A has occurred.");
        System.out.println("Formula: P(A ∩ B) = P(A) × P(B|A)");
        System.out.println("If A and B are independent events (one does not affect the other): P(A ∩ B) = P(A) × P(B)");

        System.out.println("\nExample:");
        System.out.println("Tossing two coins, what is the probability that both show Heads?");
        double pHeadFirst = 0.5;
        double pHeadSecond = 0.5;
        double result = pHeadFirst * pHeadSecond;
        System.out.printf("P(Both Heads) = %.2f\n", result);
    }

    public static void bayesTheorem() {
        System.out.println("Bayes’ Theorem:");
        System.out.println("Definition: Bayes' Theorem is used to reverse conditional probabilities.");
        System.out.println("Formula: P(A|B) = (P(B|A) × P(A)) / P(B)");

        System.out.println("\nWhere:");
        System.out.println("P(A|B) = Probability of A given B has occurred (posterior probability)");
        System.out.println("P(B|A) = Probability of B given A has occurred (likelihood)");
        System.out.println("P(A) = Probability of A (prior probability)");
        System.out.println("P(B) = Total probability of B (marginal probability)");

        System.out.println("\nExample:");
        System.out.println("A factory has two machines: Machine A produces 60% of items, Machine B produces 40%.");
        System.out.println("2% of items from A are defective, and 3% from B are defective.");
        System.out.println("If an item is defective, what is the probability it came from Machine B?");

        double pA = 0.6;
        double pB = 0.4;
        double pDefA = 0.02;
        double pDefB = 0.03;

        double pDefective = (pDefA * pA) + (pDefB * pB);
        double pBGivenDef = (pDefB * pB) / pDefective;

        System.out.printf("P(B|Defective) = %.2f\n", pBGivenDef);
    }
}