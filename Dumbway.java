import java.util.*;

public class Dumbway {

    static class Data {
        String text;
        int number;

        Data(String text, int number) {
            this.text = text;
            this.number = number;
        }

        String getGrade() {
            if (number < 60) return "D";
            else if (number < 70) return "C";
            else if (number < 85) return "B";
            else return "A";
        }
    }

    public static void main(String[] args) {

        List<Data> list = new ArrayList<>();
        list.add(new Data("Andi", 85));
        list.add(new Data("Budi", 72));
        list.add(new Data("Cici", 90));
        list.add(new Data("Doni", 60));
        list.add(new Data("Eka", 75));

        list.sort((a, b) -> Integer.compare(b.number, a.number));

        System.out.println("== Dumbways Leaderboard ==");
        int rank = 1;
        for (Data d : list) {
            System.out.println(rank + ". " + d.text + " - " + d.number + " (" + d.getGrade() + ")");
            rank++;
        }

        int total = 0;
        for (Data d : list) total += d.number;
        double average = (double) total / list.size();

        System.out.println("\nRata rata skor: " + average);

        System.out.println("\nMurid diatas rata rata:");
        for (Data d : list) {
            if (d.number > average) {
                System.out.println(d.text + " - " + d.number + " (" + d.getGrade() + ")");
            }
        }
    }
}
