package com.kainmvc.second_hand_be.repository;

import com.kainmvc.second_hand_be.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IReportRepository extends JpaRepository<Report,Long> {
}
