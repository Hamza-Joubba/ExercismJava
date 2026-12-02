class NeedForSpeed {

    private int speed;
    private int batteryDrain;
    private int driven;
    private int counter = 0;
    private int battery = 100;

    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public int getSpeed(){
        return this.speed;
    };

    public int getDriven(){
        return this.driven;
    }

    public boolean batteryDrained() {
        if(this.battery <= 0 || this.battery < this.batteryDrain){
            System.out.println("battery Drained");
            return true;
        }
        return false;
    }

    public int distanceDriven() {
        return this.driven;
    }

    public void drive() {
        this.battery = this.battery - this.batteryDrain;
            if(this.speed > 0 && this.battery >= 0 ){
            this.driven = this.driven + this.speed ;
            System.out.println("driven :> " + this.driven);
        }
    }

    public static NeedForSpeed nitro() {
        NeedForSpeed nfs = new NeedForSpeed(50, 4);
        System.out.println(nfs.speed);
        return nfs;
    }
}

class RaceTrack {
    private int distance = 800;
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        int c = this.distance/car.getSpeed();
        System.out.println("c :> " + c);
        for(int i=0 ; i < c ; i++){
            car.drive();
        }
        System.out.println("car.batteryDrained() :> " + car.batteryDrained());
        if(this.distance == car.getDriven()){
            return true;
        }
        if(car.batteryDrained()){
            return false;
        }
        else{
            return true;
        }
    }
}
