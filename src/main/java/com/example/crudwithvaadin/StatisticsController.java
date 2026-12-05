package com.example.crudwithvaadin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatisticsController {

    private static final String CONTRIBUTOR_STUDENT_ID = "71608";

    private final CustomerRepository repository;

    public StatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/api/customers/statistics")
    public CustomerStatistics statistics() {
        return new CustomerStatistics(repository.count(), CONTRIBUTOR_STUDENT_ID);
    }

    public record CustomerStatistics(long totalCustomers, String contributorStudentId) {
    }
}
