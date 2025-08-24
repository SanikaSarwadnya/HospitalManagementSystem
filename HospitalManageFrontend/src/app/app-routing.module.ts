import { NgModule } from '@angular/core';
import { PreloadAllModules, RouterModule, Routes } from '@angular/router';
import { RegisterComponent } from './register/register.component';
import { LoginComponent } from './login/login.component';
import { UserDashboardComponent } from './user/user-dashboard/user-dashboard.component';
import { UserProfileComponent } from './user/user-profile/user-profile.component';
import { DoctorDetailsComponent } from './user/doctor-details/doctor-details.component';
import { AdminDashboardComponent } from './admin/admin-dashboard/admin-dashboard.component';
import { AdminProfileComponent } from './admin/admin-profile/admin-profile.component';
import { UserForgotpasswordComponent } from './user/user-forgotpassword/user-forgotpassword.component';
import { AdminForgotpasswordComponent } from './admin/admin-forgotpassword/admin-forgotpassword.component';
import { UserBookappointmentComponent } from './user/user-bookappointment/user-bookappointment.component';
import { UserMyappointmentsComponent } from './user/user-myappointments/user-myappointments.component';
import { AdminMyappointmentComponent } from './admin/admin-myappointment/admin-myappointment.component';
import { CounterBookingComponent } from './admin/counter-booking/counter-booking.component';
import { AdminNotificationComponent } from './admin/admin-notification/admin-notification.component';
import { AdminBellnotificationComponent } from './admin/admin-bellnotification/admin-bellnotification.component';
import { UserHelpComponent } from './user/user-help/user-help.component';
import { ChangePasswordComponent } from './admin/change-password/change-password.component';
import { UserChangePasswordComponent } from './user/user-change-password/user-change-password.component';
import { ViewCounterBookingComponent } from './admin/view-counter-booking/view-counter-booking.component';
import { MyAllPatientsComponent } from './admin/my-all-patients/my-all-patients.component';
import { BannerComponent } from './admin/banner/banner.component';

const routes: Routes = [
  // {
  //   path: 'home',
  //   loadChildren: () => import('./home/home.module').then( m => m.HomePageModule)
  // },
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full'
  },
  {
    path: 'register',
    component: RegisterComponent
  },
  {
    path: 'login',
    component: LoginComponent
  },
  {
    path: 'user-dashboard',
    component: UserDashboardComponent
  },
  {
    path: 'user-profile',
    component: UserProfileComponent
  },
  {
    path: 'doctordetails/:id',
    component: DoctorDetailsComponent
  },
  {
    path: 'admin-dashboard',
    component: AdminDashboardComponent
  },
  {
    path: 'admin-profile',
    component: AdminProfileComponent
  },
  {
    path: 'user-forgotpassword',
    component: UserForgotpasswordComponent
  },
  {
    path: 'admin-forgotpassword',
    component: AdminForgotpasswordComponent
  },
  {
    path: 'user-bookappointment/:id',
    component: UserBookappointmentComponent
  },
  {
    path: 'user-myappointment',
    component: UserMyappointmentsComponent
  },
  {
    path: 'admin-myappointment',
    component: AdminMyappointmentComponent
  },
  {
    path: 'counterBooking',
    component: CounterBookingComponent
  },
  {
    path: 'admin-notification',
    component: AdminNotificationComponent
  },
  {
    path: 'admin-bellnotification',
    component: AdminBellnotificationComponent
  },
  {
    path: 'patient-help',
    component: UserHelpComponent
  },
  {
    path: 'change-password',
    component: ChangePasswordComponent
  },
  {
    path: 'user-change-password',
    component: UserChangePasswordComponent
  },
  {
    path: 'view-counter_booking',
    component: ViewCounterBookingComponent
  },
  {
    path: 'AllPatients',
    component: MyAllPatientsComponent
  },
  {
    path: 'banner',
    component: BannerComponent
  }
];

@NgModule({
  imports: [
    RouterModule.forRoot(routes, { preloadingStrategy: PreloadAllModules })
  ],
  exports: [RouterModule]
})
export class AppRoutingModule { }
