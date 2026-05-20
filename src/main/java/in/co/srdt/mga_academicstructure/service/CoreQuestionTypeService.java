package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mgacommonsv1.dto.academicStructure.CoreQuestionDifficultyDto;
import in.co.srdt.mgacommonsv1.dto.academicStructure.CoreQuestionTypeDto;
import in.co.srdt.mgacommonsv1.repository.CoreQuestionTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoreQuestionTypeService {

    private final CoreQuestionTypeRepository coreQuestionTypeRepository;

    public CoreQuestionTypeService(CoreQuestionTypeRepository coreQuestionTypeRepository) {
        this.coreQuestionTypeRepository = coreQuestionTypeRepository;
    }

    public List<CoreQuestionTypeDto> getAllActive() {
        return coreQuestionTypeRepository.findAllActive().stream()
                .map(c -> new CoreQuestionTypeDto(
                        c.getCoreQuestionTypeId(),
                        c.getCode(),
                        c.getName()
                ))
                .toList();
    }
}
