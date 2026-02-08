package camp.nextstep.edu.baseball.domain;

public class InputValidator {
    private static final int GUESS_LENGTH = 3;
    private static final String ERROR_MESSAGE = "[ERROR] 잘못된 입력입니다.";

    public void validateGuess(String input) {
        validateNotNullOrEmpty(input);
        validateLength(input);
        validateDigitsOnly(input);
        validateNoZero(input);
        validateNoDuplicate(input);
    }

    public void validateRestart(String input) {
        validateNotNullOrEmpty(input);
        if (!"1".equals(input) && !"2".equals(input)) {
            throw error();
        }
    }

    private void validateNotNullOrEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw error();
        }
    }

    private void validateLength(String input) {
        if (input.length() != GUESS_LENGTH) {
            throw error();
        }
    }

    private void validateDigitsOnly(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isDigit(input.charAt(i))) {
                throw error();
            }
        }
    }

    private void validateNoZero(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '0') {
                throw error();
            }
        }
    }

    private void validateNoDuplicate(String input) {
        boolean[] used = new boolean[10];
        for (int i = 0; i < input.length(); i++) {
            int number = Character.getNumericValue(input.charAt(i));
            if (used[number]) {
                throw error();
            }
            used[number] = true;
        }
    }

    private IllegalArgumentException error() {
        return new IllegalArgumentException(ERROR_MESSAGE);
    }
}
