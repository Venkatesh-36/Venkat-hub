package HospitalManagementSystem;
public class Bill {
    String patientId;
    double treatmentCost;
    double medicineCost;
    double additionalCharge;
    double total;
    Bill(String patientId,double treatmentCost,double medicineCost,double additionalCharge){
        this.patientId = patientId;
        this.treatmentCost = treatmentCost;
        this.medicineCost = medicineCost;
        this.additionalCharge = additionalCharge;
        calculate();
    }
    public String displayBill(){
        return "Patient ID          : "+patientId+"\n"+
               "Treatment Cost      : "+treatmentCost+"\n"+
               "Medicine Cost       : "+medicineCost+"\n"+
               "Additional Charge   : "+additionalCharge+"\n"+
               "Total               : "+total;
    }
    public void calculate(){
        total = treatmentCost+medicineCost+additionalCharge;
    }
}