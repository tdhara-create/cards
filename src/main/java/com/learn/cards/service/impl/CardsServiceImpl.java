package com.learn.cards.service.impl;

import java.util.Optional;

import org.springframework.stereotype.Service;


import com.learn.cards.dto.CardsDto;
import com.learn.cards.entity.Cards;
import com.learn.cards.exception.CardAlreadyExistsException;
import com.learn.cards.exception.ResourceNotFoundException;
import com.learn.cards.mapper.CardsMapper;
import com.learn.cards.repository.CardsRepository;
import com.learn.cards.service.ICardsService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CardsServiceImpl implements ICardsService {

	private CardsRepository cardsRepository;

	/**
	 * @param cardsDto - CardsDto Object
	 */
	@Override
	public void createCard(CardsDto cardsDto) {
		Cards cards = CardsMapper.mapToCards(cardsDto, new Cards());
		Optional<Cards> optionalCards = cardsRepository.findByMobileNumber(cardsDto.getMobileNumber());
		if (optionalCards.isPresent()) {
			throw new CardAlreadyExistsException(
					"Card already registered with given mobileNumber " + cardsDto.getMobileNumber());
		}

		cardsRepository.save(cards);
	}


	/**
	 * @param mobileNumber - Input Mobile Number
	 * @return Card Details based on a given mobileNumber
	 */
	@Override
	public CardsDto fetchCard(String mobileNumber) {
		Cards cards = cardsRepository.findByMobileNumber(mobileNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Card", "mobileNumber", mobileNumber));
		CardsDto cardsDto = CardsMapper.mapToCardsDto(cards, new CardsDto());
		return cardsDto;
	}

	/**
	 * @param cardsDto - CardsDto Object
	 * @return boolean indicating if the update of Card details is successful or
	 *         not
	 */
	@Override
	public boolean updateCard(CardsDto cardsDto) {
		boolean isUpdated = false;
		if (cardsDto != null) {
			Cards cards = cardsRepository.findById(cardsDto.getCardId()).orElseThrow(
					() -> new ResourceNotFoundException("Card", "CardId", cardsDto.getCardId().toString()));
			CardsMapper.mapToCards(cardsDto, cards);
			cards = cardsRepository.save(cards);
			isUpdated = true;
		}
		return isUpdated;
	}

	/**
	 * @param mobileNumber - Input Mobile Number
	 * @return boolean indicating if the delete of Card details is successful or
	 *         not
	 */
	@Override
	public boolean deleteCard(String mobileNumber) {
		Cards card = cardsRepository.findByMobileNumber(mobileNumber)
				.orElseThrow(() -> new ResourceNotFoundException("Card", "mobileNumber", mobileNumber));
		cardsRepository.deleteByCardId(card.getCardId());
		return true;
	}

}
