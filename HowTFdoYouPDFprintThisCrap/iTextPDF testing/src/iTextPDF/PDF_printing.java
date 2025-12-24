package iTextPDF;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;

public class PDF_printing {
    public static void main(String[] args) {
    	try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream("CodeOutput.pdf"));
            document.open();
            document.add(new Paragraph("System.out.println('Hello World!');"));
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}