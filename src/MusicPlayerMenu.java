import java.util.Scanner;

public class MusicPlayerMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choosing;

        do {
            System.out.println("===Mini Music Player ===");
            System.out.println("1.Song start");
            System.out.println("2.show a playlist");
            System.out.println("3.Finish");
            System.out.println("Choice your option: ");

            choosing = scanner.nextInt();

            switch (choosing) {
                case 1:
                    System.out.println("Song is starting...");
                    break;
                case 2:
                    System.out.println("Playlist: Song1, Song2, Song3");
                    break;
                case 3:
                    System.out.println("Program is finishing");
                    break;
                default:
                    System.out.println("This can i not understand.Sorry!");
            }
        } while (choosing != 3);
    }
}
