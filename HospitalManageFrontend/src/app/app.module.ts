import { NgModule, CUSTOM_ELEMENTS_SCHEMA  } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { RouteReuseStrategy } from '@angular/router';
import { IonicModule, IonicRouteStrategy } from '@ionic/angular';
import { AppComponent } from './app.component';
import { AppRoutingModule } from './app-routing.module';
import { RegisterComponent } from './register/register.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { LoginComponent } from './login/login.component';
import { UserDashboardComponent } from './user/user-dashboard/user-dashboard.component';
import { UserProfileComponent } from './user/user-profile/user-profile.component';
import { DoctorDetailsComponent } from './user/doctor-details/doctor-details.component';
import { SideMenuComponent } from './side-menu/side-menu.component';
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

@NgModule({
  declarations: [
    AppComponent,
    RegisterComponent,
    LoginComponent,
    UserDashboardComponent,
    UserProfileComponent,
    DoctorDetailsComponent,
    SideMenuComponent,
    AdminDashboardComponent,
    AdminProfileComponent,
    UserForgotpasswordComponent,
    AdminForgotpasswordComponent,
    UserBookappointmentComponent,
    UserMyappointmentsComponent,
    AdminMyappointmentComponent,
    CounterBookingComponent,
    AdminNotificationComponent,
    AdminBellnotificationComponent,
    UserHelpComponent,
    ChangePasswordComponent,
    UserChangePasswordComponent,
    ViewCounterBookingComponent,
    MyAllPatientsComponent,
    BannerComponent
  ],
  imports: [
    BrowserModule,
    IonicModule.forRoot(),
    AppRoutingModule,
    ReactiveFormsModule,
    HttpClientModule,
    FormsModule
  ],
  providers: [{ provide: RouteReuseStrategy, useClass: IonicRouteStrategy }],
  bootstrap: [AppComponent],
  schemas: [CUSTOM_ELEMENTS_SCHEMA]
})
export class AppModule {}
