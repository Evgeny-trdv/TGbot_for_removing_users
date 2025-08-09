package com.tgbot.deleting_bot.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.groupadministration.BanChatMember;
import org.telegram.telegrambots.meta.api.methods.groupadministration.UnbanChatMember;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import static com.tgbot.deleting_bot.constant.TelegramConstant.TARGET_CHANNELS;

/**
 * Сервис для удаления и разбанивания пользователя из списка всех приватных каналов
 */
@Service
public class RemoverUserFromChannelsService {

    private final TelegramBot bot;

    @Lazy
    public RemoverUserFromChannelsService(TelegramBot bot) {
        this.bot = bot;
    }

    /**
     * метод удаляющий и разбанивающий пользователя из списка приватных каналов через цикл
     * @param chatId id чата последователя
     */
    public void deleteUserFromChannels(Long chatId) {
        for (String channelId : TARGET_CHANNELS) {
            try {
                BanChatMember ban = new BanChatMember(channelId, chatId);
                bot.execute(ban);

                UnbanChatMember unban = new UnbanChatMember(channelId, chatId);
                bot.execute(unban);

            } catch (IllegalAccessError e) {
                System.err.println("Error removing user from channel " + chatId + ": " + e.getMessage());
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
