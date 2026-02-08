package camp.nextstep.edu.baseball.domain;

import java.util.ArrayList;
import java.util.List;

public class GuessNumbers {
    private final List<Integer> numbers;

    private GuessNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static GuessNumbers from(String input) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            numbers.add(Character.getNumericValue(input.charAt(i)));
        }
        return new GuessNumbers(numbers);
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }
}
