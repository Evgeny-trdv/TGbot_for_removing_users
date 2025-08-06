package com.tgbot.deleting_bot.service;

import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Service
public class SenderTextMessage {

    public SendMessage sendTextDeletingUser() throws TelegramApiException {
        SendMessage message = new SendMessage();
        message.setText("Пользователь удален");
        return message;
    }
}
