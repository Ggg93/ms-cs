package ru.gl.ms_cs.dto.report;

public class ReportFileDto {

    private String fileName;
    private byte[] file;

    public ReportFileDto() {
    }

    public ReportFileDto(String fileName, byte[] file) {
        this.fileName = fileName;
        this.file = file;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public byte[] getFile() {
        return file;
    }

    public void setFile(byte[] file) {
        this.file = file;
    }
}
