import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ToastController } from '@ionic/angular';
import { AdminServiceService } from 'src/app/service/admin-service.service';

@Component({
  selector: 'app-admin-profile',
  templateUrl: './admin-profile.component.html',
  styleUrls: ['./admin-profile.component.scss'],
})
export class AdminProfileComponent implements OnInit {
  profileForm!: FormGroup;
  selectedFile: File | null = null;
  profileImage: any;
  doctorId: any;
  activeStatus: boolean = false; // To track doctor's active status

  constructor(
    private fb: FormBuilder,
    private toastController: ToastController,
    private adminservice: AdminServiceService
  ) {}

  ngOnInit() {
    const id = localStorage.getItem('doctor_id');
    this.loadProfile(id);

    this.doctorId = localStorage.getItem('doctor_id');

    this.profileForm = this.fb.group({
      doctor_name: ['', Validators.required],
      doctor_email: ['', Validators.required],
      doctor_mobile: ['', Validators.required],
      specialization: ['', Validators.required],
      qualifications: ['', Validators.required],
    });
  }

  loadProfile(id: any) {
    this.adminservice.getDoctor(id).subscribe(
      (response: any) => {

        this.profileImage = response.response.profile_image_link;

        if (response && response.response) {
          this.profileForm.patchValue({
            doctor_name: response.response.doctor_name,
            doctor_email: response.response.doctor_email,
            doctor_mobile: response.response.doctor_mobile,
            specialization: response.response.specialization,
            qualifications: response.response.qualifications,
          });

          // Set active status based on API response
          this.activeStatus = response.response.active_status;
        }
      },
      (error: any) => {
      }
    );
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
      this.onSubmit();
    }
  }

  onSubmit() {
    
    if (this.profileForm.valid) {
      const formData = new FormData();
      formData.append('doctor_id', this.doctorId);
      formData.append('doctor_name', this.profileForm.get('doctor_name')?.value);
      formData.append('doctor_email', this.profileForm.get('doctor_email')?.value);
      formData.append('doctor_mobile', this.profileForm.get('doctor_mobile')?.value);
      formData.append('specialization', this.profileForm.get('specialization')?.value);
      formData.append('qualifications', this.profileForm.get('qualifications')?.value);

      if (this.selectedFile) {
        formData.append('profileImage', this.selectedFile);
      }

      this.adminservice.updateDoctor(formData).subscribe(
        (response) => {
          
          this.presentToast('Profile updated successfully', 'success');
          const newId = response.response.doctor_id;
          this.loadProfile(newId);
        },
        (error) => {
          this.presentToast('Error updating profile', 'danger');
        }
      );
    } else {
      this.presentToast('Please fill all required fields', 'warning');
    }
  }

  toggleStatus() {
    // Toggle the active status
    const newStatus = !this.activeStatus;
  
    // Create a new FormData instance
    const formData = new FormData();
    formData.append('doctor_id', this.doctorId);
    formData.append('active_status', newStatus ? 'true' : 'false');  // Append the updated status as 'true' or 'false'
  
    // Call the updateDoctorProfile API with the new status
    this.adminservice.updateDoctorProfile(formData).subscribe(
      (response: any) => {
        
        this.activeStatus = newStatus;  // Update the local status after a successful API response
        const statusMessage = newStatus ? 'Doctor activated' : 'Doctor deactivated';
        this.presentToast(statusMessage, 'success');
      },
      (error: any) => {
        this.presentToast('Error updating status', 'danger');
      }
    );
  }
  
  async presentToast(message: string, color: string) {
    const toast = await this.toastController.create({
      message,
      duration: 2000,
      color,
      position: 'top',
    });
    toast.present();
  }
}
