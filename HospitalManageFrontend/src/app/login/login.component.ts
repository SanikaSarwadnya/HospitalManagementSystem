import { Component, OnInit } from '@angular/core';
import { UserServiceService } from '../service/user-service.service';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { ToastController } from '@ionic/angular';
import { AdminServiceService } from '../service/admin-service.service';
import { MenuController } from '@ionic/angular';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.scss'],
})
export class LoginComponent implements OnInit {
  userLoginForm!: FormGroup;
  adminLoginForm!: FormGroup;
  passwordFieldType: string = 'password';
  passwordIcon: string = 'eye-off-outline';
  isAdminLogin: boolean = false;
  mobile: any;

  constructor(
    private userservice: UserServiceService,
    private fb: FormBuilder,
    private router: Router,
    private toastController: ToastController,
    private adminservice: AdminServiceService,
    private menu: MenuController
  ) {
    this.userLoginForm = this.fb.group({
      mobile: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]],
      password: ['', Validators.required],
    });

    this.adminLoginForm = this.fb.group({
      mobile: ['',[Validators.required, Validators.pattern('^[0-9]{10}$')]],
      password: ['', Validators.required],
    });
  }

  ngOnInit() {
    const DoctorId = localStorage.getItem("doctor_id")
    const PatientId = localStorage.getItem("patient_id")

    if(DoctorId){
      this.router.navigate(['/admin-dashboard'])
    } else if (PatientId) {
      this.router.navigate(['/user-dashboard'])
    } else {
    }
  }

  onUserLogin() {
    if (this.userLoginForm.valid) {
      const credentials = {
        patient_mobile: this.userLoginForm.get('mobile')?.value,
        patient_password: this.userLoginForm.get('password')?.value
      };
      this.userservice.userLogin(credentials).subscribe(
        response => {
          if(response.message === 'LOGIN SUCCESSFULLY..!'){
            this.presentToast(response.message, 'success');
            localStorage.setItem("patient_id", response.response.patient_id);
            localStorage.setItem("userRole",'patient')
            this.menu.enable(true);
            this.router.navigate(['/user-dashboard']);
          } else {
            this.presentToast(response.message, 'danger');
          }
        },
        error => {
          this.presentToast('User login error:', 'danger');
        }
      );
    }
  }

  onAdminLogin() {
    if (this.adminLoginForm.valid) {
      const credentials = {
        doctor_mobile: this.adminLoginForm.get('mobile')?.value, // Adjust field names as per API requirement
        doctor_password: this.adminLoginForm.get('password')?.value
      };
      this.adminservice.adminLogin(credentials).subscribe(
        response => {
          if (response.message === 'LOGIN SUCCESSFULLY..!') {
            this.presentToast(response.message, 'success');
            localStorage.setItem("doctor_id", response.response.doctor_id);
            localStorage.setItem("userRole",'doctor')
            this.router.navigate(['/admin-dashboard']);
          } else {
            this.presentToast(response.message, 'danger');
          }
        },
        error => {
          this.presentToast('Doctor login error:', 'danger');
        }
      );
    }
  }

  onForgotPassword() {
  }

  togglePasswordVisibility() {
    if (this.passwordFieldType === 'password') {
      this.passwordFieldType = 'text'; 
      this.passwordIcon = 'eye-outline'; 
    } else {
      this.passwordFieldType = 'password'; 
      this.passwordIcon = 'eye-off-outline';
    }
  }

  showAdminLogin() {
    this.isAdminLogin = true; 
    
  }

  showUserLogin() {
    this.isAdminLogin = false; 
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

  validateNumber(event: any) {
    const input = event.target.value;
    this.mobile = input.replace(/[^0-9]/g, '');
    const inputElement = event.target;
    inputElement.value = this.mobile;
    const inputEvent = new Event('input');
    inputElement.dispatchEvent(inputEvent);
  }
}
