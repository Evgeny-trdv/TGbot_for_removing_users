package com.tgbot.deleting_bot.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.groupadministration.BanChatMember;
import org.telegram.telegrambots.meta.api.methods.groupadministration.UnbanChatMember;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import static com.tgbot.deleting_bot.constant.TelegramConstant.TARGET_CHANNELS;

@Service
public class DeletingService {

    private final TelegramBot bot;

    @Lazy
    public DeletingService(TelegramBot bot) {
        this.bot = bot;
    }

    public void deleteUserFromChannels(Long chatId) {
        for (String channelId : TARGET_CHANNELS) {
            try {
                // Сначала баним (это удалит из канала)
                BanChatMember ban = new BanChatMember(channelId, chatId);
                bot.execute(ban);

                // Затем разбаниваем (если нужно, чтобы мог присоединиться снова)
                UnbanChatMember unban = new UnbanChatMember(channelId, chatId);
                bot.execute(unban);

            } catch (IllegalAccessError e) {
                //allSuccess = false;
                // Логируем ошибку для конкретного канала
                System.err.println("Error removing user from channel " + chatId + ": " + e.getMessage());
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
