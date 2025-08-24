import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { UserServiceService } from 'src/app/service/user-service.service';
import { ToastController } from '@ionic/angular';

@Component({
  selector: 'app-user-profile',
  templateUrl: './user-profile.component.html',
  styleUrls: ['./user-profile.component.scss'],
})
export class UserProfileComponent implements OnInit {
  profileForm!: FormGroup;
  profileIMG: any;
  profileData: any;
  selectedFile: File | null = null;
  contactNumber: any;

  constructor(
    private fb: FormBuilder,
    private userservice: UserServiceService,
    private toastController: ToastController
  ) {}

  ngOnInit() {
    const id = localStorage.getItem('patient_id');
    this.loadProfile(id);
  
    this.profileForm = this.fb.group({
      name: ['', Validators.required],
      contactNumber: ['', Validators.required],
      dateOfBirth: ['', Validators.required],
      location: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
    });
  }

  loadProfile(id: any) {
    if (id) {
      this.userservice.getUserById(id).subscribe((response: any) => {
        this.profileData = response.response;
        this.profileIMG = this.profileData.profile_image_link;

        this.profileForm.patchValue({
          name: this.profileData.patient_name,
          contactNumber: this.profileData.patient_mobile,
          dateOfBirth: this.profileData.date_of_birth,
          location: this.profileData.address,
          email: this.profileData.patient_email,
        });
      });
    }
  }

  triggerFileInput() {
    const fileInput = document.getElementById('fileInput') as HTMLInputElement;
    if (fileInput) {
      fileInput.click();
    }
  }

  onFileChange(event: any) {
    if (event.target.files && event.target.files.length) {
      this.selectedFile = event.target.files[0];
    }
  }

  onSubmit() {
    if (this.profileForm.valid) {
      const formData = new FormData();
      formData.append('patient_name', this.profileForm.get('name')?.value);
      formData.append('patient_email', this.profileForm.get('email')?.value);
      formData.append(
        'date_of_birth',
        this.profileForm.get('dateOfBirth')?.value
      );
      formData.append(
        'patient_mobile',
        this.profileForm.get('contactNumber')?.value
      );
      formData.append('address', this.profileForm.get('location')?.value);
      formData.append('profileImage', this.selectedFile || ''); // Append the image if available

      const patientId = localStorage.getItem('patient_id');
      if (patientId) {
        formData.append('patient_id', patientId);
      }

      this.userservice.UserRegister(formData).subscribe(
        (response) => {
          this.presentToast(response.message, 'success');

          const patientId = response.response.patient_id;
          this.loadProfile(patientId)
        },
        (error) => {
          this.presentToast('Profile not updated', 'error');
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
      position: 'top',
    });
    toast.present();
  }

  validateNumber(event: any) {
    const input = event.target.value;
    this.contactNumber = input.replace(/[^0-9]/g, '');
    const inputElement = event.target;
    inputElement.value = this.contactNumber;
    const inputEvent = new Event('input');
    inputElement.dispatchEvent(inputEvent);
  }
}
