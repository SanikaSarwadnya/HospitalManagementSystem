import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { UserServiceService } from 'src/app/service/user-service.service';
import { Router } from '@angular/router';
import { AdminServiceService } from 'src/app/service/admin-service.service';

@Component({
  selector: 'app-doctor-details',
  templateUrl: './doctor-details.component.html',
  styleUrls: ['./doctor-details.component.scss'],
})
export class DoctorDetailsComponent implements OnInit {
  DoctordetailName: any;
  DoctordetailSpecification: any;
  DoctordetailEmail: any;
  DoctordetailMobile: any;
  DoctordetailImage: any;
  doctorID: any;
  doctorStatus: any;
  allPatientLength: any;
  allAppointmentsLength: any;
  appointmentCount: any;
  selectedDate: any;

  constructor(private route: ActivatedRoute, private userservice: UserServiceService, private router: Router, private adminService: AdminServiceService) { }

  ngOnInit() {
    this.route.params.subscribe(params => {
      const id = params['id'];
      this.doctorID = params['id'];
      this.getDoctorDetails(id)
    });

    this.userservice.getAllPatient().subscribe((response: any)=>{
      if (response.response) {
        this.allPatientLength = response.response.data.length
      } else {
        this.allPatientLength = 0;
      }
    })

    this.userservice.getAllAppointments().subscribe((response: any)=>{
      if (response.response) {
        this.allAppointmentsLength = response.response.data.length
      } else {
        this.allAppointmentsLength = 0;
      }
    })

    this.selectedDate = this.getTodayDate();
    
    this.adminService.getAppointmentsByDateAndDoctor(this.selectedDate, this.doctorID).subscribe(
      (response: any) => {
        if (response.response) {
          this.appointmentCount = response.response.data.length
        } else {
          this.appointmentCount = 0;
        }
      },
      (error) => {
      }
    );
  }

  getTodayDate(): string {
    const today = new Date();
    return today.toISOString().split('T')[0];
  }

  getDoctorDetails(id: any) {
      this.userservice.getDoctor(id).subscribe((response: any) =>{
        this.DoctordetailName = response.response.doctor_name
        this.DoctordetailSpecification = response.response.specialization
        this.DoctordetailEmail = response.response.doctor_email
        this.DoctordetailMobile = response.response.doctor_mobile
        this.DoctordetailImage = response.response.profile_image_link
        this.doctorStatus = response.response.active_status
      })
  }

  bookAppointment() {
    this.router.navigate(['/user-bookappointment', this.doctorID]);
  }
}
