import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {

            PDDocument document = new PDDocument();

            PDPage page = new PDPage();

            document.addPage(page);

            PDPageContentStream content =
                    new PDPageContentStream(document, page);

            content.beginText();

            content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 18);

            content.newLineAtOffset(100, 700);

            content.showText("Hello Gradle Dependency!");

            content.endText();

            content.close();

            document.save("report.pdf");

            document.close();

            System.out.println("PDF Created!");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}