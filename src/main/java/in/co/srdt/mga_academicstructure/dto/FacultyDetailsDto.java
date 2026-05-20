package in.co.srdt.mga_academicstructure.dto;

public class FacultyDetailsDto {

    private Long mgaFacultyId;
    private String email;
    private String name;
    private String phone;

    public FacultyDetailsDto(Long mgaFacultyId, String email, String name, String phone) {
        this.mgaFacultyId = mgaFacultyId;
        this.email = email;
        this.name = name;
        this.phone = phone;
    }

    public Long getMgaFacultyId() {
        return mgaFacultyId;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
