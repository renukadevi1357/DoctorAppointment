import java.util.Scanner;

public class Main{
    public static void main(String args[]){
        PatientInterface patient1= new Patient();
        PatientInterface patient2=new Patient();
//input for patient1
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter symptoms for Patient1:");
       String sym =sc.nextLine();
       System.out.println("Enter doctorType for Patient1 ");
       String docttype=sc.nextLine();

       patient1.setSymptoms(sym);
       patient1.setDoctorType(docttype);
//input for patient 2
        System.out.println("Enter symptoms for Patient2:");
        String sym1 =sc.nextLine();
        System.out.println("Enter doctorType for Patient2");
        String docttype1=sc.nextLine();

        patient2.setSymptoms(sym1);
        patient2.setDoctorType(docttype1);

        if(patient1.getDoctorType().equals("General")){
            DoctorInterface gd=new GeneralDoctor(123,200);
            gd.setPatient(patient1);
            patient1.setGd(gd);
            gd.bookAppointment();
        }
        else{
            DoctorInterface sd=new SpecialDoctor(345,500);
            sd.setPatient(patient1);
            patient1.setSd(sd);
            sd.bookAppointment();


        }
        if(patient2.getDoctorType().equals("General")){
            DoctorInterface gd=new GeneralDoctor(123,200);
            gd.setPatient(patient2);
            patient2.setGd(gd);
            gd.bookAppointment();
        }
        else{
            DoctorInterface sd=new SpecialDoctor(345,500);
            sd.setPatient(patient2);
            patient2.setSd(sd);
            sd.bookAppointment();
        }


    }
}