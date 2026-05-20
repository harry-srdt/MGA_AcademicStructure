package in.co.srdt.mga_academicstructure.controller.miscellaneousControllers;

import in.co.srdt.mga_academicstructure.service.ProgramService;
import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveProgram;
import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveProgramResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/academicStructure")
public class ProgramController {

    private final ProgramService programService;


    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    /** Save Program
     *
    */
    @PostMapping("/saveProgram")
    public ResponseEntity<SaveProgram> saveProgram(@RequestBody SaveProgram program){
        return ResponseEntity.ok(programService.saveProgram(program));
    }

    /** Get Programs by Optional Filter
     *  By CareerID, By programName , By CareerID and programName
     */
    @GetMapping("/programs")
    public ResponseEntity<List<SaveProgramResponse>> getPrograms(
            @RequestParam(required = false) Long careerId,
            @RequestParam(required = false) String name ) {
        List<SaveProgramResponse> programs = programService.getProgramsByCareerId(careerId,name);
        return ResponseEntity.ok(programs);
    }

    /** Get Program by mgaProgramId
     *
     */
    @GetMapping("/programs/{mgaProgramId}")
    public ResponseEntity<SaveProgramResponse> getProgramByMgaProgramId(@PathVariable Long mgaProgramId) {
        SaveProgramResponse program = programService.getProgramByMgaProgramId(mgaProgramId);
        if (program == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(program);
    }
}
