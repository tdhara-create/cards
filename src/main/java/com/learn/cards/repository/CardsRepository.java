package com.learn.cards.repository;



import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;


import com.learn.cards.entity.Cards;

import java.util.Optional;

@Repository
public interface CardsRepository extends JpaRepository<Cards, Long> {

    Optional<Cards> findByCardId(Long cardId);
    Optional<Cards> findByMobileNumber(String mobileNumber);

    @Transactional
    @Modifying
    void deleteByCardId(Long cardId);

}
