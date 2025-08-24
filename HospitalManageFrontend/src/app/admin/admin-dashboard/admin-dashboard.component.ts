import { Component, OnInit } from '@angular/core';
import { MenuController } from '@ionic/angular';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import * as moment from 'moment';
import { UserServiceService } from 'src/app/service/user-service.service';
import { Router } from '@angular/router'; // Import Router

@Component({
  selector: 'app-admin-dashboard',
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.scss'],
})
export class AdminDashboardComponent implements OnInit {

  DoctordetailName: any;
  todayAppointments: number = 0;
  yesterdayAppointments: number = 0;
  tomorrowAppointments: number = 0;
  searchTerm: string = '';
  searchResults: any[] = [];  // Array to hold search results
  doctorId: string | null = null;
  Doctors: any[] = [];
  selectedDoctorId: any;
  selectedDate: string = '';
  notifications: any;
  length: any;

  constructor(
    private menuController: MenuController,
    private adminservice: AdminServiceService,
    private userservice: UserServiceService,
    private router: Router // Inject Router
  ) { }

  ngOnInit() {
    this.doctorId = localStorage.getItem("doctor_id");
    this.selectedDoctorId = this.doctorId; // Default to logged-in doctor
    this.loadAllDoctors();  // Fetch all doctors
    this.loadAppointments();  // Load appointments
    this.loadNotifications();
  }

  openMenu() {
    this.menuController.open();
  }

  loaddoctor(id: string | null) {
    if (id) {
      this.adminservice.getDoctor(id).subscribe((response: any) => {
        this.DoctordetailName = response.response.doctor_name;
      });
    }
  }

  loadAppointments() {
    if (!this.selectedDoctorId) return;

    const today = moment().format('YYYY-MM-DD');
    const yesterday = moment().subtract(1, 'days').format('YYYY-MM-DD');
    const tomorrow = moment().add(1, 'days').format('YYYY-MM-DD');

    const fetchAppointments = (date: string, dateLabel: string) => {
      this.adminservice.getAppointmentsByDateAndDoctor(date, this.selectedDoctorId).subscribe(
        (response: any) => {
          if (response && response.response && response.response.data) {
            const filteredAppointments = response.response.data.length;
            if (dateLabel === 'Today') {
              this.todayAppointments = filteredAppointments;
            } else if (dateLabel === 'Yesterday') {
              this.yesterdayAppointments = filteredAppointments;
            } else if (dateLabel === 'Tomorrow') {
              this.tomorrowAppointments = filteredAppointments;
            }
          } else {
            if (dateLabel === 'Today') {
              this.todayAppointments = 0;
            } else if (dateLabel === 'Yesterday') {
              this.yesterdayAppointments = 0;
            } else if (dateLabel === 'Tomorrow') {
              this.tomorrowAppointments = 0;
            }
          }
        },
        (error: any) => {
          if (dateLabel === 'Today') {
            this.todayAppointments = 0;
          } else if (dateLabel === 'Yesterday') {
            this.yesterdayAppointments = 0;
          } else if (dateLabel === 'Tomorrow') {
            this.tomorrowAppointments = 0;
          }
        }
      );
    };

    fetchAppointments(today, 'Today');
    fetchAppointments(yesterday, 'Yesterday');
    fetchAppointments(tomorrow, 'Tomorrow');
  }

  // onSearch() {
  //   // Handle search logic here
  //   // Implement search functionality based on the searchTerm
  //   this.userservice.getByName().subscribe((response :any) =>
  //   {
          
  //   })
  // }
  onSearch() {
    this.userservice.getByName(this.searchTerm).subscribe(
      (response: any) => {
        this.searchResults = response.response.data || [];
        
      },
      (error) => {
        this.searchResults = [];  // Clear results on error
      }
    );
  }

  loadAllDoctors() {
    this.userservice.getAllDoctors().subscribe((response: any) => {
      this.Doctors = response.response;

      // Ensure the default selected doctor is patched correctly
      if (this.doctorId) {
        this.selectedDoctorId = this.doctorId;
        // Find the logged-in doctor and set its name for display
        const selectedDoctor = this.Doctors.find(doctor => doctor.id == Number(this.selectedDoctorId));
        if (selectedDoctor) {
          this.DoctordetailName = selectedDoctor.doctor_name;
        }
      }

      // Load appointments after setting default doctor
      this.loadAppointments();
    });
  }

  onDoctorChange(event: any) {
    this.selectedDoctorId = event.detail.value; // Update selected doctor
    this.loadAppointments();  // Reload appointments based on selected doctor
    // Find the selected doctor and update the displayed name
    const selectedDoctor = this.Doctors.find(doctor => doctor.id === Number(this.selectedDoctorId));
    if (selectedDoctor) {
      this.DoctordetailName = selectedDoctor.doctor_name;
    }
  }

  goToAppointments(day: string) {
    let selectedDate: string = ''; // Initialize selectedDate with an empty string
  
    if (day === 'today') {
      selectedDate = moment().format('YYYY-MM-DD');
    } else if (day === 'yesterday') {
      selectedDate = moment().subtract(1, 'days').format('YYYY-MM-DD');
    } else if (day === 'tomorrow') {
      selectedDate = moment().add(1, 'days').format('YYYY-MM-DD');
    }
  
    if (selectedDate) { 
      this.router.navigate(['/admin-myappointment'], {
        queryParams: {
          doctorId: this.selectedDoctorId,
          date: selectedDate
        }
      });
    }
  }

  openNotifications() {
    this.router.navigate(['/admin-bellnotification'])
    }

    loadNotifications() {
      const id = localStorage.getItem("doctor_id")
      this.adminservice.getAdminBellNotification(id).subscribe(
        (response: any) => {
          this.notifications = response.response.data.length;
          if(this.notifications){
            this.length = this.notifications
          } else {
            this.length = 0
          }
          
        },
        (error) => {
        }
      );
    }

    validateInputName(event: any) {
      const input = event.target.value;
      this.searchTerm = input.replace(/[^a-zA-Z\s]/g, '');
      const inputElement = event.target;
      inputElement.value = this.searchTerm;
      const inputEvent = new Event('input', { bubbles: true });
      inputElement.dispatchEvent(inputEvent);
    }
  
}
