package ru.chernova.secret;
import java.util.Random;

public class Secret {
    private final String secretText;
    private final String keeperName;
    private final Secret previous;
    private Secret next;
    private boolean isShared = false;

    public Secret(String keeperName, String secretText) {
        this.keeperName = keeperName;
        this.secretText = secretText;
        this.previous = null;
        this.next = null;
    }

    public Secret(Secret original, String newKeeperName) {
        if (original.isShared) {
            throw new IllegalStateException("Секрет уже был передан другому человеку!");
        }
        original.isShared = true;

        System.out.println(original.keeperName + " сказал что " + original.secretText);

        this.keeperName = newKeeperName;
        this.previous = original;
        original.next = this; // теперь original знает, кому рассказал

        // Генерация искажённого текста
        String originalText = original.secretText;
        int n = (int) Math.floor(originalText.length() * 0.1);
        Random rand = new Random();
        int x = (n >= 0) ? rand.nextInt(n + 1) : 0;

        StringBuilder newText = new StringBuilder(originalText);
        for (int i = 0; i < x; i++) {
            int pos = rand.nextInt(newText.length() + 1);
            char randomChar = (char) (rand.nextInt(95) + 32); // печатные ASCII: ' ' (32) до '~' (126)
            newText.insert(pos, randomChar);
        }
        this.secretText = newText.toString();
        this.next = null;
    }

    @Override
    public String toString() {
        return keeperName + ": это секрет!";
    }

    // Вспомогательный метод: найти корень цепочки (первого хранителя)
    private Secret getRoot() {
        Secret current = this;
        while (current.previous != null) {
            current = current.previous;
        }
        return current;
    }


    // Каким по счёту был текущий хранитель (начиная с 1)
    public int getKeeperOrder() {
        Secret current = this;
        int order = 1;
        while (current.previous != null) {
            order++;
            current = current.previous;
        }
        return order;
    }

    // Сколько человек узнали секрет ПОСЛЕ текущего
    public int getFollowersCount() {
        int count = 0;
        Secret current = this.next;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Получить имя N-го человека относительно текущего
    // N > 0 — следующие, N < 0 — предыдущие
    public String getNthKeeperName(int n) {
        if (n == 0) {
            return this.keeperName;
        }

        Secret current = this;
        if (n > 0) {
            for (int i = 0; i < n; i++) {
                if (current.next == null) {
                    throw new IndexOutOfBoundsException("Нет " + n + "-го следующего хранителя.");
                }
                current = current.next;
            }
        } else {
            for (int i = 0; i < -n; i++) {
                if (current.previous == null) {
                    throw new IndexOutOfBoundsException("Нет " + (-n) + "-го предыдущего хранителя.");
                }
                current = current.previous;
            }
        }
        return current.keeperName;
    }

    // Разница в количестве символов текста с N-ым хранителем
    public int getTextLengthDifference(int n) {
        String otherText;
        if (n == 0) {
            return 0;
        } else if (n > 0) {
            Secret current = this;
            for (int i = 0; i < n; i++) {
                if (current.next == null) {
                    throw new IndexOutOfBoundsException("Нет " + n + "-го следующего хранителя.");
                }
                current = current.next;
            }
            otherText = current.secretText;
        } else {
            Secret current = this;
            for (int i = 0; i < -n; i++) {
                if (current.previous == null) {
                    throw new IndexOutOfBoundsException("Нет " + (-n) + "-го предыдущего хранителя.");
                }
                current = current.previous;
            }
            otherText = current.secretText;
        }
        return this.secretText.length() - otherText.length();
    }
}