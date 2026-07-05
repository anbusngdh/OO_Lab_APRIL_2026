package WEEk10;

public class Payment {

    private int paymentid;
    private String paymentdesc;
    private String paymentdate;

    //reference variable --> Payment --> Student
    private Student student;

    public Payment() {
    }

    public Payment(int paymentid, String paymentdesc, String paymentdate) {
        this.paymentid = paymentid;
        this.paymentdesc = paymentdesc;
        this.paymentdate = paymentdate;
    }

    public int getPaymentid() {
        return paymentid;
    }

    public void setPaymentid(int paymentid) {
        this.paymentid = paymentid;
    }

    public String getPaymentdesc() {
        return paymentdesc;
    }

    public void setPaymentdesc(String paymentdesc) {
        this.paymentdesc = paymentdesc;
    }

    public String getPaymentdate() {
        return paymentdate;
    }

    public void setPaymentdate(String paymentdate) {
        this.paymentdate = paymentdate;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "paymentid=" + paymentid +
                ", paymentdesc='" + paymentdesc + '\'' +
                ", paymentdate='" + paymentdate + '\'' +
                '}';
    }
}
