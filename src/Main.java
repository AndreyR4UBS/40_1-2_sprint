//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //ToDo добавить Еду (так же как Игрушки)
        //ToDo хранить коллекцию еды в ArrayList'е

        //Pet pet = new Pet("Барсик");
        //System.out.println("Имя " + pet.name);
        //System.out.println("Голод " + pet.hunger);

        //pet.printStatus();
        //pet.say("Мурррр!");

//        pet.feed();
//        pet.printStatus();
//
//        pet.feed(50);
//        pet.printStatus();
//
//        pet.play();
//        pet.printStatus();

        Toy ball = new Toy("Мячик", 20);
        Toy mouse = new Toy("Мышка", 50);

        int[] arr = {1, 2, 4, 6, 10};
        Toy[] toys = {ball, mouse, new Toy("Носок", 5)};

        Pet bobik = new Pet("Бобик", toys);

        bobik.play(2);
        bobik.printStatus();

        bobik.play(10);

        bobik.play(-7);

        bobik.play(0);
        //pet.play(ball);
        //pet.printStatus();

    }
}