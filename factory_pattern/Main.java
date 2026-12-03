interface Logistics {
    void send();
}

class Road implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by road logic");
    }
}

class Air implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by air logic");
    }
}

class Train implements Logistics {
    @Override
    public void send() {
        System.out.println("Sending by train logic");
    }
}

class LogisticFactory {
    public static Logistics getLogistics(String mode) {
        if(mode == "road") {
            return new Road();
        } else if(mode == "Air") {
            return new Air();
        }
        else return new Train();

    }
}

class LogisticsService {
    public void main (String mode) {
        Logistics logistics = LogisticFactory.getLogistics(mode);
        logistics.send();
    }
}

public class Main {
    public static void main(String[] args) {
        
    }
}