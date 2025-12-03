package uk.ac.cf.spring.ase_25_team_2.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItem;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemRepository;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.DigitalServiceStandard;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.DigitalServiceStandardRepository;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkills;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsRepository;

import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin/assessments")
public class AdminAssessmentController {

    private final OutcomeRepository outcomeRepository;
    private final AssessmentItemRepository assessmentItemRepository;
    private final TransferableSkillsRepository transferableSkillsRepository;
    private final DigitalServiceStandardRepository digitalServiceStandardRepository;

    public AdminAssessmentController(
            OutcomeRepository outcomeRepository,
            AssessmentItemRepository assessmentItemRepository,
            TransferableSkillsRepository transferableSkillsRepository,
            DigitalServiceStandardRepository digitalServiceStandardRepository) {
        this.outcomeRepository = outcomeRepository;
        this.assessmentItemRepository = assessmentItemRepository;
        this.transferableSkillsRepository = transferableSkillsRepository;
        this.digitalServiceStandardRepository = digitalServiceStandardRepository;
    }

    // displaying assessments

    @GetMapping("/manage")
    public String showManagementPage(Model model) {
        List<Outcome> outcomes = outcomeRepository.findAll();

        List<Map<String, Object>> assessmentData = outcomes.stream()
                .map(outcome -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("id", outcome.getId());
                    data.put("title", outcome.getTitle());
                    data.put("description", outcome.getDescription());

                    long questionCount = assessmentItemRepository.findByOutcomeIdOrderByIdAsc(outcome.getId()).size();
                    data.put("questionCount", questionCount);

                    return data;
                })
                .collect(Collectors.toList());

