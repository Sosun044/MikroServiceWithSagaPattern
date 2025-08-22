package com.payment.controller.impl;

import com.payment.controller.ICardController;
import com.payment.dto.CardDto;
import com.payment.dto.CardRequestDto;
import com.payment.service.ICardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("rest/api/card")
public class CardControllerImpl implements ICardController {
    private final ICardService cardService;

    public CardControllerImpl(ICardService cardService) {
        this.cardService = cardService;
    }
    @PostMapping("/add")
    @Override
    public CardDto addCard(@RequestBody CardRequestDto cardRequestDto) {
        return cardService.addCard(cardRequestDto);
    }
    @PutMapping("/update/{id}")
    @Override
    public CardDto updateCard(@PathVariable Long id,@RequestBody CardRequestDto cardRequestDto) {
        return cardService.updateCard(id, cardRequestDto);
    }
    @GetMapping("/find-all")
    @Override
    public List<CardDto> getCards() {
        return cardService.getCards();
    }
    @DeleteMapping("/delete/{id}")
    @Override
    public void deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id);
    }
}
