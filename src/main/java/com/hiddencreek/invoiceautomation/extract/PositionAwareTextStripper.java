package com.hiddencreek.invoiceautomation.extract;

import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.text.TextPosition;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PositionAwareTextStripper extends PDFTextStripper {

    public static record TextChunk(
            String text,
            float x,
            float y,
            float fontSize
    ) {}

    private final List<TextChunk> chunks = new ArrayList<>();

    public PositionAwareTextStripper() throws IOException {
        // Critical for column-aware ordering
        setSortByPosition(true);
    }

    @Override
    protected void writeString(String text, List<TextPosition> textPositions) {
        for (TextPosition pos : textPositions) {
            chunks.add(new TextChunk(
                    pos.getUnicode(),
                    pos.getXDirAdj(),
                    pos.getYDirAdj(),
                    pos.getFontSizeInPt()
            ));
        }
    }

    public List<TextChunk> getChunks() {
        return chunks;
    }
}
