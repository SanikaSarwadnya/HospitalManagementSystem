import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ToastController } from '@ionic/angular';
import { UserServiceService } from 'src/app/service/user-service.service';

@Component({
  selector: 'app-user-change-password',
  templateUrl: './user-change-password.component.html',
  styleUrls: ['./user-change-password.component.scss'],
})
export class UserChangePasswordComponent implements OnInit {
  doctorId: any;
  email: any;
  newPassword: any;
  confirmPassword: any;
  doctorEmail: any;
  passwordMismatch = false;

  constructor(
    private toastController: ToastController, 
    private userservice: UserServiceService, 
    private router: Router
  ) {}

  ngOnInit() {
    // Retrieve doctor ID from local storage
    this.doctorId = localStorage.getItem('patient_id');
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
      this.userservice.changePassword(this.doctorEmail, this.newPassword).subscribe(
        (response) => {
          this.presentToast('Password changed successfully!', 'success');
  
          // Add a 2-second delay before navigating
          setTimeout(() => {
            this.router.navigate(['/user-dashboard']).then(() => window.location.reload());
          }, 3000);  // 2 seconds delay (3000 milliseconds)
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
    this.userservice.getUserById(id).subscribe(
      (response: any) => {
        this.doctorEmail = response.response.patient_email;
      },
      (error: any) => {
      }
    );
  }
}
