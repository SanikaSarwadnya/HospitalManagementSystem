import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ToastController } from '@ionic/angular';
import { Router, ActivatedRoute } from '@angular/router';
import { UserServiceService } from 'src/app/service/user-service.service';
import { LoadingController } from '@ionic/angular';

@Component({
  selector: 'app-user-bookappointment',
  templateUrl: './user-bookappointment.component.html',
  styleUrls: ['./user-bookappointment.component.scss'],
})
export class UserBookappointmentComponent implements OnInit {
  appointmentForm: FormGroup;
  patientTypes = ['SELF', 'CHILD', 'PARENT', 'OTHER'];
  doctorID: any;
  doctorName: string = '';
  profileIMG: string = '';
  patientName: string = '';
  patientContact: any;
  patientAge: any;
  doctor_name: any;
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
    private route: ActivatedRoute,
    private loadingController: LoadingController
  ) {
    this.appointmentForm = this.fb.group({
      appointment_name: ['', Validators.required],
      patient_name: [''],
      patient_age: [''],
      gender: ['', Validators.required], // New select for gender
      patient_contact: [''],
      appointment_date: ['', Validators.required],
      doctor_name: [{ value: '' }],
      address: [''],
    });
  }

  ngOnInit() {
    this.route.params.subscribe((params) => {
      this.doctorID = params['id'];
      this.getDoctorDetails(this.doctorID);
      this.getPatientDetails();
    });

    const today = new Date();
    const tomorrow = new Date(today);
    tomorrow.setDate(today.getDate() + 1);

    this.minDate = today.toISOString().split('T')[0];
    this.maxDate = tomorrow.toISOString().split('T')[0];

    this.appointmentForm
      .get('patient_type')
      ?.valueChanges.subscribe((value) => {
        if (value === 'SELF') {
          this.patchPatientDetails();
        } else {
          this.clearPatientFields();
        }
      });
  }

  getDoctorDetails(id: any) {
    this.userservice.getDoctor(id).subscribe((response: any) => {
      this.doctorName = response.response.doctor_name;
      this.appointmentForm.patchValue({
        doctor_name: this.doctorName,
      });
    });
  }

  getPatientDetails() {
    const id = localStorage.getItem('patient_id');
    if (id) {
      this.userservice.getUserById(id).subscribe((response: any) => {
        this.profileIMG = response.response.profile_image_link;
        this.patientName = response.response.patient_name;
        this.patientContact = response.response.patient_mobile;
        this.patientAge = response.response.patient_age;
      });
    }
  }

  patchPatientDetails() {
    this.appointmentForm.patchValue({
      patient_name: this.patientName,
      patient_contact: this.patientContact,
      patient_age: this.patientAge,
    });
  }

  clearPatientFields() {
    this.appointmentForm.patchValue({
      patient_name: '',
      patient_age: '',
      patient_contact: '',
    });
  }

  async onSubmit() {
    if (this.appointmentForm.valid) {
      const appointmentData = {
        appointment_name: this.appointmentForm.value.appointment_name,
        doctor_id: this.doctorID,
        booking_Type: 'ONLINE',
        patient_id: localStorage.getItem('patient_id'),
        patient_name: this.appointmentForm.value.patient_name,
        patient_age: this.appointmentForm.value.patient_age,
        gender: this.appointmentForm.value.gender,
        patient_contact: this.appointmentForm.value.patient_contact,
        appointment_date: this.appointmentForm.value.appointment_date,
        address: this.appointmentForm.value.address,
      };

      const loading = await this.loadingController.create({
        message: 'Booking Appointment...',
        spinner: 'crescent' 
      });
      await loading.present();
      this.userservice.saveOrUpdateAppointment(appointmentData).subscribe(
        async (response) => {
          await loading.dismiss();
          console.log("res", response);
          
          this.presentToast('Appointment booked successfully', 'success');

          const patientMobile = response.response.patient_contact;
          const message = `
    Appointment Details:-
    - Appointment Name: ${response.response.appointment_name}
    - Doctor: ${response.response.doctor_name}
    - Patient: ${response.response.patient_name}
    - Age: ${response.response.patient_age}
    - Gender: ${response.response.gender}
    - Contact: ${response.response.patient_contact}
    - Appointment Date: ${response.response.appointment_date}
    - Status: ${response.response.booking_Status}
  `;

          this.userservice.sendWhatsAppForAppointment(patientMobile, message).subscribe(
            (whatsappResponse: any) => {
            },
            (error) => {

            }
          );
          await loading.dismiss();
          this.appointmentForm.reset(); 
          this.router.navigate(['/user-myappointment']); 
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
      position: 'top',
    });
    toast.present();
  }

  navigateback() {
    this.router.navigate(['/doctordetails', this.doctorID]);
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
