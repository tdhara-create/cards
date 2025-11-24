package com.learn.cards.entity;

import com.learn.cards.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Cards extends  BaseEntity {

    @Column(name="card_id")
    @Id
    private Long cardId;

    @Column(name="mobile_number")
    private String mobileNumber;

    @Column(name="card_number")
    private String cardNumber;

    @Column(name="card_type")
    private String cardType;
    
    @Column(name="total_limit")
    private Long totalLimit;
    
    @Column(name="amount_used")
    private Long amountUsed;
    
    @Column(name="available_amount")
    private Long availableAmount;

}
