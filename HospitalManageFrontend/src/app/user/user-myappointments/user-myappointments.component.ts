import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { UserServiceService } from 'src/app/service/user-service.service';
import { ToastController } from '@ionic/angular';
@Component({
  selector: 'app-user-myappointments',
  templateUrl: './user-myappointments.component.html',
  styleUrls: ['./user-myappointments.component.scss'],
})
export class UserMyappointmentsComponent implements OnInit {
  appointments: any[] = [];
  doctorStatus: any;

  constructor(private http: HttpClient, private userService: UserServiceService, private toastController: ToastController,) { }

  ngOnInit() {
    this.fetchAppointments();
  }

  fetchAppointments() {
    const patientId = localStorage.getItem('patient_id');
      this.userService.fetchappointment(patientId).subscribe((response: any) =>{
        this.appointments = response.response.data.reverse()
        const doctor = this.appointments[0].doctor_id
        this.getDoctorDetails(doctor)
      })
    }

    cancelAppointment(id: any){
      this.userService.cancelappointment(id).subscribe((response: any)=> {
        this.presentToast(response.message, 'success');
        this.fetchAppointments();
      })
    }

    async presentToast(message: string, color: string) {
      const toast = await this.toastController.create({
        message: message,
        duration: 2000,
        color: color,
        position: 'top'
      });
      toast.present();
    }

    getDoctorDetails(id: any) {
      this.userService.getDoctor(id).subscribe((response: any) =>{
        this.doctorStatus = response.response.active_status
      })
  }

  doRefresh(event: any) {
    this.fetchAppointments();
    setTimeout(() => {
      event.target.complete(); 
    }, 2000);
  }
  }