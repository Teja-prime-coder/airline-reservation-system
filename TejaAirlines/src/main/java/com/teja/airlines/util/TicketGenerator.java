package com.teja.airlines.util;

import java.io.IOException;
import java.util.UUID;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class TicketGenerator {

    public static void generateTicket(String name, String flight, String seat, double price) {

        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream content = new PDPageContentStream(doc, page);

            // --- Header Section ---
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 20);
            content.newLineAtOffset(100, 750);
            content.showText("TEJA AIRLINES");
            content.endText();

            // --- Ticket Details Section ---
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 14);
            content.newLineAtOffset(100, 700);
            content.showText("Electronic Ticket Receipt");
            
            content.setFont(PDType1Font.HELVETICA, 12);
            content.newLineAtOffset(0, -40);
            content.showText("Booking ID: " + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            
            content.newLineAtOffset(0, -25);
            content.showText("Passenger Name: " + name);
            
            content.newLineAtOffset(0, -20);
            content.showText("Flight Number: " + flight);
            
            content.newLineAtOffset(0, -20);
            content.showText("Seat Assignment: " + seat);
            
            content.newLineAtOffset(0, -20);
            // Using 'Rs.' to ensure font compatibility in PDFBox
            content.showText("Total Fare: Rs. " + price);
            
            content.newLineAtOffset(0, -20);
            content.showText("Status: CONFIRMED");
            content.endText();

            // --- Footer / Terms Section ---
            content.beginText();
            content.setFont(PDType1Font.HELVETICA_OBLIQUE, 10);
            content.newLineAtOffset(100, 500);
            content.showText("Important Information:");
            content.newLineAtOffset(0, -15);
            content.showText("- Please report at the check-in counter 2 hours before departure.");
            content.newLineAtOffset(0, -15);
            content.showText("- Carry a valid government-issued photo ID for security clearance.");
            content.newLineAtOffset(0, -15);
            content.showText("- This is a computer-generated document and does not require a signature.");
            content.endText();

            content.close();

            // Save the file
            doc.save("TejaAirlines_Ticket.pdf");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}