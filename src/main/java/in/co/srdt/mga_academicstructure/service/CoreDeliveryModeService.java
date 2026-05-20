package in.co.srdt.mga_academicstructure.service;

import in.co.srdt.mgacommonsv1.entity.mgaAcademicStructure.CoreDeliveryMode;
import in.co.srdt.mgacommonsv1.repository.CoreDeliveryModeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoreDeliveryModeService {

    private final CoreDeliveryModeRepository deliveryModeRepository;

    public CoreDeliveryModeService(CoreDeliveryModeRepository deliveryModeRepository) {
        this.deliveryModeRepository = deliveryModeRepository;
    }

    public List<CoreDeliveryMode> getAllActiveDeliveryModes() {
        return deliveryModeRepository.findAllActive();
    }
}
