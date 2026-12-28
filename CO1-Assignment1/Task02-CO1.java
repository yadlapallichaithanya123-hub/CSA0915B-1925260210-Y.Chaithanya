import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Q2_DataTypesAndArrays {
    enum PaymentStatus { UNPAID, PAID, PARTIALLY_PAID }

    public static void main(String[] args) {
        String patientId = "P001";
        int age = 68;
        LocalDateTime appointment = LocalDateTime.of(2026, 12, 29, 9, 30);
        long tokenNumber = 1001L;
        BigDecimal consultationFee = new BigDecimal("250.00");
        PaymentStatus paymentStatus = PaymentStatus.UNPAID;

        String[] doctors = {"D01", "D02", "D03"};
        String[][] slots = {
            {"09:00", "09:30", "10:00"},
            {"09:00", "10:00"},
            {"11:00", "11:30", "12:00", "12:30"}
        };

        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Appointment: " + appointment);
        System.out.println("Token: " + tokenNumber);
        System.out.println("Fee: Rs. " + consultationFee);
        System.out.println("Payment: " + paymentStatus);

        for (int i = 0; i < doctors.length; i++) {
            System.out.print(doctors[i] + " slots: ");
            for (String slot : slots[i]) System.out.print(slot + " ");
            System.out.println();
        }

        if (patientId.isBlank() || age < 0 || consultationFee.signum() < 0) {
            System.out.println("Invalid patient data");
        } else {
            System.out.println("Data validation successful");
        }
    }
}
