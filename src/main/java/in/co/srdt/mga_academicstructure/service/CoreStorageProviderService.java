package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mgacommonsv1.dto.academicStructure.CoreStorageProviderDto;
import in.co.srdt.mgacommonsv1.repository.CoreStorageProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoreStorageProviderService {

    private final CoreStorageProviderRepository repo;

    public CoreStorageProviderService(CoreStorageProviderRepository repo) {
        this.repo = repo;
    }

    public List<CoreStorageProviderDto> getAllActive() {
        return repo.findAllActive().stream()
                .map(c -> new CoreStorageProviderDto(
                        c.getCoreStorageProviderId(),
                        c.getCode(),
                        c.getName()
                ))
                .toList();
    }
}