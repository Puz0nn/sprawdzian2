import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wpisz nazwę swojej klasy");
        String name = scanner.nextLine();
        System.out.println("Podaj poziom klasy (np. 2, bo 2BT)");
        int level = scanner.nextInt();
        System.out.println("Witaj " + name + ". Za " + (5 - level) + " lata będę pisał maturę !");
//        Na branchu o nazwie 'excercises' w następnej linii wydrukuj co chcesz robić po zakończeniu szkoły średniej
//        Wydrukuj informację jak poza środowiskiem IntelIJ skompilować i uruchomić program Java.
//        Wydrukuj informację jakich skrótów użyjesz do sformatowania kodu oraz utworzenia obiektu.

//        Po zakończeniu działań w klasie Main i Info dołącz brancha 'excercises' do 'master' i zaktualizuj GitHuba
        System.out.println(" Po zakończeniu szkoły średniej chcialbym pracować jako programista.");
        System.out.println(" Można to zrobić za pomocą terminala lub wiersza poleceń.");
        System.out.println("ctrl + alt + L , alt + insert");
        System.out.println("skonczone");

    }

}
