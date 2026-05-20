package in.co.srdt.mga_academicstructure.dto;

public class CoreContentTypeDto {

    private Long coreContentTypeId;
    private String code;
    private String name;

    public CoreContentTypeDto(Long coreContentTypeId, String code, String name) {
        this.coreContentTypeId = coreContentTypeId;
        this.code = code;
        this.name = name;
    }

    public Long getCoreContentTypeId() {
        return coreContentTypeId;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
