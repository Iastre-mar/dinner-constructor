package ru.practicum.dinner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class DinnerConstructor {

    HashMap<String, ArrayList<String>> dinnersByType = new HashMap<>(); // хранилище блюд: ключ — тип блюда (например, "Суп"), значение — список названий блюд этого типа
    Random random = new Random(); //этот вспомогательный класс поможет сделать произвольные сочетания блюд

    //в этом методе мы добавляем компонент в подборку
    public void addNewDish(String dishType, String dishName) {
        ArrayList<String> dishesForType; //переменая для списка блюд
        //здесь мы должны проверить, содержит ли наше хранилище такое блюдо
        if (checkType(dishType)) {
            //если мы уже работали с этим типом - используем существующий список
            dishesForType = dinnersByType.get(dishType);
        } else {
            dishesForType = new ArrayList<>();//для нового типа блюд создаём пустой список компонентов.
            //запоминаем новый список в хранилище
            dinnersByType.put(dishType, dishesForType);
        }
        //независимо от того, новый это список или существующий - добавим в него конкретное блюдо
        dishesForType.add(dishName);
    }

    //метод для генерирования вариантов комбинации блюд
    public ArrayList<ArrayList<String>> generateCombos(int comboNumber,
                                                       ArrayList<String> dishTypes
    ) {
        ArrayList<ArrayList<String>> combos = new ArrayList<>(); //пустой список для хранения получившихся комбинаций блюд
        for (int i = 1; i <= comboNumber; i++) {
            //одна комбинация блюд генерируется в отдельном методе
            ArrayList<String> combo = generateCombo(dishTypes);
            combos.add(combo);
        }
        return combos;
    }

    //метод для проверки дубликатов блюд
    public boolean checkType(String type) {
        //если хранилище уже содержит такое блюдо - вернём true
        return dinnersByType.containsKey(type);
    }

    //метод для генерирования одной комбинации блюд
    private ArrayList<String> generateCombo(ArrayList<String> dishTypes) {
        ArrayList<String> selectedDishes = new ArrayList<>();
        for (String dishType : dishTypes) {
            //достаём из хранилища варианты блюд по типу
            ArrayList<String> availableDishes = dinnersByType.get(dishType);
            //полцчим произвольное блюдо
            String selectedDish = getRandomDish(availableDishes);
            selectedDishes.add(selectedDish); //добавим блюдо в подборку комбинацию
        }
        return selectedDishes;
    }

    private String getRandomDish(ArrayList<String> availableDishes) {
        int numberOfDishesForType = availableDishes.size(); //получаем общее количество доступных блюд этого типа
        //генерируем случайное число от 0 до (кол-во блюд - 1), чтобы выбрать случайное блюдо
        int dishIndex = random.nextInt(numberOfDishesForType);
        //выберем произвольное блюдо по индексу
        return availableDishes.get(dishIndex);
    }

}
