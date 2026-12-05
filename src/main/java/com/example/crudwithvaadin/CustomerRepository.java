package com.example.crudwithvaadin;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	List<Customer> findByLastNameStartsWithIgnoreCase(String lastName);

	List<Customer> findAllByOrderByIdAsc();

	@Query("""
		select customer from Customer customer
		where locate(lower(:name), lower(concat(customer.firstName, ' ', customer.lastName))) > 0
		order by customer.id
		""")
	List<Customer> findByName(@Param("name") String name);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select customer from Customer customer where customer.id = :id")
	Optional<Customer> findForUpdate(@Param("id") Long id);
}
