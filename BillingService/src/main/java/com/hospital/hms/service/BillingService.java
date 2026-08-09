package com.hospital.hms.service;

import com.hospital.hms.dto.InvoiceRequest;
import com.hospital.hms.entity.Invoice;
import com.hospital.hms.kafka.InvoiceEventProducer;
import com.hospital.hms.repository.InvoiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceEventProducer eventProducer;

    public Invoice createInvoice(InvoiceRequest request) {
        Invoice invoice = Invoice.builder()
                .patientId(request.getPatientId())
                .amount(request.getAmount())
                .description(request.getDescription())
                .paymentMethod(request.getPaymentMethod())
                .build();

        Invoice saved = invoiceRepository.save(invoice);
        eventProducer.sendInvoiceCreated(saved.getId(), saved.getPatientId(), saved.getAmount());
        
        return saved;
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public List<Invoice> getPatientInvoices(String patientId) {
        return invoiceRepository.findByPatientId(patientId);
    }

    public Invoice getInvoiceById(String id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
    }

    public Invoice markAsPaid(String id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        
        invoice.setStatus("PAID");
        invoice.setPaidAt(LocalDateTime.now());
        
        Invoice updated = invoiceRepository.save(invoice);
        eventProducer.sendInvoicePaid(updated.getId(), updated.getPatientId());
        
        return updated;
    }

    public Invoice cancelInvoice(String id) {
        Invoice invoice = invoiceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
        
        invoice.setStatus("CANCELLED");
        return invoiceRepository.save(invoice);
    }
}
