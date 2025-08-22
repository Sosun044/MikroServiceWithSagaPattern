package com.payment.service.impl;

import com.payment.dto.CardDto;
import com.payment.dto.CardRequestDto;
import com.payment.mapper.CardMapper;
import com.payment.model.Card;
import com.payment.repository.CardRepository;
import com.payment.service.ICardService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CardServiceImpl implements ICardService {

    private final CardRepository cardRepository;
    private final CardMapper cardMapper;

    public CardServiceImpl(CardRepository cardRepository, CardMapper cardMapper) {
        this.cardRepository = cardRepository;
        this.cardMapper = cardMapper;

    }

    @Override
    public CardDto addCard(CardRequestDto cardRequestDto) {
        Card card = cardMapper.toEntity(cardRequestDto);
        Card newCard = cardRepository.save(card);
        return cardMapper.toDto(newCard);
    }

    @Override
    public CardDto updateCard(Long id, CardRequestDto cardRequestDto) {
        Card card = cardRepository.findById(id).orElseThrow(() -> new RuntimeException("Card not found"));
        Card newCard = cardMapper.toEntity(cardRequestDto);
        return cardMapper.toDto(cardRepository.save(newCard));
    }

    @Override
    public List<CardDto> getCards() {
        List<Card> cards = cardRepository.findAll();
        return cards.stream().map(
                cardMapper::toDto
        ).toList();
    }

    @Override
    public void deleteCard(Long id) {
        Card card = cardRepository.findById(id).orElseThrow(() -> new RuntimeException("Card not found"));
        cardRepository.delete(card);
    }
}
