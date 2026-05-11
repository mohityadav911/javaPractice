class Learner {
    private String name;
    private int id;
    private String cityname;

    //setter
    void setId(int id) {
        this.id = id;
    }
    void setName(String name) {
        this.name = name;
    }
    void setCity(String city) {
        this.cityname = city;
    }

    //getter
    int getId() {
        return id;
    }
    String getName() {
        return name;
    }
    String getCity() {
        return cityname;
    }
}

public class encap {
    public static void main(String[] args) {
        Learner learner = new Learner();

        learner.setCity("pune");
        learner.setName("mohit");
        learner.setId(240519);

        System.out.println(learner.getId());
        System.out.println(learner.getName());
        System.out.println(learner.getCity());
    }
}
