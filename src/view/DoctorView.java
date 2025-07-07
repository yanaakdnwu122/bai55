
package view;


public class DoctorView {
    private String data;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
    public void displayDoctorTable(String data){
        System.out.println("---------------Result-------------");
        System.out.printf("%-5s %-8s %-15s %-15s\n", "Code", "Name", "Specialization", "Availability");
        System.out.println(data);
    }
}
