package com.learn.cards.mapper;

import com.learn.cards.dto.CardsDto;
import com.learn.cards.entity.Cards;

public class CardsMapper {

	public static CardsDto mapToCardsDto(Cards cards, CardsDto cardsDto) {
		cardsDto.setCardId(cards.getCardId());
		cardsDto.setCardNumber(cards.getCardNumber());
		cardsDto.setCardType(cards.getCardType());
		cardsDto.setMobileNumber(cards.getMobileNumber());
		cardsDto.setTotalLimit(cards.getTotalLimit());
		cardsDto.setAmountUsed(cards.getAmountUsed());
		cardsDto.setAvailableAmount(cards.getAvailableAmount());
        return cardsDto;
    }

    public static Cards mapToCards(CardsDto cardsDto, Cards cards) {
    	cards.setCardId(cardsDto.getCardId());
    	cards.setCardNumber(cardsDto.getCardNumber());
    	cards.setCardType(cardsDto.getCardType());
    	cards.setMobileNumber(cardsDto.getMobileNumber());
    	cards.setTotalLimit(cardsDto.getTotalLimit());
    	cards.setAmountUsed(cardsDto.getAmountUsed());
    	cards.setAvailableAmount(cardsDto.getAvailableAmount());
        return cards;
    }
}
