import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-user-help',
  templateUrl: './user-help.component.html',
  styleUrls: ['./user-help.component.scss'],
})
export class UserHelpComponent {
  doctors = [
    {
      name: 'Dr.Subhash B Patil',
      email: 'subhashpatil811@gmail.com',
      contact: '+91 94233 33184',
      specialization: 'General Physician (BAMS)',
      address: 'Dr Patil Hospital Main Road, Madha'
    },
    {
      name: 'Dr. Uma S. Patil',
      email: 'subhashpatil811@gmail.com',
      contact: '+91 72768 06533',
      specialization: 'General Physician (BAMS)',
      address: 'Dr Patil Hospital Main Road, Madha'
    }
  ];
}