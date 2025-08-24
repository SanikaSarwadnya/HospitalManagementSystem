import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { UserServiceService } from '../service/user-service.service';
import { ToastController } from '@ionic/angular';
import { Router } from '@angular/router';
import { LoadingController } from '@ionic/angular';


@Component({
  selector: 'app-register',
  templateUrl: './register.component.html',
  styleUrls: ['./register.component.scss'],
})
export class RegisterComponent {
  registerForm: FormGroup;
  selectedFile: File | null = null;
  patient_mobile: any;
  patient_name: any;
  passwordVisible: boolean = false;

  constructor(
    private fb: FormBuilder,
    private userService: UserServiceService,
    private toastController: ToastController,
    private router: Router,
    private loadingController: LoadingController
  ) {
    this.registerForm = this.fb.group({
      patient_name: ['', Validators.required],
      patient_email: ['', [Validators.required, Validators.email]],
      patient_password: ['', Validators.required],
      patient_mobile: ['', Validators.required],
      address: ['', Validators.required],
      date_of_birth: ['', Validators.required],
      profileImage: [null],
    });
  }

  onFileChange(event: any) {
    if (event.target.files.length > 0) {
      this.selectedFile = event.target.files[0];
    }
  }

  async onSubmit() {
    if (this.registerForm.invalid) {
      this.registerForm.markAllAsTouched();
      return;
    }
  
    if (this.registerForm.valid && this.selectedFile) {
      const formData = new FormData();
      formData.append('patient_name', this.registerForm.get('patient_name')?.value);
      formData.append('patient_email', this.registerForm.get('patient_email')?.value);
      formData.append('patient_password', this.registerForm.get('patient_password')?.value);
      formData.append('patient_mobile', this.registerForm.get('patient_mobile')?.value);
      formData.append('address', this.registerForm.get('address')?.value);
      formData.append('date_of_birth', this.registerForm.get('date_of_birth')?.value);
      formData.append('profileImage', this.selectedFile);
  
      // Show the loading spinner
      const loading = await this.loadingController.create({
        message: 'Registering...',
        spinner: 'crescent' // Choose a spinner style
      });
      await loading.present();
  
      this.userService.UserRegister(formData).subscribe(
        async (response) => {
          await loading.dismiss(); // Dismiss the loading spinner
          if (response.message === 'DATA SAVE SUCCESSFULLY..!') {
            this.presentToast('Registration successful!', 'success');
            this.registerForm.reset();
            this.router.navigate(['/login']);
          } else {
            this.presentToast(response.message, 'danger');
          }
        },
        async (error) => {
          await loading.dismiss(); // Dismiss the loading spinner
        }
      );
    } else {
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

  validateNumber(event: any) {
    const input = event.target.value;
    this.patient_mobile = input.replace(/[^0-9]/g, '');
    const inputElement = event.target;
    inputElement.value = this.patient_mobile;
    const inputEvent = new Event('input');
    inputElement.dispatchEvent(inputEvent);
  }

  validateInput(event: any) {
    const input = event.target.value;
    this.patient_name = input.replace(/[^a-zA-Z\s]/g, '');
    const inputElement = event.target;
    inputElement.value = this.patient_name;
    const inputEvent = new Event('input', { bubbles: true });
    inputElement.dispatchEvent(inputEvent);
  }

  validateEmail(event: any): void {
    let input = event.target.value;
   
    input = input.replace(/[^a-zA-Z0-9@._-]/g, '');
   
    const comIndex = input.indexOf('.com');
    if (comIndex !== -1 && input.length > comIndex + 4) {
      input = input.substring(0, comIndex + 4);
    }
 
    this.registerForm.get('patient_email')?.setValue(input);
  }

  togglePasswordVisibility() {
    this.passwordVisible = !this.passwordVisible;
  }
}
