package ua.kazmirchuk;

public class PatternGenerator {
    public static EmbroideryPattern generate(EmbroideryPattern fragment, int targetCols, int targetRows, boolean hSymmetry, boolean vSymmetry) {
        EmbroideryPattern result = new EmbroideryPattern(targetCols, targetRows);

        int fragCols = fragment.getCols();
        int fragRows = fragment.getRows();

        for (int r = 0; r < targetRows; r++) {
            for (int c = 0; c < targetCols; c++) {
                int fragmentX = c % fragCols;
                int fragmentY = r % fragRows;

                if (hSymmetry) {
                    int blockX = c / fragCols;
                    if (blockX % 2 != 0) {
                        fragmentX = (fragCols - 1) - fragmentX;
                    }
                }

                if (vSymmetry) {
                    int blockY = r / fragRows;
                    if (blockY % 2 != 0) {
                        fragmentY = (fragRows - 1) - fragmentY;
                    }
                }

                result.setStitch(c,r, fragment.getStitch(fragmentX, fragmentY));
            }
        }

        return result;
    }
}
