package Model;

public class Customer {
    private int cusId;
    private String name;

    public Customer(int cusId, String name) {
        this.cusId = cusId;
        this.name = name;
    }

    public int getCusId() {
        return cusId;
    }

    public String getName() {
        return name;
    }
}
