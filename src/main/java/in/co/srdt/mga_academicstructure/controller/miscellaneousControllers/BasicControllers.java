package in.co.srdt.mga_academicstructure.controller.miscellaneousControllers;

import in.co.srdt.mga_academicstructure.dto.CoreContentTypeDto;
import in.co.srdt.mga_academicstructure.dto.FacultyDetailsDto;
import in.co.srdt.mga_academicstructure.service.CoreContentTypeService;
import in.co.srdt.mga_academicstructure.service.CoreDeliveryModeService;
import in.co.srdt.mga_academicstructure.service.CoreQuestionDifficultyService;
import in.co.srdt.mga_academicstructure.service.CoreQuestionTypeService;
import in.co.srdt.mga_academicstructure.service.CoreStorageProviderService;
import in.co.srdt.mgacommonsv1.dto.academicStructure.*;
import in.co.srdt.mgacommonsv1.entity.mgaAcademicStructure.CoreDeliveryMode;
import in.co.srdt.mgacommonsv1.repository.MgaFacultyRepository;
import in.co.srdt.mgacommonsv1.repository.MgaSubjectOfferingRepository;
import in.co.srdt.mgacommonsv1.repository.MgaSubjectRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/academicStructure")
public class BasicControllers {

    private final MgaSubjectRepository subjectRepo;
    private final MgaFacultyRepository facultyRepo;
    private final CoreDeliveryModeService deliveryModeService;
    private final CoreStorageProviderService storageProviderService;
    private final CoreQuestionDifficultyService coreQuestionDifficultyService;
    private final CoreQuestionTypeService coreQuestionTypeService;
    private final CoreContentTypeService coreContentTypeService;
    private final MgaSubjectOfferingRepository subjectOfferingRepository;

    public BasicControllers(
            MgaSubjectRepository subjectRepo,
            MgaFacultyRepository facultyRepo,
            CoreDeliveryModeService deliveryModeService,
            CoreStorageProviderService storageProviderService,
            CoreQuestionDifficultyService coreQuestionDifficultyService,
            CoreQuestionTypeService coreQuestionTypeService,
            CoreContentTypeService coreContentTypeService,
            MgaSubjectOfferingRepository subjectOfferingRepository) {
        this.facultyRepo = facultyRepo;
        this.subjectRepo = subjectRepo;
        this.deliveryModeService = deliveryModeService;
        this.storageProviderService = storageProviderService;
        this.coreQuestionDifficultyService = coreQuestionDifficultyService;
        this.coreQuestionTypeService = coreQuestionTypeService;
        this.coreContentTypeService = coreContentTypeService;
        this.subjectOfferingRepository = subjectOfferingRepository;
    }

    /** Get all active subjects **/
    @GetMapping("/getSubjects")
    public ResponseEntity<List<SubjectBasicRow>> getSubjectBasics() {
        List<SubjectBasicRow> rows = subjectRepo.findAllBasics();
        return ResponseEntity.ok(rows);
    }

    /** Get all active faculties, with optional search query **/
    @GetMapping("/getFaculties")
    public ResponseEntity<List<FacultyBasicRow>> listActiveFaculties(
            @RequestParam(value = "q", required = false) String q) {

        List<FacultyBasicRow> rows = (q == null || q.isBlank())
                ? facultyRepo.findAllActiveBasics()
                : facultyRepo.searchActiveBasics(q.trim());

        return ResponseEntity.ok(rows);
    }

    /** Get all faculty details **/
    @GetMapping("/faculty/details")
    public ResponseEntity<List<FacultyDetailsDto>> getFacultyDetails() {
        List<FacultyDetailsDto> rows = facultyRepo.findAll().stream()
                .map(f -> new FacultyDetailsDto(
                        f.getMgaFacultyId(),
                        f.getEmail(),
                        f.getName(),
                        f.getPhone()
                ))
                .toList();

        return ResponseEntity.ok(rows);
    }

    /** Get all active Delivery Modes **/
    @GetMapping("/getActiveDeliveryModes")
    public ResponseEntity<List<CoreDeliveryMode>> getActiveDeliveryModes() {
        return ResponseEntity.ok(deliveryModeService.getAllActiveDeliveryModes());
    }

    /** Get all active Storage Providers **/
    @GetMapping("/storageProvider/active")
    public List<CoreStorageProviderDto> getActiveProviders() {
        return storageProviderService.getAllActive();
    }

    /** Get all active Question Difficulties **/
    @GetMapping("/activeQuestionDifficulty")
    public List<CoreQuestionDifficultyDto> getActiveQuestionDifficulties() {
        return coreQuestionDifficultyService.getAllActive();
    }

    /** Get all active Question Types **/
    @GetMapping("/activeQuestionTypes")
    public List<CoreQuestionTypeDto> getActiveQuestionTypes() {
        return coreQuestionTypeService.getAllActive();
    }

    /** Get all Content Types **/
    @GetMapping("/coreContentType")
    public List<CoreContentTypeDto> getAllCoreContentTypes() {
        return coreContentTypeService.getAll();
    }

    /** Get active Subject Offerings for a Subject **/
    @GetMapping("/subjectOffering/{subjectId}")
    public ResponseEntity<List<SubjectOfferingBySubjectRow>> getActiveSubjectOfferings(@PathVariable("subjectId") long subjectId) {
        List<SubjectOfferingBySubjectRow> rows = subjectOfferingRepository.findSubjectOfferingBySubject(subjectId);
        return ResponseEntity.ok(rows);
    }
}
