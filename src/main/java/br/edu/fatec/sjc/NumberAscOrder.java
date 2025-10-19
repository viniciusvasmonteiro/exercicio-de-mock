package br.edu.fatec.sjc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NumberAscOrder {
    private final CustomStack<Integer> numbers;

    public NumberAscOrder(CustomStack<Integer> numbers){
        if (numbers.isEmpty()) {
            throw new NullPointerException("Lista não pode ser nula");
        }
        this.numbers = numbers;
    }

    public List<Integer> sort() throws StackEmptyException, StackFullException{
        if (numbers.isEmpty()) {
            return new ArrayList<>();
        }

        List<Integer> temp = new ArrayList<>();

        while (!numbers.isEmpty()) {
            temp.add(numbers.pop());
        }
        
        Collections.sort(temp);

        for(Integer num : temp){
            numbers.push(num);
        }

        return temp;
    }
}
