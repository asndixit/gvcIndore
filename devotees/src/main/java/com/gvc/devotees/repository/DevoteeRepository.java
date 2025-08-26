package com.gvc.devotees.repository;

import com.gvc.devotees.entity.Devotee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DevoteeRepository extends JpaRepository<Devotee, Long> {
}
