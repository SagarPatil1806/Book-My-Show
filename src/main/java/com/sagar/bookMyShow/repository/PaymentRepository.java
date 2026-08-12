package com.sagar.bookMyShow.repository;

import com.sagar.bookMyShow.modal.Booking;
import com.sagar.bookMyShow.modal.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long>
{

    Optional<Payment> findByTranscationId(String transactionId);

}
