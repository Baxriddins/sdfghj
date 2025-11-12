package Baxriddin;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import static java.awt.SystemColor.text;

public class MyBot extends TelegramLongPollingBot {

	private final MyBotService myBotService = new MyBotService();

	@Override
	public void onUpdateReceived(Update update) {
		if (update.hasMessage() && update.getMessage().hasText()) {
			Long chatId = update.getMessage().getChatId();
			String text = update.getMessage().getText();

			switch (text) {
				case "/start":
					try {
						execute(myBotService.language(chatId));
						execute(myBotService.inlineButton(chatId));
					} catch (TelegramApiException e) {
						e.printStackTrace();
					}
					break;

				case "O'zbek tili":
					try {
						execute(myBotService.ozbekTili(chatId));
					} catch (TelegramApiException e) {
						e.printStackTrace();
					}
					break;

				case "Русский язык":
					try {
						execute(myBotService.rusTili(chatId));
					} catch (TelegramApiException e) {
						e.printStackTrace();
					}
					break;

				case "English":
					try {
						execute(myBotService.englishLang(chatId));
					} catch (TelegramApiException e) {
						e.printStackTrace();
					}
					break;

				case "Lotin tili":
				case "Кирилл тили":
					try {
						execute(myBotService.lotinTili(chatId));
					} catch (TelegramApiException e) {
						e.printStackTrace();
					}
					break;
			}

		} else if (update.hasCallbackQuery()) {
			CallbackQuery callbackQuery = update.getCallbackQuery();
			String data = callbackQuery.getData();
			Long chatId = callbackQuery.getMessage().getChatId();

			try {
				switch (data) {
					case "ozbekId":
						execute(myBotService.ozbekTili(chatId));
						break;
					case "rusId":
						execute(myBotService.rusTili(chatId));
						break;
					case "lotinId":
						execute(myBotService.lotinTili(chatId));
						break;
					case "englishId":
						execute(myBotService.englishLang(chatId));
						break;
				}
			} catch (TelegramApiException e) {
				e.printStackTrace();
			}

			if (text.equals("💳 Shox Med Kartasi") ||
					text.equals("💳 Карточка «Shox Med»") ||
					text.equals("💳 Шох Мед Картаси") ||
					text.equals("💳 Shox Med Card")) {
				try {
					execute(myBotService.kartaXizmatlar(chatId));
				} catch (TelegramApiException e) {
					throw new RuntimeException(e);
				}
			}

		}
	}

	@Override
	public String getBotUsername() {
		return "minecraft_productbot";
	}

	@Override
	public String getBotToken() {
		return "8556107989:AAHz3rx74qxeOvJS3gX5FtHcaDmK4OiNz-o";
	}
}
