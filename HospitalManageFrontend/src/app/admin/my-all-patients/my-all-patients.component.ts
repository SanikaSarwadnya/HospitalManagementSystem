import { Component, OnInit } from '@angular/core';
import { AdminServiceService } from 'src/app/service/admin-service.service';

@Component({
  selector: 'app-my-all-patients',
  templateUrl: './my-all-patients.component.html',
  styleUrls: ['./my-all-patients.component.scss'],
})
export class MyAllPatientsComponent  implements OnInit {


  appointments: any[] = [];
  constructor(private adminService:AdminServiceService) {
   }

  ngOnInit() {
    this.getAllPatients() ;
  }


  getAllPatients() {
    this.adminService.getAllPatients().subscribe(
      (response: any) => {
        this.appointments = response.response.data;
      },
      (error) => {
      }
    );
  }
}
