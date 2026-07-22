package com.spring.amin.core.amin_spring.repo;

import com.spring.amin.core.amin_spring.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepo extends JpaRepository<Player, Long> {
}
