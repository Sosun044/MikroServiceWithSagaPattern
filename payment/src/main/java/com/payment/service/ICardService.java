package com.payment.service;

import com.payment.dto.CardDto;
import com.payment.dto.CardRequestDto;

import java.util.List;

public interface ICardService {
    public CardDto addCard(CardRequestDto cardRequestDto);
    public CardDto updateCard(Long id, CardRequestDto cardRequestDto);
    public List<CardDto> getCards();
    public void deleteCard(Long id);
}
