package com.parking.parkinglot.common;

public class CarPhotoDto {
    private Long id;
    private String fileName;
    private String fileType;
    private byte[] fileContent;


    public byte[] getFileContent() {
        return fileContent;
    }

    public String getFileType() {
        return fileType;
    }

    public String getFileName() {
        return fileName;
    }

    public Long getId() {
        return id;
    }

    public CarPhotoDto(Long id, String fileName, String fileType, byte[] fileContent) {
        this.id = id;
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileContent = fileContent;
    }
}
