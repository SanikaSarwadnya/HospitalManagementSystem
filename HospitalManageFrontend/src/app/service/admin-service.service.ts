import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AdminServiceService {
  private admin = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1';
  private sendOtpUrl = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/doctor/sendEmail';
  private resetpassword = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/doctor/changeDoctorPassword';
  private updateDoctorUrl = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/doctor/updateDoctor';
  private appointments = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/appointment';
  private notification = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/appointmentNotification';
  private doctorStatus = 'https://hospitalappointment-ake2fqb6g0dfbjhr.westus-01.azurewebsites.net/HospitalAppointment/v1/doctor/changeStatus'

  constructor(private http: HttpClient) { }

  adminLogin(credentials: { doctor_mobile: string; doctor_password: string }): Observable<any> {
    return this.http.post(`${this.admin}/doctor/loginDoctor`, credentials);
  }

  getDoctor(id: any) {
    return this.http.get(`${this.admin}/doctor/getByDoctorId/${id}`);
  }

  sendEmail(mailTo: string): Observable<any> {
    const headers = new HttpHeaders({ 'Content-Type': 'application/json' });
    const body = { mailTo };

    return this.http.post<any>(this.sendOtpUrl, body, { headers });
  }

  resetDoctorPassword(email: string, newPassword: string) {
    const body = {
      doctor_email: email,
      doctor_password: newPassword
    };
    return this.http.post<any>(`${this.resetpassword}`, body);
  }

  getAppointmentsByDate(date: string) {
    return this.http.get(`${this.admin}/appointment/getAppointmentByDate/${date}`);
  }

  completeAppointmentById(id: any){
    return this.http.get(`${this.admin}/appointment/completeAppointment/${id}`);
  }

  updateDoctorProfile(formData: FormData): Observable<any> {
    return this.http.post<any>(this.doctorStatus, formData);
  }

  getAppointmentsByDateAndDoctor(date: any, doctorId: any): Observable<any> {
    return this.http.get<any>(`${this.appointments}/${date}/getAppointmentByDate/${doctorId}`);
  }

  getAllAppointmentNotifications(): Observable<any> {
    return this.http.get<any>(`${this.notification}/getAllAppointmentNotification`)
  }

  getAdminBellNotification(id: any){
    return this.http.get<any>(`${this.notification}/getAppointmentNotificationByDoctorId/${id}`)
  }

  markNotificationAsRead(notificationId: number, patientId: number): Observable<any> {
    return this.http.get(`${this.admin}/appointmentNotification/${notificationId}/viewNotification/${patientId}`);
  }

  deleteAllNotifications(): Observable<any> {
    return this.http.delete(`${this.admin}/appointmentNotification/deleteAllNotification`);
  }

  deleteNotification(id: any): Observable<any> {
    return this.http.delete(`${this.admin}/appointmentNotification/deleteAppointmentNotificationById/${id}`);
  }
  

  updateDoctor(formData: FormData): Observable<any> {
    return this.http.post<any>(this.updateDoctorUrl, formData);
  }
  getAllCounterBooking(): Observable<any> {
    return this.http.get(`${this.appointments}/getAllCounterAppointments`);
  }

  getAllPatients(): Observable<any> {
    return this.http.get(`${this.admin}/patient/getAllPatients`);
  }

  getByMobile(mobile: any) {
    return this.http.get(`${this.admin}/doctor/sendOtpOnMobile/${mobile}`);
  }

  sendWhatsApp(email: any, matchotp: string): Observable<any> {
    const body = new URLSearchParams();
    body.set('mobile', email);
   
    const message = `This is your OTP ${matchotp} for forgot password`;
    body.set('message', message);

    const headers = new HttpHeaders({
      'Content-Type': 'application/x-www-form-urlencoded'
    });
    return this.http.post<any>(`${this.admin}/whatsapp/sendOTP`, body.toString(), { headers });
  }

  getAdminByMobile(mobile: any) {
    return this.http.get(`${this.admin}/doctor/getDoctorByMobile/${mobile}`);
  }

  uploadImages(files: File[]): Observable<any> {
    const formData: FormData = new FormData();

    files.forEach(file => {
      formData.append('sliderImages', file, file.name);
    });

    return this.http.post(`${this.admin}/sliderImage/saveSliderImage`, formData);
  }

  getBanners(): Observable<any> {
    return this.http.get(`${this.admin}/sliderImage/getAllSliderImages`);
  }

  deleteBanner(id: number): Observable<any> {
    return this.http.delete(`${this.admin}/sliderImage/deleteImage/${id}`);
  }
}
