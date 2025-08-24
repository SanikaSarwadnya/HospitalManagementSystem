import { Component, OnInit } from '@angular/core';
import { UserServiceService } from 'src/app/service/user-service.service';
import { ToastController } from '@ionic/angular';
import { Router } from '@angular/router';
import { LoadingController } from '@ionic/angular';
import { EmailValidator } from '@angular/forms';

@Component({
  selector: 'app-user-forgotpassword',
  templateUrl: './user-forgotpassword.component.html',
  styleUrls: ['./user-forgotpassword.component.scss'],
})
export class UserForgotpasswordComponent {
  email: any = '';
  otp: string = '';
  newPassword: string = '';
  confirmPassword: string = '';
  mobile: any;

  otpSent: boolean = false;
  otpValidated: boolean = false;
  matchotp: any;
  otpExpired: boolean = false;

  otpTimer: any;
  timeLeft: number = 90;

  newPasswordType: string = 'password';
  confirmPasswordType: string = 'password';

  constructor(
    private userservice: UserServiceService,
    private toastController: ToastController,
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

      this.userservice.sendEmail(this.email).subscribe(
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
      this.userservice.getByMobile(this.email).subscribe(
        async (response: any) => {
          await loading.dismiss();
          if (response.status) {
            this.matchotp = response.response;
            if (this.matchotp) {
              this.userservice
                .sendWhatsApp(this.email, this.matchotp)
                .subscribe((response: any) => {
                  this.presentToast(response.message, 'success');

                  this.userservice.getPatientByMobile(this.email).subscribe((response: any) =>{
                    this.email = response.response.patient_email;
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
    const loading = await this.loadingController.create({
      message: 'Validating OTP...',
    });
    await loading.present();

    if (this.otp == this.matchotp && !this.otpExpired) {
      await loading.dismiss();
      this.presentToast('OTP Verified Successfully', 'success');
      this.otpValidated = true;
      clearInterval(this.otpTimer);
    } else {
      await loading.dismiss();
      this.presentToast('OTP Verification Failed or OTP expired', 'danger');
    }
  }

  async resetPassword() {
    if (this.newPassword === this.confirmPassword) {
      const loading = await this.loadingController.create({
        message: 'Resetting Password...',
      });
      await loading.present();

      this.userservice.changePassword(this.email, this.newPassword).subscribe(
        async (response) => {
          await loading.dismiss();
          this.presentToast(response.message, 'success');
          this.router.navigate(['/login']).then(() => {
            window.location.reload();
          });
        },
        async (error) => {
          await loading.dismiss();
          this.presentToast('Password reset failed', 'danger');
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

  toggleNewPasswordVisibility() {
    this.newPasswordType =
      this.newPasswordType === 'password' ? 'text' : 'password';
  }

  toggleConfirmPasswordVisibility() {
    this.confirmPasswordType =
      this.confirmPasswordType === 'password' ? 'text' : 'password';
  }
}
