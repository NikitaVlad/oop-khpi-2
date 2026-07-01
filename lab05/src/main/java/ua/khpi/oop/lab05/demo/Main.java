package ua.khpi.oop.lab05.demo;
import ua.khpi.oop.lab05.model.*;
import org.openjdk.jol.info.ClassLayout;

public class Main {
    public static void main(String[] args){
        SportsEquipment sEquipment = new SportsEquipment("A-2");
        BallEquipment bEquipment = new BallEquipment("B-25", 20, 0.9);
        CompetitionBall cBall = new CompetitionBall("C-4", 22, 1, 500);
        TrainingBall tBall = new TrainingBall("D-102", 24, 1.1, "rubber");
        SmartTrainingBall sTBall = new SmartTrainingBall("E-51", 25, 1, "rubber", 12.5);

        System.out.println(sEquipment.description());
        System.out.println(bEquipment.description());
        System.out.println(cBall.description());
        System.out.println(tBall.description());
        System.out.println(sTBall.description());

        System.out.println(
                ClassLayout.parseInstance(sTBall).toPrintable()
        );
    }
}
