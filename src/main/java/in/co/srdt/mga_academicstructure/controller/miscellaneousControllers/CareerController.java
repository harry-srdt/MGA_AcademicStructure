package in.co.srdt.mga_academicstructure.controller.miscellaneousControllers;

import in.co.srdt.mga_academicstructure.service.CareerService;
import in.co.srdt.mgacommonsv1.dto.academicStructure.SaveCareer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/academicStructure")
public class CareerController {

    private final CareerService careerService;

    public CareerController(CareerService careerService) {
        this.careerService = careerService;
    }

    /** Save Career
     *
     */
    @PostMapping("/saveCareer")
    public ResponseEntity<SaveCareer> saveCareer(@RequestBody SaveCareer saveCareer) {
        return ResponseEntity.ok(careerService.saveCareer(saveCareer));
    }

    /** Get Career by optional filter name
    *
    */
    @GetMapping("/careers")
    public ResponseEntity<List<SaveCareer>> getCareers(
            @RequestParam(required = false) String name) {
        List<SaveCareer> careers = careerService.getCareerByName(name);
        return ResponseEntity.ok(careers);
    }

    /** Get Career by mgaCareerId
     *
     */
    @GetMapping("/careers/{mgaCareerId}")
    public ResponseEntity<SaveCareer> getCareerByMgaCareerId(@PathVariable Long mgaCareerId) {
        SaveCareer career = careerService.getCareerByMgaCareerId(mgaCareerId);
        if (career == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(career);
    }
}
