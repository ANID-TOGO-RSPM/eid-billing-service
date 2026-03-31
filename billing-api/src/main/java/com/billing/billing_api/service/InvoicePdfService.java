package com.billing.billing_api.service;

import com.billing.billing_api.entity.Invoice;
import com.billing.billing_api.entity.Partner;
import com.billing.billing_api.entity.PartnerInfo;
import com.billing.billing_api.repository.InvoiceRepository;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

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
            Font sectionFont = new Font(Font.HELVETICA, 13, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 11);
            Font labelFont = new Font(Font.HELVETICA, 11, Font.BOLD);

            Paragraph title = new Paragraph("INVOICE", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(new Paragraph(" "));
            Partner partner = invoice.getPartner();
            PartnerInfo info = partner != null ? partner.getPartnerInfo() : null;

            String invoiceDate = invoice.getCreatedAt() != null
                    ? invoice.getCreatedAt().format(DateTimeFormatter.ISO_LOCAL_DATE)
                    : "N/A";

            PdfPTable metaTable = new PdfPTable(2);
            metaTable.setWidthPercentage(100);
            metaTable.setSpacingAfter(6);
            metaTable.setWidths(new float[]{1f, 2f});
            addMetaRow(metaTable, "Invoice Number", invoice.getInvoiceNumber(), labelFont, normalFont);
            addMetaRow(metaTable, "Date", invoiceDate, labelFont, normalFont);
            addMetaRow(metaTable, "Partner", partner != null ? partner.getApplicationName() : null, labelFont, normalFont);
            addMetaRow(metaTable, "Status", String.valueOf(invoice.getStatus()), labelFont, normalFont);
            document.add(metaTable);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Informations entite", sectionFont));

            PdfPTable entityTable = new PdfPTable(2);
            entityTable.setWidthPercentage(100);
            entityTable.setSpacingBefore(4);
            entityTable.setSpacingAfter(8);
            entityTable.setWidths(new float[]{1f, 2f});

            addRow(entityTable, "Application Name", partner != null ? partner.getApplicationName() : null, labelFont, normalFont);

            addRow(entityTable, "NIF", info != null ? info.getNif() : null, labelFont, normalFont);

            addRow(entityTable, "Domaine Activite", info != null ? info.getDomaineActivite() : null, labelFont, normalFont);

            addRow(entityTable, "Email Entite", info != null ? info.getEmailEntite() : null, labelFont, normalFont);

            addRow(entityTable, "Adresse Entite", info != null ? info.getAdresseEntite() : null, labelFont, normalFont);

            document.add(entityTable);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Invoice Details", sectionFont));

            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setSpacingBefore(4);
            table.setWidths(new float[]{1f, 1f});

            addHeaderCell(table, "Description");
            addHeaderCell(table, "Value");

            addRow(table, "Amount HT", String.valueOf(invoice.getAmountHt()), labelFont, normalFont);

            addRow(table, "Tax Rate", invoice.getTaxRate() + " %", labelFont, normalFont);

            addRow(table, "Amount TTC", String.valueOf(invoice.getAmountTtc()), labelFont, normalFont);

            document.add(table);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Thank you for your business!", normalFont));

            document.close();

            return outputStream.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating invoice PDF");
        }
    }

    private void addMetaRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        addRow(table, label, value, labelFont, valueFont);
    }

    private void addRow(PdfPTable table, String label, String value, Font labelFont, Font valueFont) {
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        labelCell.setBackgroundColor(new Color(245, 245, 245));
        labelCell.setPadding(6);
        labelCell.setBorderColor(new Color(230, 230, 230));
        table.addCell(labelCell);

        PdfPCell valueCell = new PdfPCell(new Phrase(safeValue(value), valueFont));
        valueCell.setPadding(6);
        valueCell.setBorderColor(new Color(230, 230, 230));
        table.addCell(valueCell);
    }

    private void addHeaderCell(PdfPTable table, String text) {
        PdfPCell header = new PdfPCell(new Phrase(text, new Font(Font.HELVETICA, 11, Font.BOLD)));
        header.setBackgroundColor(new Color(235, 235, 235));
        header.setPadding(6);
        header.setBorderColor(new Color(220, 220, 220));
        table.addCell(header);
    }

    private String safeValue(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "N/A";
        }
        return value;
    }
}
