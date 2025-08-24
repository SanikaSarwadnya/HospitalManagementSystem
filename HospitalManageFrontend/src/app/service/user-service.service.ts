import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders  } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class UserServiceService {
  private register = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/patient/saveOrUpdatePatient';
  private user = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1'
  private email = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/patient/sendEmail';
  private changePasswordUrl = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/patient/changePassword';
  private bookappointment = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/appointment';
  private searchByName='https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/patient/getByName'
  constructor(private http: HttpClient) { }

  UserRegister(formData: FormData): Observable<any> {
    return this.http.post<any>(this.register, formData);
  }

  userLogin(credentials: { patient_mobile: string; patient_password: string }): Observable<any> {
    const url = `${this.user}/patient/login`;
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    return this.http.post(url, credentials, { headers });
  }

  getUserById(id: any) {
    return this.http.get(`${this.user}/patient/getByPatientId/${id}`);
  }  

  getAllDoctors() {
    return this.http.get(`${this.user}/doctor/getAllDoctors`);
  }

  getDoctor(id: any) {
    return this.http.get(`${this.user}/doctor/getByDoctorId/${id}`);
  }

  sendEmail(mailTo: string): Observable<any> {
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    const body = { mailTo };

    return this.http.post<any>(this.email, body, { headers });
  }

  changePassword(patient_email: string, patient_password: string): Observable<any> {
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    const body = { patient_email, patient_password };

    return this.http.post<any>(this.changePasswordUrl, body, { headers });
  }

  saveOrUpdateAppointment(appointmentData: any): Observable<any> {
    return this.http.post(`${this.bookappointment}/saveOrUpdateAppointment`, appointmentData);
  }

  // getByName() {
  //   return this.http.get(`${this.searchByName}/getByName/${name}`);
  // }
  getByName(name: string) {
    return this.http.get(`${this.searchByName}/${name}`);
  }

  fetchappointment(id: any) {
    return this.http.get(`${this.user}/appointment/getAppointmentByPatientId/${id}`);
  }

  cancelappointment(id: any){
    return this.http.delete(`${this.bookappointment}/deleteAppointment/${id}`);
  }

  getAllPatient() {
    return this.http.get(`${this.user}/patient/getAllPatients`);
  }

  getAllAppointments() {
    return this.http.get(`${this.user}/appointment/getAllAppointments`);
  }

  getByMobile(mobile: any) {
    return this.http.get(`${this.user}/patient/sendOtpOnMobile/${mobile}`);
  }

  sendWhatsApp(email: any, matchotp: string): Observable<any> {
    const body = new URLSearchParams();
    body.set('mobile', email);
   
    const message = `This is your OTP ${matchotp} for forgot password`;
    body.set('message', message);

    const headers = new HttpHeaders({
      'Content-Type': 'application/x-www-form-urlencoded'
    });
    return this.http.post<any>(`${this.user}/whatsapp/sendOTP`, body.toString(), { headers });
  }

  getPatientByMobile(mobile: any) {
    return this.http.get(`${this.user}/patient/getByPatientMobile/${mobile}`);
  }

  sendWhatsAppForAppointment(patientMobile: any, message: any): Observable<any> {
    const body = new URLSearchParams();
    body.set('mobile', patientMobile);
    body.set('message', message);
        
    const headers = new HttpHeaders({
      'Content-Type': 'application/x-www-form-urlencoded'
    });
    return this.http.post<any>(`${this.user}/whatsapp/sendOTP`, body.toString(), { headers });
  }
}
