public abstract class Doctor implements DoctorInterface{
    private int appointmentId;
    private int consulFee;
    private PatientInterface patient;


    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public int getConsulFee() {
        return consulFee;
    }

    public void setConsulFee(int consulFee) {
        this.consulFee = consulFee;
    }


    public void bookAppointment(){
        System.out.println("Appointment Booked For:");
        System.out.println(this.patient.getSymptoms());
        System.out.println("PATIENT1");
        System.out.println("Consultation Fee:");
        System.out.println(this.consulFee);
        System.out.println("AppointmentId:");
        System.out.println(this.appointmentId);

    }

    public PatientInterface getPatient() {
        return patient;
    }

    public void setPatient(PatientInterface patient) {
        this.patient = patient;
    }
}
