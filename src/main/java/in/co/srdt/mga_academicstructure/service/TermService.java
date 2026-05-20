package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveTerm;
import in.co.srdt.mgacommonsv1.entity.mgaAcademicStructure.MgaTerm;
import in.co.srdt.mgacommonsv1.repository.MgaTermRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TermService {

    private final MgaTermRepository mgaTermRepository;

    public TermService(MgaTermRepository mgaTermRepository) {
        this.mgaTermRepository = mgaTermRepository;
    }

    public SaveTerm saveTerm(SaveTerm saveTerm) {
        MgaTerm term = new MgaTerm();
        term.setMgaTermId(saveTerm.mgaTermId());
        term.setName(saveTerm.name());
        term.setStartDate(saveTerm.startDate());
        term.setEndDate(saveTerm.endDate());
        term.setActiveStatus("A");

        MgaTerm savedTerm = mgaTermRepository.save(term);
        return new SaveTerm(
                savedTerm.getMgaTermId(),
                savedTerm.getName(),
                savedTerm.getStartDate(),
                savedTerm.getEndDate()
        );
    }

    public List<SaveTerm> getTermByName(String name) {

        List<MgaTerm> terms;

        if (name != null && !name.trim().isEmpty()) {
            terms = mgaTermRepository.findByNameContainingIgnoreCase(name);
        } else {
            terms = mgaTermRepository.findAll();
        }

        return terms.stream()
                .map(term -> new SaveTerm(
                        term.getMgaTermId(),
                        term.getName(),
                        term.getStartDate(),
                        term.getEndDate()
                ))
                .toList();
    }
}
