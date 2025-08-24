import { Component, OnInit } from '@angular/core';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-admin-bellnotification',
  templateUrl: './admin-bellnotification.component.html',
  styleUrls: ['./admin-bellnotification.component.scss'],
})
export class AdminBellnotificationComponent implements OnInit {
  notifications: any[] = [];
  filteredNotifications: any[] = [];
  selectedFilter: string = 'all';

  constructor(private adminService: AdminServiceService, private router: Router) {}

  ngOnInit() {
    this.loadNotifications();
  }

  loadNotifications() {
    const id = localStorage.getItem("doctor_id");

    // Ensure id is not null or undefined
    if (id) {
      this.adminService.getAdminBellNotification(id).subscribe(
        (response: any) => {
          this.notifications = response?.response?.data || [];
        },
        (error) => {
        }
      );
    } else {
    }
  }

  markAsRead(notification: any) {
    if (notification && notification.patient_id && notification.appointment_notification_id) {
      notification.is_view = true;
      const patientId = notification.patient_id;
      const notificationId = notification.appointment_notification_id;

      this.adminService.markNotificationAsRead(notificationId, patientId).subscribe(
        (response) => {
          notification.is_view = true; // Update the local state
        },
        (error) => {
        }
      );
    }
  }

  goBack() {
    this.router.navigate(['/admin-dashboard']);
  }
}
