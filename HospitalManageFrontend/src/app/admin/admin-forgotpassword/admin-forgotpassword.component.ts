import { Component, OnInit } from '@angular/core';
import { ToastController } from '@ionic/angular';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import { Router } from '@angular/router';
import { LoadingController } from '@ionic/angular';

@Component({
  selector: 'app-admin-forgotpassword',
  templateUrl: './admin-forgotpassword.component.html',
  styleUrls: ['./admin-forgotpassword.component.scss'],
})
export class AdminForgotpasswordComponent {
  email: string = '';
  otp: string = '';
  newPassword: string = '';
  confirmPassword: string = '';

  otpSent: boolean = false;
  otpValidated: boolean = false;
  matchotp: any;
  otpExpired: boolean = false;

  otpTimer: any;  // Timer reference
  timeLeft: number = 90; 

  showPassword: boolean = false;
  showConfirmPassword: boolean = false;

  constructor(
    private toastController: ToastController,
    private adminService: AdminServiceService,
    private router: Router,
    private loadingController: LoadingController
  ) {}

  async sendOtp() {
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (this.email && emailPattern.test(this.email)) {
      const loading = await this.loadingController.create({
        message: 'Sending OTP...',
      });
      await loading.present();

      this.adminService.sendEmail(this.email).subscribe(
        async (response) => {
          await loading.dismiss();
          if (response.status) {
            this.matchotp = response.response;
            this.presentToast(response.message, 'success');
            this.otpSent = true;
            this.startOtpTimer();
          } else {
            await loading.dismiss();
            this.presentToast('Mail not sent', 'danger');
          }
        },
        async (error) => {
          await loading.dismiss();
          this.presentToast('Mail not sent', 'danger');
        }
      );
    } else if (this.email) {
      const loading = await this.loadingController.create({
        message: 'Sending OTP...',
      });
      await loading.present();
      this.adminService.getByMobile(this.email).subscribe(
        async (response: any) => {
          await loading.dismiss();
          if (response.status) {
            this.matchotp = response.response;
            if (this.matchotp) {
              this.adminService
                .sendWhatsApp(this.email, this.matchotp)
                .subscribe((response: any) => {
                  this.presentToast(response.message, 'success');

                  this.adminService.getAdminByMobile(this.email).subscribe((response: any) =>{
                    this.email = response.response.doctor_email;
                  })

                  this.otpSent = true;
                  this.startOtpTimer();
                });
            } else {
              await loading.dismiss();
              this.presentToast('OTP not sent', 'danger');
            }
          } else {
            await loading.dismiss();
            this.presentToast('OTP not sent', 'danger');
          }
        },
        async (error) => {
          await loading.dismiss();
          this.presentToast('OTP not sent', 'danger');
        }
      );
    } else {
      this.presentToast('Please enter an email or WhatsApp Number', 'warning');
    }
  }

  startOtpTimer() {
    this.timeLeft = 90;
    this.otpExpired = false;
    this.otpTimer = setInterval(() => {
      if (this.timeLeft > 0) {
        this.timeLeft--;
      } else {
        this.expireOtp();
      }
    }, 1000);
  }

  expireOtp() {
    clearInterval(this.otpTimer);  
    this.otpExpired = true;
    this.presentToast('OTP expired. Please try again.', 'danger');

    
    setTimeout(() => {
      this.otpSent = false; 
      this.otp = ''; 
      this.otpExpired = false;
    }, 5000);
  }
  
  async validateOtp() {
    if (this.otp == this.matchotp && !this.otpExpired) {
      this.presentToast('OTP Verified Successfully', 'success');
      this.otpValidated = true;
      clearInterval(this.otpTimer);
    } else {
      this.presentToast('OTP Verification Failed or OTP expired', 'danger');
    }
  }

  async resetPassword() {
    if (this.newPassword === this.confirmPassword) {
      const loading = await this.presentLoading('Resetting Password...');
      this.adminService.resetDoctorPassword(this.email, this.newPassword).subscribe(
        (response: any) => {
          if (response.status) {
            loading.dismiss(); // Dismiss loader
            this.presentToast(response.message, 'success');
            this.router.navigate(['/login']).then(() => {
              window.location.reload();
            });
          } else {
            loading.dismiss();
            this.presentToast(response.message, 'danger');
          }
        },
        (error) => {
          loading.dismiss(); // Dismiss loader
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
      position: 'top'
    });
    toast.present();
  }

  async presentLoading(message: string) {
    const loading = await this.loadingController.create({
      message: message,
      spinner: 'crescent',
      duration: 3000  // Optional: Duration to auto-dismiss
    });
    await loading.present();
    return loading;
  }

  togglePasswordVisibility(type: string) {
    if (type === 'new') {
      this.showPassword = !this.showPassword;
    } else if (type === 'confirm') {
      this.showConfirmPassword = !this.showConfirmPassword;
    }
  }
}
