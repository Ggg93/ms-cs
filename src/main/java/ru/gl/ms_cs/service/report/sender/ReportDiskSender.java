package ru.gl.ms_cs.service.report.sender;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.report.ReportFileDto;
import ru.gl.ms_cs.entity.Report;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.service.ConfigService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class ReportDiskSender implements ReportSender {

    private static final Logger log = LoggerFactory.getLogger(ReportDiskSender.class);
    private final ConfigService configService;

    public ReportDiskSender(ConfigService configService) {
        this.configService = configService;
    }

    @Override
    public void send(Report report, ReportFileDto reportFile) throws IOException {
        String dir = configService.getStringValue(ConfigType.REPORTS_STORAGE_DIRECTORY.getKey());
        Path outputDir = Paths.get(dir).toAbsolutePath().normalize();
        if (!Files.exists(outputDir)) Files.createDirectories(outputDir);

        Path path = outputDir.resolve(reportFile.getFileName()).normalize();
        if (!path.startsWith(outputDir)) {
            throw new IOException("Попытка записать файл вне заданной директории!");
        }

        Files.write(path, reportFile.getFile());
        log.info("Отчет {} сохранен на диске по пути: {}", reportFile.getFileName(), path.toAbsolutePath());
    }

    @Override
    public boolean supports(Report report) {
        return report.isSaveOnDisk();
    }
}
