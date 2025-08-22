package com.payment.mapper;

import com.payment.dto.CardDto;
import com.payment.dto.CardRequestDto;
import com.payment.model.Card;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CardMapper {
    public Card toEntity(CardRequestDto cardRequestDto);

    public CardDto toDto(Card card);
}
