package com.example.crudwithvaadin;

import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> list(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAllByOrderByIdAsc();
        }
        return repository.findByName(name.strip());
    }

    @GetMapping("/{id}")
    public Customer get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> missingCustomer(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Customer> create(@RequestBody CustomerRequest request) {
        Customer customer = repository.save(new Customer(
                validateName(request.firstName(), "firstName"),
                validateName(request.lastName(), "lastName")));
        URI location = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(customer.getId())
                .toUri();
        return ResponseEntity.created(location).body(customer);
    }

    @PutMapping(path = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Transactional
    public Customer update(@PathVariable Long id, @RequestBody CustomerRequest request) {
        String firstName = validateName(request.firstName(), "firstName");
        String lastName = validateName(request.lastName(), "lastName");
        Customer customer = repository.findForUpdate(id).orElseThrow(() -> missingCustomer(id));
        customer.setFirstName(firstName);
        customer.setLastName(lastName);
        return customer;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Transactional
    public void delete(@PathVariable Long id) {
        Customer customer = repository.findForUpdate(id).orElseThrow(() -> missingCustomer(id));
        repository.delete(customer);
    }

    private static String validateName(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " is required.");
        }
        String name = value.strip();
        if (name.length() > 255) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " must be at most 255 characters.");
        }
        return name;
    }

    private static ResponseStatusException missingCustomer(Long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer " + id + " was not found.");
    }

    public record CustomerRequest(String firstName, String lastName) {
    }
}
