import { Component, OnInit } from '@angular/core';
import { MenuController } from '@ionic/angular';
import { Router } from '@angular/router';
import { ToastController } from '@ionic/angular';

@Component({
  selector: 'app-side-menu',
  templateUrl: './side-menu.component.html',
  styleUrls: ['./side-menu.component.scss'],
})
export class SideMenuComponent implements OnInit {

  userRole: string | null = null;

  constructor(
    private menuController: MenuController,
    private router: Router,
    private toastController: ToastController
  ) { 
    this.initializeUserRole();
  }

  ngOnInit() {

  }

  private initializeUserRole() {
    this.userRole = localStorage.getItem('userRole'); 
  }

   updateUserRole() {
    this.userRole = localStorage.getItem('userRole'); 
  }

  NavigateToAdminProfile() {
    this.menuController.close();
    this.router.navigate(['/admin-profile']);
  }

  NavigateToAdminMyAppointment() {
    this.menuController.close();
    this.router.navigate(['/admin-myappointment']);
  }

  logout() {
    const DoctorId = localStorage.getItem("doctor_id");
    const PatientId = localStorage.getItem("patient_id");

    if (DoctorId) {
      localStorage.removeItem("doctor_id");
      localStorage.removeItem("userRole");
      this.router.navigate(['/login']);
      this.menuController.close();
      this.presentToast("Logout Successful", 'success');
    } else if (PatientId) {
      localStorage.removeItem("patient_id");
      localStorage.removeItem("userRole");
      this.router.navigate(['/login']);
      this.menuController.close();
      this.presentToast("Logout Successful", 'success');
    } else {
      this.presentToast("Error Logout", 'danger');
    }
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

  NavigateToAdminNotifications() {
    this.menuController.close();
    this.router.navigate(['/admin-notification']);
  }

  NavigateToAdminCounterBooking() {
    this.menuController.close();
    this.router.navigate(['/counterBooking']);
  }

  NavigateToPatientHelp() {
    this.menuController.close();
    this.router.navigate(['/patient-help']);
  }

  NavigateToUserMyAppointment() {
    this.menuController.close();
    this.router.navigate(['/user-myappointment']);
  }

  NavigateToPatientProfile() {
    this.menuController.close();
    this.router.navigate(['/user-profile']);
  }
  ChangePassword() {
    this.menuController.close();
    this.router.navigate(['/change-password']);
  }

  UserChangePassword() {
    this.menuController.close();
    this.router.navigate(['/user-change-password']);
  }
  viewCounterBooking()
  {
    this.menuController.close();
    this.router.navigate(['/view-counter_booking']); 
  }

  NavigateToAdminAllPatients() {
    this.menuController.close();
    this.router.navigate(['/AllPatients']);
  }

  banner() {
    this.menuController.close();
    this.router.navigate(['/banner']);
  }

}
