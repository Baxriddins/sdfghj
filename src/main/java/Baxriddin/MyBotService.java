package Baxriddin;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class MyBotService {

	public SendMessage language(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));
		sendMessage.setText("Shox Med Hospital botiga xush kelibsiz!\nTilni tanlang:");

		ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
		replyKeyboardMarkup.setResizeKeyboard(true);

		List<KeyboardRow> rowList = new ArrayList<>();

		KeyboardRow row1 = new KeyboardRow();
		row1.add(new KeyboardButton("O'zbek tili"));
		row1.add(new KeyboardButton("Русский язык"));
		rowList.add(row1);

		KeyboardRow row2 = new KeyboardRow();
		row2.add(new KeyboardButton("English"));
		row2.add(new KeyboardButton("Lotin tili"));
		rowList.add(row2);

		replyKeyboardMarkup.setKeyboard(rowList);
		sendMessage.setReplyMarkup(replyKeyboardMarkup);
		return sendMessage;
	}

	public SendMessage ozbekTili(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));
		sendMessage.setText("Bu Bot Sizga Shox Med Hospital xizmatlarini taqdim etadi.");

		ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
		replyKeyboardMarkup.setResizeKeyboard(true);

		List<KeyboardRow> rowList = new ArrayList<>();
		KeyboardRow row = new KeyboardRow();
		row.add(new KeyboardButton("💳 Shox Med Kartasi"));
		rowList.add(row);

		replyKeyboardMarkup.setKeyboard(rowList);
		sendMessage.setReplyMarkup(replyKeyboardMarkup);
		return sendMessage;
	}

	public SendMessage rusTili(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));
		sendMessage.setText("Этот бот предоставит вам услуги больницы Shox Med.");

		ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
		replyKeyboardMarkup.setResizeKeyboard(true);

		List<KeyboardRow> rowList = new ArrayList<>();
		KeyboardRow row = new KeyboardRow();
		row.add(new KeyboardButton("💳 Карточка «Shox Med»"));
		rowList.add(row);

		replyKeyboardMarkup.setKeyboard(rowList);
		sendMessage.setReplyMarkup(replyKeyboardMarkup);
		return sendMessage;
	}

	public SendMessage lotinTili(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));
		sendMessage.setText("Бу Бот Сизга Шох Мед Ҳоспитал хизматларини тақдим этади.");

		ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
		replyKeyboardMarkup.setResizeKeyboard(true);

		List<KeyboardRow> rowList = new ArrayList<>();
		KeyboardRow row = new KeyboardRow();
		row.add(new KeyboardButton("💳 Шох Мед Картаси"));
		rowList.add(row);

		replyKeyboardMarkup.setKeyboard(rowList);
		sendMessage.setReplyMarkup(replyKeyboardMarkup);
		return sendMessage;
	}

	public SendMessage englishLang(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));
		sendMessage.setText("This Bot provides you with the services of Shox Med Hospital.");

		ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
		replyKeyboardMarkup.setResizeKeyboard(true);

		List<KeyboardRow> rowList = new ArrayList<>();
		KeyboardRow row = new KeyboardRow();
		row.add(new KeyboardButton("💳 Shox Med Card"));
		rowList.add(row);

		replyKeyboardMarkup.setKeyboard(rowList);
		sendMessage.setReplyMarkup(replyKeyboardMarkup);
		return sendMessage;
	}

	public SendMessage inlineButton(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));
		sendMessage.setText("Shox Med Hospital botiga xush kelibsiz!\nTilni tanlang:");

		InlineKeyboardMarkup inlineKeyboardMarkup = new InlineKeyboardMarkup();
		List<List<InlineKeyboardButton>> rowList = new ArrayList<>();

		List<InlineKeyboardButton> row1 = new ArrayList<>();
		InlineKeyboardButton btn1 = new InlineKeyboardButton();
		btn1.setText("O'zbek tili");
		btn1.setCallbackData("ozbekId");
		row1.add(btn1);

		InlineKeyboardButton btn2 = new InlineKeyboardButton();
		btn2.setText("Русский язык");
		btn2.setCallbackData("rusId");
		row1.add(btn2);

		rowList.add(row1);

		List<InlineKeyboardButton> row2 = new ArrayList<>();
		InlineKeyboardButton btn3 = new InlineKeyboardButton();
		btn3.setText("Ўзбек тили");
		btn3.setCallbackData("lotinId");
		row2.add(btn3);

		InlineKeyboardButton btn4 = new InlineKeyboardButton();
		btn4.setText("English");
		btn4.setCallbackData("englishId");
		row2.add(btn4);

		rowList.add(row2);

		inlineKeyboardMarkup.setKeyboard(rowList);
		sendMessage.setReplyMarkup(inlineKeyboardMarkup);
		return sendMessage;
	}

	public SendMessage kartaXizmatlar(Long chatId) {
		SendMessage sendMessage = new SendMessage();
		sendMessage.setChatId(String.valueOf(chatId));

		String text = """
				💳 *Shox Med Kartasi maʼlumotlari:*
				
				🔢 Karta raqami: `8600 1234 5678 9012`
				
				🏥 Mavjud xizmatlar:
				• Qon tahlili — 25 000 soʻm
				• Umumiy tekshiruv — 45 000 soʻm
				• Tish davolash — 80 000 soʻm
				• EKG yurak tekshiruvi — 60 000 soʻm
				• Massaj xizmati — 40 000 soʻm
				ℹ️ Qoʻshimcha maʼlumot olish uchun /start ni bosing.
				""";

		sendMessage.setParseMode("Markdown");
		sendMessage.setText(text);
		return sendMessage;
	}

}
