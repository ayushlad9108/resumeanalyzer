package main.java.com.example.resumeanalyzer.service;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class PdfService {

    public byte[] generateOfferLetter(String userName, String jobTitle, String companyName) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("OFFER LETTER"));
            document.add(new Paragraph("Dear " + userName + ","));
            document.add(new Paragraph("Congratulations! You have been selected for the position of " + jobTitle + " at " + companyName + "."));
            document.add(new Paragraph("Please review and accept the offer at your earliest convenience."));
            document.add(new Paragraph("Best regards,"));
            document.add(new Paragraph(companyName + " HR Team"));

            document.close();
            return outputStream.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF", e);
        }
    }
}
