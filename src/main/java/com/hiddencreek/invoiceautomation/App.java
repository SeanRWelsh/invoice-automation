package com.hiddencreek.invoiceautomation;

import com.hiddencreek.invoiceautomation.extract.PositionAwareTextStripper;
import com.hiddencreek.invoiceautomation.model.Invoice;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.Loader;

import java.io.File;
import java.util.Comparator;
import java.util.List;

public class App {

    public static void main(String[] args) throws Exception {

        File pdf = new File(args[0]);
        List<PositionAwareTextStripper.TextChunk> chunks;

        try (PDDocument document = Loader.loadPDF(pdf)) {

            PositionAwareTextStripper stripper =
                new PositionAwareTextStripper();

            stripper.getText(document); // triggers extraction

            chunks =
                stripper.getChunks().stream()
                .sorted(Comparator.comparing(PositionAwareTextStripper.TextChunk::y)
            //            .reversed()
                        .thenComparing(PositionAwareTextStripper.TextChunk::x))
                .toList();
//         for(PositionAwareTextStripper.TextChunk c : chunks)
//         System.out.println(c.toString());
        }
        Invoice invoice = new Invoice(chunks);
        System.out.println(invoice.toString());
    }
}
