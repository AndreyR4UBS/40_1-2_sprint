public class Pet {
    //данные - параметры объекта - поля класса
    String name;
    int hunger; // 0 - сытый, 100 - голодный
    int energy; // от 0 до 100
    int happiness; // от 0 до 100
    Toy[] toys;


    //конструкторы - способ создания объекта
    Pet(String name, Toy[] toys) {
        this.name = name;
        this.hunger = 50;
        energy = 50;
        happiness = 50;
        this.toys = toys;
    }

    //действия - поведение объекта - методы
    void say(String sound) {
        System.out.println(name + " говорит " + sound);
    }

    void feed() {
        feed(30);
        /* hunger -= 30;
        if (hunger < 0) hunger = 0;

        happiness += 10;
        if (happiness > 100) happiness = 100;

        energy += 5;
        if (energy > 100) {
            energy = 100;
        }

        System.out.println("Питомец " + name + " поел"); */
    }

    void feed(int foodEffect) {
        hunger -= foodEffect;
        if (hunger < 0) hunger = 0;

        happiness += 10;
        if (happiness > 100) happiness = 100;

        energy += 5;
        if (energy > 100) {
            energy = 100;
        }

        System.out.println("Питомец " + name + " поел");
    }

    void play() {
        //ToDo добавить проверки и избавиться от повторения кода
        happiness += 30;
        hunger +=20;
        energy -=30;

        System.out.println("Питомец " + name + " поиграл");
    }

    void play(Toy toy) {
        //ToDo добавить проверки
        happiness += toy.toyEffect;
        hunger +=20;
        energy -=30;

        System.out.println("Питомец " + name + " поиграл c " + toy.name);
    }

    void play(int toyIndex) {
        //ToDo добавить проверки
        if (toyIndex >= 0 && toyIndex < toys.length) {
            happiness += toys[toyIndex].toyEffect;
            hunger += 20;
            energy -= 30;

            System.out.println("Питомец " + name + " поиграл c " + toys[toyIndex].name);
        } else {
            System.out.println("Нет такой игрушки!!!");
        }
    }

    //ToDo добавить методы для отдыха кота

    void printStatus() {
        System.out.println("---- Статус ----");
        System.out.println("Питомец " + name);
        System.out.println("Голод " + hunger);
        System.out.println("Счастье " + happiness);
        System.out.println("Энергия " + energy);
        System.out.println();
    }

}
