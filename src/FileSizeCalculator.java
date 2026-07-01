import java.util.Map;
import java.text.DecimalFormat;

public class FileSizeCalculator {
    private static final short SIZE_SCALE_FACTOR = 1024;
    private static final DecimalFormat SIZE_FORMAT = new DecimalFormat("#.##");

    private static final Map<Byte, String> SIZES = Map.of(
        (byte)0, "B",
        (byte)1, "KB",
        (byte)2, "MB",
        (byte)3, "GB"
    );

    public static String convert(long size) {
        double convertedSize = size;
        byte conversionCount = 0;

        while (convertedSize / SIZE_SCALE_FACTOR >= 1) {
            convertedSize /= SIZE_SCALE_FACTOR;
            conversionCount++;
        }

        var formattedSize = SIZE_FORMAT.format(convertedSize);
        var sizeIdentifier = SIZES.get(conversionCount);

        return String.format("%s %s", formattedSize, sizeIdentifier);
    }
}