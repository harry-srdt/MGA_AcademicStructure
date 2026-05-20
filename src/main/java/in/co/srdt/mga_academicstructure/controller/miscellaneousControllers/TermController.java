package in.co.srdt.mga_academicstructure.controller.miscellaneousControllers;

import in.co.srdt.mga_academicstructure.service.TermService;
import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveTerm;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/academicStructure")
public class TermController {

    private final TermService termService;

    public TermController(TermService termService) {
        this.termService = termService;
    }

    /** Save Term
     *
     */
    @PostMapping("/saveTerm")
    public ResponseEntity<SaveTerm> saveTerm(@RequestBody SaveTerm term){
        return ResponseEntity.ok(termService.saveTerm(term));
    }

    /** Get Terms by Optional Filter
     *
     */
    @GetMapping("/terms")
    public ResponseEntity<List<SaveTerm>> getTerm(
            @RequestParam(required = false) String name){
        List<SaveTerm> terms = termService.getTermByName(name);
        return ResponseEntity.ok(terms);
    }
}
