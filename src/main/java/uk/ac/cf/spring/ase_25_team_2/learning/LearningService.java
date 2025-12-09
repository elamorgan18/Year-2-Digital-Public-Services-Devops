package uk.ac.cf.spring.ase_25_team_2.learning;

import org.springframework.stereotype.Service;
import uk.ac.cf.spring.ase_25_team_2.outcome.Outcome;
import uk.ac.cf.spring.ase_25_team_2.outcome.OutcomeRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LearningService {

    private final OutcomeRepository outcomeRepository;

    public LearningService(OutcomeRepository outcomeRepository) {
        this.outcomeRepository = outcomeRepository;
    }
         // Returns all learning outcomes stored in the database
    public List<Outcome> getAllOutcomes() {
        return outcomeRepository.findAll();
    }

        // Returns resources for each outcome to help users improve weak areas.
    public Map<String, List<Resource>> getAllResourcesByOutcome() {

        Map<String, List<Resource>> resources = new HashMap<>();

        resources.put("Building a Team", List.of(
                new Resource("Set up a service team at each phase – GOV.UK",
                        "https://www.gov.uk/service-manual/the-team/set-up-a-service-team"),
                new Resource("Create digital teams – Digital Public Services Wales",
                        "https://digitalpublicservices.gov.wales/guidance-and-standards/create-digital-teams"),
                new Resource("What each role does in a service team – GOV.UK",
                        "https://www.gov.uk/service-manual/the-team/what-each-role-does-in-service-team")
        ));

        resources.put("Designing a user journey", List.of(
                new Resource("Map and understand a user’s whole problem – GOV.UK Service Manual",
                        "https://www.gov.uk/service-manual/design/map-a-users-whole-problem"),
                new Resource("Service design tools: Journey map – Digital Public Services Wales",
                        "https://digitalpublicservices.gov.wales/guidance-and-standards/meet-user-needs/service-design-tools/journey-map"),
                new Resource("Journey Mapping 101 – Nielsen Norman Group",
                        "https://www.nngroup.com/articles/journey-mapping-101/")
        ));

        resources.put("Designing Content", List.of(
                new Resource("Considering user needs in content design – Digital Public Services Wales",
                        "https://digitalpublicservices.gov.wales/guidance-and-standards/meet-user-needs/considering-user-needs-content-design"),
                new Resource("Content design: planning, writing and managing content – GOV.UK",
                        "https://www.gov.uk/guidance/content-design"),
                new Resource("Designing bilingual user-centred services – Digital Public Services Wales",
                        "https://digitalpublicservices.gov.wales/guidance-and-standards/meet-user-needs/designing-bilingual-user-centred-services")
        ));

        resources.put("Managing a service", List.of(
                new Resource("Service design: an introduction – Digital Public Services Wales",
                        "https://digitalpublicservices.gov.wales/guidance-and-standards/meet-user-needs/service-design-introduction"),
                new Resource("Operate a reliable service (Point 14) – GOV.UK Service Standard",
                        "https://www.gov.uk/service-manual/service-standard/point-14-operate-a-reliable-service"),
                new Resource("Service patterns – Digital Public Services Wales",
                        "https://digitalpublicservices.gov.wales/our-work/service-patterns")
        ));

        resources.put("Managing technology for a service", List.of(
                new Resource("Service Manual – Centre for Digital Public Services (Wales)",
                        "https://digitalpublicservices.gov.wales/guidance-and-standards/service-manual"),
                new Resource("Technology Code of Practice – GOV.UK",
                        "https://www.gov.uk/guidance/the-technology-code-of-practice"),
                new Resource("Service Standard for Wales (Use scalable technology) – CDPS Knowledge Hub",
                        "https://cdps-wales.github.io/knowledge-hub/en/service-standard.html")
        ));

        resources.put("Managing data for a service", List.of(
                new Resource("Using performance data to improve your service – GOV.UK Service Manual",
                        "https://www.gov.uk/service-manual/measuring-success/using-data-to-improve-your-service-an-introduction"),
                new Resource("A guide to the data protection principles – ICO",
                        "https://ico.org.uk/for-organisations/uk-gdpr-guidance-and-resources/data-protection-principles/a-guide-to-the-data-protection-principles/"),
                new Resource("Data sharing: a code of practice – ICO",
                        "https://ico.org.uk/for-organisations/uk-gdpr-guidance-and-resources/data-sharing/data-sharing-a-code-of-practice/")
        ));

        return resources;
    }
}