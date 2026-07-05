package StudentMgmtSystem.student_module.entity;

public class InternationalStudent extends Student {
    private String countryOfOrigin;

    public InternationalStudent(String name, int age, double marks, String countryOfOrigin) {
        super(name, age, marks); // Calls the parent constructor
        this.countryOfOrigin = countryOfOrigin;
    }

    public String getCountryOfOrigin() { return countryOfOrigin; }
    public void setCountryOfOrigin(String countryOfOrigin) { this.countryOfOrigin = countryOfOrigin; }

    // Demonstrating Polymorphism (Method Overriding)
    @Override
    public String toString() {
        return "InternationalStudent [" + super.toString() + ", Country=" + countryOfOrigin + "]";
    }
}