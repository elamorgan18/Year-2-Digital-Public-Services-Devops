package uk.ac.cf.spring.ase_25_team_2.outcome;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItem;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.AssessmentItemRepository;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.UserAssessmentStatus;
import uk.ac.cf.spring.ase_25_team_2.assessment_item.UserAssessmentStatusRepository;
import uk.ac.cf.spring.ase_25_team_2.users.User;
import uk.ac.cf.spring.ase_25_team_2.users.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
public class OutcomeController {

    private final OutcomeRepository outcomeRepository;
    private final AssessmentItemRepository itemRepository;
    private final UserRepository userRepository;
    private final UserAssessmentStatusRepository statusRepository;

    public OutcomeController(
            OutcomeRepository outcomeRepository,
            AssessmentItemRepository itemRepository,
            UserRepository userRepository,
            UserAssessmentStatusRepository statusRepository) {
        this.outcomeRepository = outcomeRepository;
        this.itemRepository = itemRepository;
        this.userRepository = userRepository;
        this.statusRepository = statusRepository;
    }

    private Optional<User> getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getName())) {
            return Optional.empty();
        }
        return userRepository.findByUsername(auth.getName());
    }

    private String calculateOutcomeStatus(Outcome outcome, User user) {
        List<AssessmentItem> allItems = itemRepository.findByOutcomeIdOrderByIdAsc(outcome.getId());
        int totalItems = allItems.size();

        if (totalItems == 0) return "N/A";

        Set<Long> itemIdsForOutcome = allItems.stream().map(AssessmentItem::getId).collect(Collectors.toSet());
        List<UserAssessmentStatus> allStatuses = statusRepository.findAll();

        long completedCount = allStatuses.stream()
                .filter(status -> status.getUser().getId().equals(user.getId()))
                .filter(status -> itemIdsForOutcome.contains(status.getAssessmentItem().getId()))
                .filter(UserAssessmentStatus::isComplete)
                .count();

        if (completedCount == 0) return "Not Started";
        else if (completedCount < totalItems) return "To Be Completed";
        else return "Completed";
    }

    @GetMapping("/assessment/dashboard")
    public String showDashboard(Model model,
                                @RequestParam(required = false) String search,
                                @RequestParam(required = false) String status) {

        Optional<User> userOpt = getCurrentUser();
        if (userOpt.isEmpty()) return "redirect:/login";
        User user = userOpt.get();

        List<Outcome> outcomes = outcomeRepository.findAll();

        List<AssessmentDashboardItemDTO> assessments = outcomes.stream()
                .map(outcome -> {
                    Optional<AssessmentItem> firstItem = itemRepository.findFirstByOutcomeIdOrderByIdAsc(outcome.getId());
                    Long startId = firstItem.map(AssessmentItem::getId).orElse(0L);
                    String outcomeStatus = calculateOutcomeStatus(outcome, user);

                    return new AssessmentDashboardItemDTO(
                            outcome.getTitle(),
                            startId,
                            outcome.getId(),
                            outcomeStatus
                    );
                })
                .filter(dto -> {
                    // Filter by Search (Title)
                    if (search != null && !search.isEmpty()) {
                        if (!dto.getTitle().toLowerCase().contains(search.toLowerCase())) {
                            return false;
                        }
                    }
                    // Filter by Status
                    if (status != null && !status.isEmpty() && !"All".equals(status)) {
                        if (!dto.getStatus().equalsIgnoreCase(status)) {
                            return false;
                        }
                    }
                    return true;
                })
                .collect(Collectors.toList());

        model.addAttribute("assessments", assessments);
        model.addAttribute("currentSearch", search);
        model.addAttribute("currentStatus", status);
        return "assessment/dashboard";
    }
}