import { Component, OnInit } from '@angular/core';
import { ToastController } from '@ionic/angular';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-change-password',
  templateUrl: './change-password.component.html',
  styleUrls: ['./change-password.component.scss'],
})
export class ChangePasswordComponent  implements OnInit {
  doctorId: any;
  email: any;
  newPassword: any;
  confirmPassword: any;
  doctorEmail: any;
  passwordMismatch = false;

  constructor(
    private toastController: ToastController, 
    private adminservice: AdminServiceService, 
    private router: Router
  ) {}

  ngOnInit() {
    // Retrieve doctor ID from local storage
    this.doctorId = localStorage.getItem('doctor_id');
    this.loadProfile(this.doctorId);
  }

  checkPasswordMatch() {
    // Check if the passwords match as the user types in the confirm password field
    if (this.confirmPassword && this.newPassword) {
      this.passwordMismatch = this.newPassword !== this.confirmPassword;
    } else {
      this.passwordMismatch = false; // Reset if fields are empty
    }
  }

  resetPassword() {
    if (!this.passwordMismatch && this.newPassword && this.confirmPassword) {
      this.adminservice.resetDoctorPassword(this.doctorEmail, this.newPassword).subscribe(
        (response) => {
          this.presentToast('Password changed successfully!', 'success');
  
          // Add a 2-second delay before navigating
          setTimeout(() => {
            this.router.navigate(['/admin-dashboard']).then(() => window.location.reload());
          }, 2000);  // 2 seconds delay (3000 milliseconds)
        },
        (error) => {
          this.presentToast('Error resetting password', 'danger');
        }
      );
    } else {
      this.presentToast('Passwords do not match', 'danger');
    }
  }
  

  async presentToast(message: string, color: string) {
    const toast = await this.toastController.create({
      message: message,
      duration: 2000,
      color: color,
      position: 'top',
    });
    toast.present();
  }

  loadProfile(id: any) {
    this.adminservice.getDoctor(id).subscribe(
      (response: any) => {
        this.doctorEmail = response.response.doctor_email;
      },
      (error: any) => {
      }
    );
  }
}
