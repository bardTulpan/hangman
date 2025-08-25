package org.example.withGpt;

public enum GameState {
    PLAYING("Игра продолжается"),
    WON("🎉 Поздравляем! Вы выиграли!"),
    LOST("💀 Игра окончена! Вы проиграли"),
    READY("Готов к игре");

    private final String message;

    GameState(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
