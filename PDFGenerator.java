import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class PDFGenerator {
    public static void generateBillPDF(String customerName, String billContent) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream("Bill_" + customerName + ".pdf"));
            document.open();
            document.add(new Paragraph("Grocery Bill"));
            document.add(new Paragraph("Customer: " + customerName));
            document.add(new Paragraph("Details: "));
            document.add(new Paragraph(billContent));
            document.close();
        } catch (DocumentException | FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}

