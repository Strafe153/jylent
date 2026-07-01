import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class FileTreePrinter
{
    private static int DIRECTORY_COUNT = 0;
    private static int FILE_COUNT = 0;

    private static String NODE_INDENT = "├── ";
    private static String LAST_NODE_INDENT = "└── ";
    private static String PARENT_NODE_INDENT = "│   ";
    private static String EMPTY_NODE_INDENT = "    ";

    public static void print(String path) {
        var file = new File(path);
        var node = FileNode.fromFile(file);

        printRoot(node);
    }

    private static void printRoot(FileNode root) {
        incrementNodeCount(root);
        System.out.printf("[%s] %s%n", FileSizeCalculator.convert(root.getSize()), root.getName());
        
        var children = root.getChildren();
        Collections.sort(children);

        if (children != null) {
            printChildren(children, "");
        }
        
        System.out.printf("%nDirectories: %d, files: %d", DIRECTORY_COUNT, FILE_COUNT);
    }

    private static void printChild(FileNode node, String prefix, boolean isLast) {
        incrementNodeCount(node);

        var indentation = isLast ? LAST_NODE_INDENT : NODE_INDENT;
        var size = FileSizeCalculator.convert(node.getSize());
        var name = node.getName();

        System.out.printf("%s%s[%s] %s%n", prefix, indentation, size, name);

        if (!node.isDirectory()) {
            return;
        }

        var children = node.getChildren();

        if (children == null) {
            return;
        }
        
        Collections.sort(children);

        var nextIndentation = isLast ? EMPTY_NODE_INDENT : PARENT_NODE_INDENT;
        var nextPrefix = prefix + nextIndentation;

        printChildren(children, nextPrefix);
    }

    private static void printChildren(List<FileNode> nodes, String prefix) {
        for (int i = 0; i < nodes.size(); i++) {
            var isLast = i == nodes.size() - 1;
            var node = nodes.get(i);

            printChild(node, prefix, isLast); 
        }
    }

    private static void incrementNodeCount(FileNode node) {
        if (node.isDirectory()) {
            DIRECTORY_COUNT++;
        } else {
            FILE_COUNT++;
        }
    }
}