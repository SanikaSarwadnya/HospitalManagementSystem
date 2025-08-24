import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { UserServiceService } from 'src/app/service/user-service.service';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import { ActivatedRoute } from '@angular/router';
import { LoadingController } from '@ionic/angular';

@Component({
  selector: 'app-admin-myappointment',
  templateUrl: './admin-myappointment.component.html',
  styleUrls: ['./admin-myappointment.component.scss'],
})
export class AdminMyappointmentComponent implements OnInit {
  selectedDate: string = ''; 
  slots: any[] = []; // Store slot details here
  appointmentCount: number = 0; 
  DoctordetailName: any;
  DoctordetailMobile: any;
  DoctordetailImage: any;
  selectedSlot: any | null = null; // Store selected slot details
  isModalOpen = false;
  loggedinDoctorID: any;
  selectedDoctorId: any;
  searchResults: any[] = [];  // Array to hold search results
  Doctors: any[] = [];
  

  constructor(
    private adminService: AdminServiceService, 
    private router: Router, 
    private http: HttpClient,
    private userservice: UserServiceService,
    private route: ActivatedRoute, 
    private loadingController: LoadingController
  ) {}

  ngOnInit() {
    this.selectedDate = this.getTodayDate();
    this.fetchAppointmentsByDate(this.selectedDate);

    this.loggedinDoctorID = localStorage.getItem("doctor_id");
    
    const id = localStorage.getItem("doctor_id");
    if (id) {
      this.getDoctorDetails(id);
    }

    this.loadAllDoctors();

    this.route.queryParams.subscribe(params => {
      this.selectedDoctorId = params['doctorId'];
      this.selectedDate = params['date'];
    });

    // Now you can use selectedDoctorId and selectedDate
    if (this.selectedDoctorId && this.selectedDate) {
      this.adminService.getAppointmentsByDateAndDoctor(this.selectedDate, this.selectedDoctorId).subscribe(
        (response: any) => {
          if (response.status && response.response && response.response.data.length > 0) {
            this.slots = response.response.data
            console.log("slot", this.slots);
            
            this.appointmentCount = this.slots.length;
            
          } else {
            this.slots = [];
            this.appointmentCount = 0;
          }
        },
        (error) => {
        }
      );
    }
  
  }

  getDoctorDetails(id: any) {
    this.userservice.getDoctor(id).subscribe((response: any) =>{
      this.DoctordetailName = response.response.doctor_name;
      this.DoctordetailMobile = response.response.doctor_mobile;
      this.DoctordetailImage = response.response.profile_image_link;
    });
  }

  getTodayDate(): string {
    const today = new Date();
    return today.toISOString().split('T')[0];
  }

  onDateChange(selectedDate: string) {
    this.selectedDate = selectedDate;
    this.fetchAppointmentsByDate(selectedDate);
  }


  // admin filtered data
  fetchAppointmentsByDate(date: string) {
    this.adminService.getAppointmentsByDateAndDoctor(date, this.selectedDoctorId).subscribe(
      (response: any) => {
        if (response.status && response.response && response.response.data.length > 0) {
          this.slots = response.response.data
          this.appointmentCount = this.slots.length;
        } else {
          this.slots = [];
          this.appointmentCount = 0;
        }
      },
      (error) => {
      }
    );
  }
  

  onSlotClick(slot: any) {
    this.selectedSlot = slot;
    this.isModalOpen = true;
  }

  closeModal() {
    this.isModalOpen = false; 
  }

  isSlotSelected(slot: any): boolean {
    return this.selectedSlot === slot;
  }

  goBack() {
    this.router.navigate(['/admin-dashboard']);
  }

  async completeAppointment(id: any) {
    
    this.adminService.completeAppointmentById(id).subscribe(async (response: any) => {

      const loading = await this.loadingController.create({
        message: 'Completing Appointment...',
        spinner: 'crescent'
      });
      await loading.present();
      
      if (response.status) {
        await loading.dismiss();
        this.selectedSlot.booking_Status = 'COMPLETE';
        
        const slotIndex = this.slots.findIndex(slot => slot.appointment_id === id);
        if (slotIndex !== -1) {
          this.slots[slotIndex].booking_Status = 'COMPLETE';
        }
  
        this.closeModal();
      }
      await loading.dismiss();
    }, (error) => {
    });
  }
  

  onDoctorChange(event: any) {
    this.selectedDoctorId = event.detail.value;
    
  }

  loadAllDoctors() {
    this.userservice.getAllDoctors().subscribe((response: any) => {
      this.Doctors = response.response;
    });
  }

  fetchAppointments() {
    if (this.selectedDoctorId && this.selectedDate) {
      this.fetchAppointmentsByDate(this.selectedDate);
    } else {
    }
  }

  async cancelAppointment(id: any){
    this.userservice.cancelappointment(id).subscribe(async (response: any)=> {
      console.log("delete cancel", response);

      const loading = await this.loadingController.create({
        message: 'Cancelling Appointment...',
        spinner: 'crescent'
      });
      await loading.present();
      
      if (response.status) {
        await loading.dismiss();
        this.selectedSlot.booking_Status = 'CANCELLED';
        
        const slotIndex = this.slots.findIndex(slot => slot.appointment_id === id);
        if (slotIndex !== -1) {
          this.slots[slotIndex].booking_Status = 'CANCELLED';
        }
  
        this.closeModal();
      }
      await loading.dismiss();
    })
  }

  getButtonColor(status: string): string {
    switch (status) {
      case 'COMPLETE':
        return 'success';
      case 'CANCELLED':
        return 'danger';
      default:
        return 'light';
    }
  }
  
  
}
