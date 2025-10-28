package com.jio.tmsapp.service.impl;

import com.jio.tmsapp.domain.Report;
import com.jio.tmsapp.repository.ReportRepository;
import com.jio.tmsapp.service.ReportService;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.jio.tmsapp.domain.Report}.
 */
@Service
@Transactional
public class ReportServiceImpl implements ReportService {

    private static final Logger LOG = LoggerFactory.getLogger(ReportServiceImpl.class);

    private final ReportRepository reportRepository;

    public ReportServiceImpl(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    @Override
    public Report save(Report report) {
        LOG.debug("Request to save Report : {}", report);
        return reportRepository.save(report);
    }

    @Override
    public Report update(Report report) {
        LOG.debug("Request to update Report : {}", report);
        return reportRepository.save(report);
    }

    @Override
    public Optional<Report> partialUpdate(Report report) {
        LOG.debug("Request to partially update Report : {}", report);

        return reportRepository
            .findById(report.getId())
            .map(existingReport -> {
                if (report.getReportType() != null) {
                    existingReport.setReportType(report.getReportType());
                }
                if (report.getDescription() != null) {
                    existingReport.setDescription(report.getDescription());
                }
                if (report.getFromDate() != null) {
                    existingReport.setFromDate(report.getFromDate());
                }
                if (report.getToDate() != null) {
                    existingReport.setToDate(report.getToDate());
                }
                if (report.getAttachment() != null) {
                    existingReport.setAttachment(report.getAttachment());
                }
                if (report.getAttachmentContentType() != null) {
                    existingReport.setAttachmentContentType(report.getAttachmentContentType());
                }
                if (report.getEmailTo() != null) {
                    existingReport.setEmailTo(report.getEmailTo());
                }

                return existingReport;
            })
            .map(reportRepository::save);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Report> findAll() {
        LOG.debug("Request to get all Reports");
        return reportRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Report> findOne(Long id) {
        LOG.debug("Request to get Report : {}", id);
        return reportRepository.findById(id);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete Report : {}", id);
        reportRepository.deleteById(id);
    }
}
