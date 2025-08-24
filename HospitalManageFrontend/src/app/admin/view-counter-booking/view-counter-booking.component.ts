import { Component, OnInit } from '@angular/core';
import { AdminServiceService } from 'src/app/service/admin-service.service';

@Component({
  selector: 'app-view-counter-booking',
  templateUrl: './view-counter-booking.component.html',
  styleUrls: ['./view-counter-booking.component.scss'],
})
export class ViewCounterBookingComponent  implements OnInit {


  appointments: any[] = [];
  constructor(private adminService:AdminServiceService) {
   }

  ngOnInit() {
    this.getAllCounterBooking() ;
  }


  getAllCounterBooking() {
    this.adminService.getAllCounterBooking().subscribe(
      (response: any) => {
        this.appointments = response.response.data;
      },
      (error) => {
      }
    );
  }
}
