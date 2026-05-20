package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mgacommonsv1.dto.academicStructure.CoreQuestionDifficultyDto;
import in.co.srdt.mgacommonsv1.repository.CoreQuestionDifficultyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoreQuestionDifficultyService {

    private final CoreQuestionDifficultyRepository coreQuestionDifficultyRepository;

    public CoreQuestionDifficultyService(CoreQuestionDifficultyRepository coreQuestionDifficultyRepository) {
        this.coreQuestionDifficultyRepository = coreQuestionDifficultyRepository;
    }

    public List<CoreQuestionDifficultyDto> getAllActive() {
        return coreQuestionDifficultyRepository.findAllActive().stream()
                .map(c -> new CoreQuestionDifficultyDto(
                        c.getCoreQuestionDifficultyId(),
                        c.getCode(),
                        c.getName()
                ))
                .toList();
    }
}
