import java.io.File;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class FileNode implements Comparable<FileNode> {
    private File file;
    private List<FileNode> children;

    private FileNode(File file) {
        this.file = file;
        this.children = new ArrayList<>();
    }

    public static FileNode fromFile(File file) {
        var node = new FileNode(file);

        if (!file.isDirectory()) {
            return node;
        }

        var files = file.listFiles();

        if (files == null) {
            return node;
        }

        var childNodes = Arrays
            .stream(files)
            .map(FileNode::fromFile)
            .toList();

        node.children.addAll(childNodes);

        return node;
    }

    public boolean isDirectory() {
        return file.isDirectory();
    }

    public String getName() {
        return file.getName();
    }

    public long getSize() {
        var size = file.length();

        if (!file.isDirectory()) {
            return size;
        }

        for (var f : children) {
            size += f.getSize();
        }

        return size;
    }

    public List<FileNode> getChildren() {
        return children;
    }

    @Override
    public int compareTo(FileNode other) {
        var name = getName();
        var otherName = other.getName();

        return name.compareToIgnoreCase(otherName);
    }
}