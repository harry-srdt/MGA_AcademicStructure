package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mga_academicstructure.dto.CoreContentTypeDto;
import in.co.srdt.mgacommonsv1.repository.CoreContentTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoreContentTypeService {

    private final CoreContentTypeRepository coreContentTypeRepository;

    public CoreContentTypeService(CoreContentTypeRepository coreContentTypeRepository) {
        this.coreContentTypeRepository = coreContentTypeRepository;
    }

    public List<CoreContentTypeDto> getAll() {
        return coreContentTypeRepository.findAll().stream()
                .map(c -> new CoreContentTypeDto(
                        c.getCoreContentTypeId(),
                        c.getCode(),
                        c.getName()
                ))
                .toList();
    }
}
