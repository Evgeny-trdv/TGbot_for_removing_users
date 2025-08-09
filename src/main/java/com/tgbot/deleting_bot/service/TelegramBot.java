package com.tgbot.deleting_bot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class TelegramBot extends TelegramLongPollingBot {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.bot.username}")
    private String botUsername;

    private final RemoverUserFromChannelsService removerUserFromChannelsService;
    private final SenderTextMessage senderTextMessage;

    public TelegramBot(RemoverUserFromChannelsService removerUserFromChannelsService, SenderTextMessage senderTextMessage) {
        this.removerUserFromChannelsService = removerUserFromChannelsService;
        this.senderTextMessage = senderTextMessage;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }


    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {

            Long chatId = Long.valueOf(update.getMessage().getText());
            removerUserFromChannelsService.deleteUserFromChannels(chatId);
            try {
                execute(senderTextMessage.sendTextDeletingUser());
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
