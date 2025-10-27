//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        var dogs = 8.0;
        var cats = 3.6;
        var paper = 763789;
        System.out.println("dogs - " + dogs);
        System.out.println("cats - " + cats);
        System.out.println("paper - " + paper);

        dogs = dogs + 4;
        System.out.println("dogs - " + dogs);
        cats = cats + 4;
        System.out.println("cats - " + cats);
        paper = paper +4;
        System.out.println("paper - " + paper);

        dogs = dogs - 3.5;
        cats = cats - 1.6;
        paper = paper - 7639;
        System.out.println("dogs - " + dogs);
        System.out.println("cats - " + cats);
        System.out.println("paper - " + paper);

        var friend = 19;
        System.out.println("friend - " + friend);
        friend = friend + 2;
        System.out.println("friends - " + friend);
        friend = friend / 7;
        System.out.println("friends - " + friend);

        var frog = 3.5;
        System.out.println("frog - " + frog);
        frog = frog * 10;
        System.out.println("frog - " + frog);
        frog = frog / 3.5;
        System.out.println("frog - " + frog);

        var boxerWeight1 = 78.2;
        var boxerWeight2 = 82.7;
        var bothBoxersWeight = boxerWeight1 + boxerWeight2;
        System.out.println("Вес обоих боксёров = " + bothBoxersWeight);
        var differenceBoxerWeight = boxerWeight1 -  boxerWeight2;
        System.out.println("Разница в весе боксеров = " + differenceBoxerWeight);

        var remainsBoxerWeight = boxerWeight2 % boxerWeight1;
        System.out.println("Разница в весе с остатком = " + remainsBoxerWeight);

        var timeForWork = 640;
        var workTimePerEmployee = 8;
        var numberOfEmployees = timeForWork / workTimePerEmployee;
        System.out.println("Всего сотрудников в компании = " + numberOfEmployees);
        var addEmployees = 94;
        numberOfEmployees = numberOfEmployees + addEmployees;
        var needWorkTimePerEmployee = timeForWork / (numberOfEmployees);
        System.out.println("Если в компании работает " + numberOfEmployees + " человек, то всего " + needWorkTimePerEmployee +" часов работы может быть поделено между сотрудниками");

        }
    }
