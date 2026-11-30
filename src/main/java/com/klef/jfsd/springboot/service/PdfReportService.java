package com.klef.jfsd.springboot.service;

import com.klef.jfsd.springboot.entity.OrderRecord;
import com.klef.jfsd.springboot.repository.OrderRepository;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PdfReportService {

    private final OrderRepository orderRepository;

    public PdfReportService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public byte[] generateOrderStatementPdf() throws JRException {
        try {
            // 1. Load the Jasper template from resources
            InputStream reportStream = new ClassPathResource("reports/OrderStatement.jrxml").getInputStream();
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            // 2. Fetch all orders from your database
            List<OrderRecord> orders = orderRepository.findAll();
            
            // DEBUG: Check if Java actually found orders in the database
            System.out.println(">>> GENERATING PDF: Found " + orders.size() + " orders in database.");
            
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(orders);

            // 3. Fill the report with data
            Map<String, Object> parameters = new HashMap<>();
            
            // THIS LINE IS CRUCIAL FOR JASPER 7: Tell the template where the data is
            parameters.put(JRParameter.REPORT_DATA_SOURCE, dataSource);

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);

            // 4. Export to PDF byte array
            return JasperExportManager.exportReportToPdf(jasperPrint);

        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF report", e);
        }
    }
}