        model.addAttribute("assessments", assessmentData);
        return "admin/admin-assessment-management";
    }

    // displaying assessment question /edit/(assessments id)

    @GetMapping("/edit/{id}")
    public String showEditAssessmentPage(@PathVariable Long id, Model model) {
        Optional<Outcome> outcomeOpt = outcomeRepository.findById(id);

        if (outcomeOpt.isEmpty()) {
            return "redirect:/admin/assessments/manage";
        }

        Outcome outcome = outcomeOpt.get();
        List<AssessmentItem> questions = assessmentItemRepository.findByOutcomeIdOrderByIdAsc(id);

        model.addAttribute("outcome", outcome);
        model.addAttribute("questions", questions);

        return "admin/admin-assessment-edit";
    }

    // editing an assessments question /assessments/question/edit/(question id)

    @GetMapping("/question/edit/{id}")
    public String showEditQuestionForm(@PathVariable Long id, Model model) {
        Optional<AssessmentItem> questionOpt = assessmentItemRepository.findById(id);

        if (questionOpt.isEmpty()) {
            return "redirect:/admin/assessments/manage";
        }

        AssessmentItem question = questionOpt.get();
        List<TransferableSkills> allTransferableSkills = transferableSkillsRepository.findAll();
        List<DigitalServiceStandard> allStandards = digitalServiceStandardRepository.findAll();

        model.addAttribute("question", question);
        model.addAttribute("allTransferableSkills", allTransferableSkills);
        model.addAttribute("allStandards", allStandards);

        return "admin/admin-question-edit";
    }

    // updating existing questions

    @PostMapping("/question/edit/{id}")
    public String updateQuestion(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String capability,
            @RequestParam String description,
            @RequestParam(required = false) List<Long> transferableSkillIds,
            @RequestParam(required = false) List<Long> standardIds,
            RedirectAttributes redirectAttributes) {

        Optional<AssessmentItem> questionOpt = assessmentItemRepository.findById(id);

        if (questionOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Question not found!");
            return "redirect:/admin/assessments/manage";
        }

        AssessmentItem question = questionOpt.get();

        question.setTitle(title);
        question.setCapability(capability);
        question.setDescription(description);

        question.getTransferableSkills().clear();
        if (transferableSkillIds != null && !transferableSkillIds.isEmpty()) {
            for (Long skillId : transferableSkillIds) {
                transferableSkillsRepository.findById(skillId)
                        .ifPresent(skill -> question.getTransferableSkills().add(skill));
            }
        }

        question.getStandards().clear();
        if (standardIds != null && !standardIds.isEmpty()) {
            for (Long standardId : standardIds) {
                digitalServiceStandardRepository.findById(standardId)
                        .ifPresent(standard -> question.getStandards().add(standard));
            }
        }

        assessmentItemRepository.save(question);

        redirectAttributes.addFlashAttribute("successMessage", "Question updated successfully!");
        return "redirect:/admin/assessments/edit/" + question.getOutcome().getId();
    }

    // deleting questions

    @PostMapping("/question/delete/{id}")
    public String deleteQuestion(
            @PathVariable Long id,
            @RequestParam Long outcomeId,
            RedirectAttributes redirectAttributes) {

        if (assessmentItemRepository.existsById(id)) {
            assessmentItemRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Question deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Question not found!");
        }

        return "redirect:/admin/assessments/edit/" + outcomeId;
    }

    // display question creation form

    @GetMapping("/question/create")
    public String showCreateQuestionForm(@RequestParam Long outcomeId, Model model) {
        Optional<Outcome> outcomeOpt = outcomeRepository.findById(outcomeId);

        if (outcomeOpt.isEmpty()) {
            return "redirect:/admin/assessments/manage";
        }

        Outcome outcome = outcomeOpt.get();
        List<TransferableSkills> allTransferableSkills = transferableSkillsRepository.findAll();
        List<DigitalServiceStandard> allStandards = digitalServiceStandardRepository.findAll();

        model.addAttribute("outcome", outcome);
        model.addAttribute("allTransferableSkills", allTransferableSkills);
        model.addAttribute("allStandards", allStandards);

        return "admin/admin-question-create";
    }

    // creates a new question, with the next available id in the question table

    @PostMapping("/question/create")
    public String createQuestion(
            @RequestParam Long outcomeId,
            @RequestParam String title,
            @RequestParam String capability,
            @RequestParam String description,
            @RequestParam(required = false) List<Long> transferableSkillIds,
            @RequestParam(required = false) List<Long> standardIds,
            RedirectAttributes redirectAttributes) {

        Optional<Outcome> outcomeOpt = outcomeRepository.findById(outcomeId);

        if (outcomeOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Assessment not found!");
            return "redirect:/admin/assessments/manage";
        }

        Outcome outcome = outcomeOpt.get();

        AssessmentItem newQuestion = new AssessmentItem();
        newQuestion.setTitle(title);
        newQuestion.setCapability(capability);
        newQuestion.setDescription(description);
        newQuestion.setOutcome(outcome);

        if (transferableSkillIds != null && !transferableSkillIds.isEmpty()) {
            Set<TransferableSkills> skills = new HashSet<>();
            for (Long skillId : transferableSkillIds) {
                transferableSkillsRepository.findById(skillId)
                        .ifPresent(skills::add);
            }
            newQuestion.setTransferableSkills(skills);
        } else {
            newQuestion.setTransferableSkills(new HashSet<>());
        }

        if (standardIds != null && !standardIds.isEmpty()) {
            Set<DigitalServiceStandard> standards = new HashSet<>();
            for (Long standardId : standardIds) {
                digitalServiceStandardRepository.findById(standardId)
                        .ifPresent(standards::add);
            }
            newQuestion.setStandards(standards);
        } else {
            newQuestion.setStandards(new HashSet<>());
        }

        assessmentItemRepository.save(newQuestion);

        redirectAttributes.addFlashAttribute("successMessage", "Question created successfully!");
        return "redirect:/admin/assessments/edit/" + outcomeId;
    }

    // updating assessment outcome

    @PostMapping("/outcome/edit/{id}")
    public String updateOutcome(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String description,
            RedirectAttributes redirectAttributes) {

        Optional<Outcome> outcomeOpt = outcomeRepository.findById(id);

        if (outcomeOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Assessment not found!");
            return "redirect:/admin/assessments/manage";
        }

        Outcome outcome = outcomeOpt.get();
        outcome.setTitle(title);
        outcome.setDescription(description);

        outcomeRepository.save(outcome);

        redirectAttributes.addFlashAttribute("successMessage", "Assessment updated successfully!");
        return "redirect:/admin/assessments/edit/" + id;
    }

    //creating assessment outcome

    @PostMapping("/outcome/create")
    public String createOutcome(
            @RequestParam String title,
            @RequestParam String description,
            RedirectAttributes redirectAttributes) {

        Outcome newOutcome = new Outcome();
        newOutcome.setTitle(title);
        newOutcome.setDescription(description);

        outcomeRepository.save(newOutcome);

        redirectAttributes.addFlashAttribute("successMessage",
                "Assessment created successfully! Now add questions to it.");
        return "redirect:/admin/assessments/edit/" + newOutcome.getId();
    }

    //deleting assessment outcome

    @PostMapping("/outcome/delete/{id}")
    public String deleteOutcome(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        if (outcomeRepository.existsById(id)) {
            Outcome outcome = outcomeRepository.findById(id).get();
            String title = outcome.getTitle();

            outcomeRepository.deleteById(id);

            redirectAttributes.addFlashAttribute("successMessage",
                    "Assessment '" + title + "' and all its questions have been deleted.");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Assessment not found!");
        }

        return "redirect:/admin/assessments/manage";
    }
}
