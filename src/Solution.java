import java.util.Scanner;
import java.util.*;
class Doctor {
    private int doctorId;
    private String type;
    private int deptNo;
    private double fee;

    public Doctor(int doctorId, String type, int deptNo, double fee) {
        this.doctorId = doctorId;
        this.type = type;
        this.deptNo = deptNo;
        this.fee = fee;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(int deptNo) {
        this.deptNo = deptNo;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    
    
}

public class Solution {
    public static Doctor getDoctorWithMaxFee(Doctor[] doctors) {
        if (doctors == null || doctors.length == 0) {
            return null;
        }

        Doctor maxFeeDoctor = doctors[0];
        for (int i = 1; i < doctors.length; i++) {
            if (doctors[i].getFee() > maxFeeDoctor.getFee()) {
                maxFeeDoctor = doctors[i];
            }
        }

        return maxFeeDoctor;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine(); // consume the newline character


        Doctor[] doctors = new Doctor[n];

        for (int i = 0; i < n; i++) {
            int doctorId = scanner.nextInt();
            scanner.nextLine(); // consume the newline character
            String type = scanner.nextLine();
            int deptNo = scanner.nextInt();
            double fee = scanner.nextDouble();
            scanner.nextLine(); // consume the newline character

            doctors[i] = new Doctor(doctorId, type, deptNo, fee);
        }

        Doctor maxFeeDoctor = getDoctorWithMaxFee(doctors);

        if (maxFeeDoctor != null) {
            System.out.println("Id: "+maxFeeDoctor.getDoctorId());
            System.out.println("Type: "+maxFeeDoctor.getType());
            System.out.println("DeptNo: "+maxFeeDoctor.getDeptNo());
            System.out.println("Fee: "+maxFeeDoctor.getFee());
            
        }

        scanner.close();
    }
}
