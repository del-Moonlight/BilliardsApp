package com.billiards.app.repository;

import com.billiards.app.entity.MatchInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<MatchInfo, Long> {}