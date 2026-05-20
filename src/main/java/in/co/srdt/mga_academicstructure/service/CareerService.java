package in.co.srdt.mga_academicstructure.service;


import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveCareer;
import in.co.srdt.mgacommonsv1.entity.mgaAcademicStructure.MgaCareer;
import in.co.srdt.mgacommonsv1.repository.MgaCareerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareerService {

    private final MgaCareerRepository mgaCareerRepository;


    public CareerService(MgaCareerRepository mgaCareerRepository) {
        this.mgaCareerRepository = mgaCareerRepository;
    }


    public SaveCareer saveCareer(SaveCareer saveCareer) {
        MgaCareer career = new MgaCareer();
        career.setMgaCareerId(saveCareer.mgaCareerId());
        career.setName(saveCareer.name());
        career.setDescription(saveCareer.description());
        career.setActiveStatus("A");

        MgaCareer savedCareer = mgaCareerRepository.save(career);
        return new SaveCareer(
                savedCareer.getMgaCareerId(),
                savedCareer.getName(),
                savedCareer.getDescription()
        );
    }


    public List<SaveCareer> getCareerByName(String name) {

        List<MgaCareer> careers;

        if (name != null && !name.trim().isEmpty()) {
            //Find by name (case-insensitive)
            careers = mgaCareerRepository.findByNameContainingIgnoreCase(name);
        } else {
            //Find all if name is NULL
            careers = mgaCareerRepository.findAll();
        }

        return careers.stream()
                .map(career -> new SaveCareer(
                        career.getMgaCareerId(),
                        career.getName(),
                        career.getDescription()
                ))
                .toList();
    }

    public SaveCareer getCareerByMgaCareerId(Long mgaCareerId) {
        return mgaCareerRepository.findById(mgaCareerId)
                .map(career -> new SaveCareer(
                        career.getMgaCareerId(),
                        career.getName(),
                        career.getDescription()
                ))
                .orElse(null);
    }
}
