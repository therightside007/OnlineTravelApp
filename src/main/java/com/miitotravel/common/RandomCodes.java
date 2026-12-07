package com.miitotravel.common;

import java.util.concurrent.ThreadLocalRandom;
import org.springframework.stereotype.Component;

/** Port of {@code src/services/utility.js}. */
@Component
public class RandomCodes {

    private static final String[] LETTERS = "abcdefghijklmnopqrstuvwxyz".split("");
    private static final String[] SYMBOLS = {"_", "!", "@"};

    public int randomInt(int min, int max) {
        if (min <= 0 || max <= 0) {
            return 0;
        }
        if (max < min || max == min) {
            return min;
        }
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public String randomCode(int min, int max, boolean hasSymbol) {
        int realMin = min > 0 ? min : 10;
        int realMax = max > 0 ? max : 15;
        if (max < min || max == min) {
            realMin = 10;
            realMax = 15;
        }
        int length = randomInt(realMin, realMax);
        StringBuilder code = new StringBuilder();
        for (int i = 1; i <= length; i++) {
            int current = hasSymbol ? randomInt(1, 3) : randomInt(1, 2);
            if (current == 3) {
                code.append(SYMBOLS[randomInt(1, 3) - 1]);
            } else if (current == 1) {
                String letter = LETTERS[randomInt(1, 26) - 1];
                int letterCase = randomInt(4, 5);
                code.append(letterCase == 5 ? letter : letter.toUpperCase());
            } else {
                code.append(randomInt(1, 10) - 1);
            }
        }
        return code.toString();
    }

    public boolean checkUserBalance(boolean overdraft, double credit, double overdraftAmount, double amount) {
        if (overdraft) {
            return credit + overdraftAmount >= amount;
        }
        return credit >= amount;
    }
}
