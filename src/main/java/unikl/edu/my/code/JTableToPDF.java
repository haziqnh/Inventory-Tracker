package unikl.edu.my.code;

import javax.swing.JTable;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import javax.swing.JOptionPane;

/**
 *
 * @author haziq
 */
public class JTableToPDF {
    
    public static void exportJTable(JTable table, String outputPath) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(outputPath));
            document.open();
            
            //Using iTextPDF Library
            //To create a table that we can add into our PDF file.
            PdfPTable pdfTable = new PdfPTable(table.getColumnCount());
            
            //Using loop to add new cells with column name from our JTable.
            for (int i = 0; i < table.getColumnCount(); i++) {
                pdfTable.addCell(table.getColumnName(i));
            }
            
            //Loop through each cells from our JTable.
            for (int row = 0; row < table.getRowCount(); row++) {
                for (int column = 0; column < table.getColumnCount(); column++) {
                    pdfTable.addCell(table.getValueAt(row, column).toString());
                }
            }
            
            Paragraph title = new Paragraph();
            Font boldFont = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD);
            title.add(new Paragraph("List of available products: ", boldFont));
            
            document.add(title);
            document.add(new Paragraph("\n\n"));
            document.add(pdfTable); //Add the table into our PDF file.
            document.close();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "An error has occured. Please report to the developer");
        }
    }
    
}
