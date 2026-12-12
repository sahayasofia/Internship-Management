package com.shriya.backend.controller;

import com.shriya.backend.entity.Internship;
import com.shriya.backend.enums.ApplicationStatus;
import com.shriya.backend.repository.ApplicationRepository;
import com.shriya.backend.repository.InternshipRepository;
import com.shriya.backend.repository.StudentProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Endpoints that need no login.
 */
@RestController
@RequiredArgsConstructor
public class PublicController {

    private final StudentProfileRepository studentProfileRepository;
    private final InternshipRepository internshipRepository;
    private final ApplicationRepository applicationRepository;

    /** Health check used by the cloud host to know the service is up. */
    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    /**
     * Totals for the landing page. Returns only counts, so visitors no longer
     * need access to the student and application lists.
     */
    @GetMapping("/api/public/stats")
    public Map<String, Long> stats() {

        List<Internship> internships = internshipRepository.findAll();

        long companies = internships.stream()
                .map(Internship::getCompanyName)
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(name -> !name.isEmpty())
                .map(String::toLowerCase)
                .distinct()
                .count();

        long totalApplications = applicationRepository.count();
        long accepted = applicationRepository.findAll().stream()
                .filter(a -> a.getStatus() == ApplicationStatus.ACCEPTED)
                .count();

        long successRate = totalApplications == 0
                ? 0
                : Math.round(accepted * 100.0 / totalApplications);

        return Map.of(
                "students", studentProfileRepository.count(),
                "companies", companies,
                "internships", (long) internships.size(),
                "successRate", successRate
        );
    }
}
