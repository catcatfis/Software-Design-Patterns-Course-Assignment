package f;
public class PoliceCarAdapter extends CarController {
    private PoliceSound policeSound;
    private PoliceLamp policeLamp;
    
    public PoliceCarAdapter() {
        policeSound = new PoliceSound();
        policeLamp = new PoliceLamp();
    }
    
    @Override
    public void move() {
        System.out.println("玩具汽车移动中...");
    }
    
    @Override
    public void phonate() {
        policeSound.alarmSound();
    }
    
    @Override
    public void twinkle() {
        policeLamp.alarmLamp();
    }
}
