package com.billing.billing_api.service;

import com.billing.billing_api.entity.Invoice;
import com.billing.billing_api.repository.InvoiceRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class InvoicePdfService {

    private final InvoiceRepository invoiceRepository;

    public InvoicePdfService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public byte[] generateInvoicePdf(Long invoiceId) {

        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        try {

            Document document = new Document(PageSize.A4);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

            PdfWriter.getInstance(document, outputStream);

            document.open();

            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 12);

            Paragraph title = new Paragraph("INVOICE", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Invoice Number: " + invoice.getInvoiceNumber(), normalFont));
            document.add(new Paragraph("Partner: " + invoice.getPartner().getApplicationName(), normalFont));
            document.add(new Paragraph("Status: " + invoice.getStatus(), normalFont));

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Invoice Details", titleFont));

            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);

            table.addCell("Description");
            table.addCell("Value");

            table.addCell("Amount HT");
            table.addCell(String.valueOf(invoice.getAmountHt()));

            table.addCell("Tax Rate");
            table.addCell(invoice.getTaxRate() + " %");

            table.addCell("Amount TTC");
            table.addCell(String.valueOf(invoice.getAmountTtc()));

            document.add(table);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Thank you for your business!", normalFont));

            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating invoice PDF");
        }
    }
}
