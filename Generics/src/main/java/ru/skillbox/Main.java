package ru.skillbox;

import ru.skillbox.notification.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<EmailNotification> emails = Arrays.asList(
            new EmailNotification("Регистрация", "Спасибо за регистрацию!", Arrays.asList("egor@java.skillbox.ru")),
            new EmailNotification("Подтверждение", "Ваш аккаунт подтверждён!", Arrays.asList("anna@java.skillbox.ru")),
            new EmailNotification("Скидка", "Получите скидку 20% на первый заказ!", Arrays.asList("yana@java.skillbox.ru"))
        );

        List<SmsNotification> smsList = Arrays.asList(
            new SmsNotification("Спасибо за регистрацию!", Arrays.asList("+70001234567")),
            new SmsNotification("Ваша заявка одобрена!", Arrays.asList("+79998887766")),
            new SmsNotification("Ваш заказ отправлен!", Arrays.asList("+75554443322"))
        );

        List<PushNotification> pushList = Arrays.asList(
            new PushNotification("Регистрация", "Спасибо за регистрацию!", "o.yanovich"),
            new PushNotification("Обновление", "Вышла новая версия приложения!", "masha.k"),
            new PushNotification("Акция", "Не упустите скидку 50% сегодня!", "oleg.t")
        );

        EmailNotificationSender emailSender = new EmailNotificationSender();
        SmsNotificationSender smsSender = new SmsNotificationSender();
        PushNotificationSender pushSender = new PushNotificationSender();

        emailSender.send(emails);
        smsSender.send(smsList);
        pushSender.send(pushList);
    }
}

