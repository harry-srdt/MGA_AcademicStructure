package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveProgram;
import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveProgramResponse;
import in.co.srdt.mgacommonsv1.entity.mgaAcademicStructure.MgaCareer;
import in.co.srdt.mgacommonsv1.entity.mgaAcademicStructure.MgaProgram;
import in.co.srdt.mgacommonsv1.repository.MgaCareerRepository;
import in.co.srdt.mgacommonsv1.repository.MgaProgramRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgramService {

    private final MgaProgramRepository mgaProgramRepository;
    private final MgaCareerRepository mgaCareerRepository;

    public ProgramService(MgaProgramRepository mgaProgramRepository, MgaCareerRepository mgaCareerRepository) {
        this.mgaProgramRepository = mgaProgramRepository;
        this.mgaCareerRepository = mgaCareerRepository;
    }


    public SaveProgram saveProgram(SaveProgram saveProgram) {

        MgaCareer career = mgaCareerRepository.findById(saveProgram.mgaCareerId())
                .orElseThrow(() -> new RuntimeException("Career not found with ID: " + saveProgram.mgaCareerId()));

        MgaProgram program = new MgaProgram();
        program.setMgaProgramId(saveProgram.mgaProgramId());
        program.setName(saveProgram.name());
        program.setMgaCareer(career);
        program.setDescription(saveProgram.description());
        program.setActiveStatus("A");

        MgaProgram savedProgram = mgaProgramRepository.save(program);
        return new SaveProgram(
                savedProgram.getMgaProgramId(),
                savedProgram.getName(),
                savedProgram.getDescription(),
                savedProgram.getMgaCareer().getMgaCareerId()
        );
    }

    public List<SaveProgramResponse> getProgramsByCareerId(Long careerId, String name) {

        List<MgaProgram> programs;

        boolean hasCareerId = careerId != null;
        boolean hasName = name != null && !name.trim().isEmpty();

        if (hasCareerId && hasName) {
            //Optional: Filter By careerId and programName
            programs = mgaProgramRepository.findByMgaCareer_MgaCareerIdAndNameContainingIgnoreCase(careerId, name);
        } else if (hasCareerId) {
            //Optional: Filter By careerId
            programs = mgaProgramRepository.findByMgaCareer_MgaCareerId(careerId);
        } else if (hasName) {
            //Optional: Filter By programName
            programs = mgaProgramRepository.findByNameContainingIgnoreCase(name);
        } else {
            programs = mgaProgramRepository.findAll();
        }
        return programs.stream()
                .map(program -> new SaveProgramResponse(
                        program.getMgaProgramId(),
                        program.getName(),
                        program.getDescription(),
                        program.getMgaCareer().getMgaCareerId(),
                        program.getMgaCareer().getName()
                ))
                .toList();
    }

    public SaveProgramResponse getProgramByMgaProgramId(Long mgaProgramId) {
        return mgaProgramRepository.findById(mgaProgramId)
                .map(program -> new SaveProgramResponse(
                        program.getMgaProgramId(),
                        program.getName(),
                        program.getDescription(),
                        program.getMgaCareer().getMgaCareerId(),
                        program.getMgaCareer().getName()
                ))
                .orElse(null);
    }
}
