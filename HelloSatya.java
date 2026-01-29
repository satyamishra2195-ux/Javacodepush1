/*
 * Hello Satya.java
 * Prints facts about 26 January (India's Republic Day and a global note).
 *
 * Notes:
 * - The class is non-public so the file name doesn't need to match the class name exactly.
 * - Compile: javac "Hello Satya.java"
 * - Run:     java HelloSatya
 */

class HelloSatya {
    public static void main(String[] args) {
        System.out.println("Facts about 26 January:");
        System.out.println("------------------------");

        String[] facts = {
            "26 January is celebrated as Republic Day in India.",
            "The Constitution of India came into effect on 26 January 1950.",
            "The Constituent Assembly adopted the Constitution on 26 November 1949.",
            "Before 1950, 26 January was observed as 'Purna Swaraj' (Complete Independence) Day from 1930.",
            "The Republic Day parade is held in New Delhi showcasing India's cultural and military heritage.",
            "The President of India hoists the national flag and gives a speech on this day.",
            "India's first President, Dr. Rajendra Prasad, assumed office on 26 January 1950.",
            "Globally, 26 January is also observed as Australia Day (marking the 1788 arrival of the First Fleet)."
        };

        for (int i = 0; i < facts.length; i++) {
            System.out.printf("%d. %s%n", i + 1, facts[i]);
        }

        System.out.println();
        System.out.println("Compile: javac \"Hello Satya.java\"");
        System.out.println("Run:     java HelloSatya");
    }
}
