import java.util.Scanner;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Please, provide existing path");
            return;
        }

        FileTreePrinter.print(args[0]);
    }
}