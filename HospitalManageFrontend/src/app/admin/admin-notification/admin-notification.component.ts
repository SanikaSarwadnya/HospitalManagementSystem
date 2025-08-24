import { Component, OnInit } from '@angular/core';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import { Router } from '@angular/router';
import { AlertController } from '@ionic/angular';


@Component({
  selector: 'app-admin-notification',
  templateUrl: './admin-notification.component.html',
  styleUrls: ['./admin-notification.component.scss'],
})
export class AdminNotificationComponent implements OnInit {
  notifications: any[] = [];
  filteredNotifications: any[] = [];
  selectedFilter: string = 'all';

  constructor(private adminService: AdminServiceService, private router: Router, private alertController: AlertController) {}

  ngOnInit() {
    this.loadNotifications();
  }

  loadNotifications() {
    this.adminService.getAllAppointmentNotifications().subscribe(
      (response: any) => {
        this.notifications = response.response.response || [];
        this.filterNotifications(); // Apply initial filter
      },
      (error) => {
      }
    );
  }

  filterNotifications() {
    if (this.selectedFilter === 'all') {
      this.filteredNotifications = this.notifications;
    } else if (this.selectedFilter === 'unseen') {
      this.filteredNotifications = this.notifications.filter(notification => !notification.is_view);
    }
  }

  markAsRead(notification: any) {
    notification.is_view = true;
  }

  goBack() {
    this.router.navigate(['/admin-dashboard']);
  }

  async deleteAllNotifications() {
    const alert = await this.alertController.create({
      header: 'Confirm Deletion',
      message: 'Are you sure you want to delete all notifications?',
      buttons: [
        {
          text: 'Cancel',
          role: 'cancel',
          cssClass: 'secondary',
          handler: () => {
          }
        },
        {
          text: 'Yes, Delete',
          handler: () => {
            this.adminService.deleteAllNotifications().subscribe(
              (response) => {
                this.notifications = [];
                this.filterNotifications();
              },
              (error) => {
              }
            );
          }
        }
      ]
    });
  
    await alert.present();
  }
  

  DeleteNotification(notification: any){
    this.adminService.deleteNotification(notification.appointment_notification_id).subscribe((response: any)=>{
      this.loadNotifications();
    })

  }
  
}
