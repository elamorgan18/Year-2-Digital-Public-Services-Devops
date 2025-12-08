package uk.ac.cf.spring.ase_25_team_2.results;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.*;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;
import uk.ac.cf.spring.ase_25_team_2.skills.ScoredSkillDTO;
import uk.ac.cf.spring.ase_25_team_2.skills.TransferableSkillsService;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserService;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class ResultsPageController {

    private final UserService userService;
    private final TransferableSkillsService transferableSkillsService;
    private final AssessmentItemService assessmentService;
    private final OutcomeRepository outcomeRepository;
    private final AssessmentItemRepository assessmentItemRepository;
    private final UserAssessmentStatusRepository statusRepository;

    @Autowired
    public ResultsPageController(
            UserService userService,
            TransferableSkillsService transferableSkillsService,
            AssessmentItemService assessmentService,
            OutcomeRepository outcomeRepository,
            AssessmentItemRepository assessmentItemRepository,
            UserAssessmentStatusRepository statusRepository) {
        this.userService = userService;
        this.transferableSkillsService = transferableSkillsService;
        this.assessmentService = assessmentService;
        this.outcomeRepository = outcomeRepository;
        this.assessmentItemRepository = assessmentItemRepository;
        this.statusRepository = statusRepository;
    }

    @GetMapping("/results")
    public String getResultsPage(Model model, Principal principal) {
        if (principal == null) return "redirect:/login";

        User user = userService.findByUsername(principal.getName());
        if (user == null) return "redirect:/login";

        // 1. Get Scored Skills (Strengths/Weaknesses)
        List<ScoredSkillDTO> allSkills = transferableSkillsService.getScoredSkillsForUser(user.getId());
        List<ScoredSkillDTO> strengths = new ArrayList<>();
        List<ScoredSkillDTO> weaknesses = new ArrayList<>();

        for (ScoredSkillDTO skill : allSkills) {
            if (skill.getScore() >= 5) {
                strengths.add(skill);
            } else {
                weaknesses.add(skill);
            }
        }

        // 2. Calculate Confidence Scores (Only if Completed)
        List<Outcome> outcomes = outcomeRepository.findAll();
        List<OutcomeScoreDTO> outcomeScores = new ArrayList<>();

        for (Outcome outcome : outcomes) {
            List<AssessmentItem> questions = assessmentItemRepository.findByOutcomeIdOrderByIdAsc(outcome.getId());

            int totalQuestions = questions.size();
            int yesCount = 0;
            int answeredCount = 0;

            if (totalQuestions > 0) {
                for (AssessmentItem question : questions) {
                    UserAssessmentStatusId id = new UserAssessmentStatusId();
                    id.setUser(user.getId());
                    id.setAssessmentItem(question.getId());

                    Optional<UserAssessmentStatus> status = statusRepository.findById(id);
                    if (status.isPresent() && status.get().isComplete()) {
                        answeredCount++;
                        if ("Yes".equalsIgnoreCase(status.get().getStatusLevel())) {
                            yesCount++;
                        }
                    }
                }
            }

            boolean isCompleted = (totalQuestions > 0 && answeredCount == totalQuestions);

            String colorClass;
            String message;
            int score = 0;

            if (!isCompleted) {
                // LOGIC: If not fully completed, show Grey "Not Completed"
                colorClass = "text-secondary"; // Grey
                message = "Not Completed";
                score = 0;
            } else {
                // LOGIC: If completed, calculate Score
                score = (int) Math.round(((double) yesCount / totalQuestions) * 5);

                if (score >= 4) {
                    colorClass = "text-success"; // Green
                    message = "High Confidence";
                } else if (score == 3) {
                    colorClass = "text-warning"; // Yellow
                    message = "Medium Confidence";
                } else {
                    colorClass = "text-danger"; // Red
                    message = "Low Confidence";
                }
            }

            outcomeScores.add(new OutcomeScoreDTO(outcome.getTitle(), score, colorClass, message, isCompleted));
        }

        // 3. Get Last Activity Stats
        String lastDate = assessmentService.getLastActivityDate(user.getId());
        int progress = assessmentService.getCompletionPercentage(user.getId());

        model.addAttribute("strengths", strengths);
        model.addAttribute("weaknesses", weaknesses);
        model.addAttribute("lastDate", lastDate);
        model.addAttribute("progress", progress);
        model.addAttribute("outcomeScores", outcomeScores);

        return "results/results";
    }
}
