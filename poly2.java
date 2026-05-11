class animal {
    public void eats() {
        System.out.println("animal eats");
    }
    public void runnig() {
        System.out.println("animal is running");
    }
}

class tiger extends animal {
    public void eats() {
        System.out.println("tiger hunts and eats");
    }
    public void runnig() {
        System.out.println("tiger is running for hunt");
    }
}

class monkey extends animal {
    public void eats() {
        System.out.println("monkey steals and eats");
    }
    public void runnig() {
        System.out.println("monkey is running after stealing food");
    }
}

class forest {
    public void permit(animal a) {
        a.eats();
        a.runnig();
    }
}


public class poly2 {
    public static void main(String[] args) {
        tiger t = new tiger();
        monkey m = new monkey();

        forest f = new forest();
        f.permit(t);
        f.permit(m);
    }
}
