import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ToastController } from '@ionic/angular';
import { Router, ActivatedRoute } from '@angular/router';
import { UserServiceService } from 'src/app/service/user-service.service';
@Component({
  selector: 'app-counter-booking',
  templateUrl: './counter-booking.component.html',
  styleUrls: ['./counter-booking.component.scss'],
})
export class CounterBookingComponent  implements OnInit {
  appointmentForm: FormGroup;
  patientTypes = ['SELF', 'CHILD', 'PARENT', 'OTHER'];
  doctorID: any;
  doctorName: string = '';
  profileIMG: string = '';
  patientName: string = '';
  patientContact: any;
  patientAge: any;
  Doctors: any;
  appointment_name: any;
  patient_name: any;
  patient_age: any;
  patient_contact: any;
  address: any;
  minDate: string = '';
  maxDate: string = '';

  constructor(
    private fb: FormBuilder,
    private toastController: ToastController,
    private router: Router,
    private userservice: UserServiceService,
    private route: ActivatedRoute
  ) {
    this.appointmentForm = this.fb.group({
      doctor_id: [''],
      appointment_name: ['', Validators.required],
      patient_name: [''],
      patient_age: [''],
      gender: ['', Validators.required], // New select for gender
      patient_contact: [''],
      appointment_date: ['', Validators.required],
      doctor_name: [{ value: '', disabled: true }],
      address: ['']
    });
  }

  ngOnInit() {

    const today = new Date();
    const tomorrow = new Date(today);
    tomorrow.setDate(today.getDate() + 1);

    this.minDate = today.toISOString().split('T')[0];
    this.maxDate = tomorrow.toISOString().split('T')[0];
    
    this.loadAllDoctors()

    this.getDoctorDetails(this.doctorID);
    // this.getPatientDetails();
    
    // this.appointmentForm.get('patient_type')?.valueChanges.subscribe(value => {
    //   if (value === 'SELF') {
    //     this.patchPatientDetails();
    //   } else {
    //     this.clearPatientFields();
    //   }
    // });
  }

  loadAllDoctors() {
  this.userservice.getAllDoctors().subscribe((response: any) => {
    this.Doctors = response.response;  // Store doctors in the Doctors array
  });
}


  getDoctorDetails(id: any) {
    this.userservice.getDoctor(id).subscribe((response: any) => {
      this.doctorName = response.response.doctor_name;
      this.appointmentForm.patchValue({
        doctor_name: this.doctorName
      });
    });
  }

  getPatientDetails() {
    const id = localStorage.getItem("patient_id");
    if (id) {
      this.userservice.getUserById(id).subscribe((response: any) => {
        this.profileIMG = response.response.profile_image_link;
        this.patientName = response.response.patient_name;
        this.patientContact = response.response.patient_mobile
        this.patientAge = response.response.patient_age;
      });
    }
  }

  // patchPatientDetails() {
  //   this.appointmentForm.patchValue({
  //     patient_name: this.patientName,
  //     patient_contact: this.patientContact,
  //     patient_age: this.patientAge     
  //   });  
  // }

  clearPatientFields() {
    this.appointmentForm.patchValue({
      patient_name: '',
      patient_age: '',
      patient_contact: ''
    });
  }

  onSubmit() {
    if (this.appointmentForm.valid) {
      const appointmentData = {
        appointment_name: this.appointmentForm.value.appointment_name,
        doctor_id: this.doctorID, 
        booking_Type: 'OFFLINE',
        patient_name: this.appointmentForm.value.patient_name,
        patient_age: this.appointmentForm.value.patient_age,
        gender: this.appointmentForm.value.gender,
        patient_contact: this.appointmentForm.value.patient_contact,
        appointment_date: this.appointmentForm.value.appointment_date,
        address: this.appointmentForm.value.address
      };
  
      
      this.userservice.saveOrUpdateAppointment(appointmentData).subscribe(
        (response) => {
          this.presentToast('Appointment booked successfully', 'success');
          this.appointmentForm.reset();
          this.router.navigate(['/admin-myappointment']);
        },
        (error) => {
          this.presentToast('Failed to book appointment', 'danger');
        }
      );
    } else {
      this.presentToast('Please fill in all required fields', 'danger');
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

  navigateback(){
    this.router.navigate(['/admin-dashboard'])
  }

  onDoctorSelected(event: any) {
    this.doctorID = event.detail.value;  // Set the doctor ID based on selected value
    
    const selectedDoctor = this.Doctors.find((doc: any) => doc.doctor_id === this.doctorID);
    if (selectedDoctor) {
      this.doctorName = selectedDoctor.doctor_name;  // Set the doctor name
      this.appointmentForm.patchValue({ doctor_name: this.doctorName });  // Update the form
    }
  }
  
  validateInput(event: any) {
    const input = event.target.value;
    this.appointment_name = input.replace(/[^a-zA-Z\s]/g, '');
    const inputElement = event.target;
    inputElement.value = this.appointment_name;
    const inputEvent = new Event('input', { bubbles: true });
    inputElement.dispatchEvent(inputEvent);
  }

  validateInputName(event: any) {
    const input = event.target.value;
    this.patient_name = input.replace(/[^a-zA-Z\s]/g, '');
    const inputElement = event.target;
    inputElement.value = this.patient_name;
    const inputEvent = new Event('input', { bubbles: true });
    inputElement.dispatchEvent(inputEvent);
  }

  validateAge(event: any) {
    const input = event.target.value;
    this.patient_age = input.replace(/[^0-9]/g, '');
    const inputElement = event.target;
    inputElement.value = this.patient_age;
    const inputEvent = new Event('input', { bubbles: true });
    inputElement.dispatchEvent(inputEvent);
  }

  validateNumber(event: any) {
    const input = event.target.value;
    this.patient_contact = input.replace(/[^0-9]/g, '');
    const inputElement = event.target;
    inputElement.value = this.patient_contact;
    const inputEvent = new Event('input');
    inputElement.dispatchEvent(inputEvent);
  }

  validateInputAddress(event: any) {
    const input = event.target.value;
    this.address = input.replace(/[^a-zA-Z0-9\s]/g, '');
    const inputElement = event.target;
    inputElement.value = this.address;
    const inputEvent = new Event('input', { bubbles: true });
    inputElement.dispatchEvent(inputEvent);
  }
}
