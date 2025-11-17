package com.deepak.kiddo.repo;

import com.deepak.kiddo.entity.Position;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PositionRepo  extends JpaRepository<Position, Integer> {
}
