public interface DoctorInterface {
    public int getAppointmentId();
    public void setAppointmentId(int appointmentId);
    public int getConsulFee();
    public void setConsulFee(int consulFee);
    public void bookAppointment();
    public PatientInterface getPatient();
    public void setPatient(PatientInterface patient);
}
