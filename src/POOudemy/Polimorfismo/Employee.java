package POOudemy.Polimorfismo;

public class Employee {

    private String name;
    private Integer hours;
    private Double value;

    public Employee(){

    }

    public Employee(String name, Integer hours, Double value) {
        this.name = name;
        this.hours = hours;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getHours() {
        return hours;
    }

    public void setHours(Integer hours) {
        this.hours = hours;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }
    public double payment(){
        return hours * value;
    }
}
