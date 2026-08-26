import org.w3c.dom.ls.LSOutput;

void main() {
    //Знакомство
    Scanner console = new Scanner(System.in);
    System.out.print("Введите имя: ");
    String name = console.nextLine();
    System.out.print("Введите свой возраст: ");
    int age = console.nextInt();
    System.out.println("Добро пожаловать в Java! " + name + ", которому " + age + " годиков");

    //Чек в магазине
    if(age > 18){
        System.out.print("Поторгуем?(y/n): ");
        console.nextLine();
        String answer = console.nextLine();
        String totalPrice = "Итого: ";
        int result = 0;
        while(answer.equals("y") || answer.equals("Y")){
            System.out.print("Какой товар собрались приобрести?: ");
            String product = console.nextLine();
            System.out.print("Сколько готовы отдать за одну штуку?: ");
            int price = console.nextInt();
            System.out.print("Сколько штук завернуть?: ");
            int count = console.nextInt();
            totalPrice += product + " - " + count + " шт, по " + price + " бачинских. ";
            result += price * count;
            System.out.println(totalPrice + "С Вас " + result + " бачинских, дорогой покупатель " + name + "!" );
            System.out.print("Что-то еще брать будем?(y/n): ");
            console.nextLine();
            answer = console.nextLine();
        }
    }

    //Анкета персонажа
    System.out.println("Сыграем в игру! Нужно создать персонажа...");
    System.out.print("Персонажем какого уровня будешь?: ");
    int level = console.nextInt();
    System.out.print("Придумай имя своему герою: ");
    console.nextLine();
    String nick = console.nextLine();
    System.out.print("Сколько очков жизни у него будет?: ");
    int hp = console.nextInt();
    System.out.print("Каким классом будешь отыгрывать?: ");
    console.nextLine();
    String heroClass = console.nextLine();
    System.out.println("Ты " + heroClass + " по имени " + nick + ", у тебя " + level + " уровень и " + hp + " очков здоровья!");
    System.out.println("Ты сидишь в таверне после очередного задания, пьешь пиво в компании парочки таких же героев, как вдруг...");
}
