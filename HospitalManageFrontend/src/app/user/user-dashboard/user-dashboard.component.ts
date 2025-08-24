import { Component, OnInit, OnDestroy } from '@angular/core';
import { UserServiceService } from 'src/app/service/user-service.service';
import { Router } from '@angular/router';
import { MenuController } from '@ionic/angular';
import { AdminServiceService } from 'src/app/service/admin-service.service';

@Component({
  selector: 'app-user-dashboard',
  templateUrl: './user-dashboard.component.html',
  styleUrls: ['./user-dashboard.component.scss'],
})
export class UserDashboardComponent implements OnInit, OnDestroy {
  profileIMG: any;
  patientName: any;
  Doctors: any;
  banners: any[] = [];
  activeIndex: number = 0;
  transformStyle: string = 'translateX(0)';
  isDragging: boolean = false;
  startX: number = 0;
  autoSlideInterval: any = null; 
  showModal: boolean = false; 
  selectedImage: any; 

  constructor(
    private userservice: UserServiceService,
    private router: Router,
    private menuController: MenuController,
    private adminService: AdminServiceService
  ) {}

  ngOnInit() {
    const id = localStorage.getItem("patient_id");
    this.userservice.getUserById(id).subscribe((response: any) => {
      this.profileIMG = response.response.profile_image_link;
      this.patientName = response.response.patient_name;
    });

    this.loadAllDoctors();
    this.loadBanners();
    this.startAutoSlide();
  }

  ngOnDestroy() {
    this.stopAutoSlide(); 
  }

  loadAllDoctors() {
    this.userservice.getAllDoctors().subscribe((response: any) => {
      this.Doctors = response.response;
    });
  }

  viewDoctor(id: any) {
    this.router.navigate(['/doctordetails', id]);
  }

  openMenu() {
    this.menuController.open();    
  }

  startAutoSlide() {
    if (this.autoSlideInterval) return; 

    this.autoSlideInterval = setInterval(() => {
      this.activeIndex = (this.activeIndex + 1) % this.banners.length;
      this.updateTransformStyle();
    }, 5000);
  }

  updateTransformStyle() {
    const offset = this.activeIndex * -100;
    this.transformStyle = `translateX(${offset}%)`;
  }

  loadBanners() {
    this.adminService.getBanners().subscribe((response: any) => {
      this.banners = response.response;
    });
  }

  startDrag(event: MouseEvent | TouchEvent) {
    this.isDragging = true;
    this.startX = event instanceof TouchEvent ? event.touches[0].clientX : event.clientX;
    this.stopAutoSlide();
  }

  drag(event: MouseEvent | TouchEvent) {
    if (!this.isDragging) return;

    const currentX = event instanceof TouchEvent ? event.touches[0].clientX : event.clientX;
    const diffX = this.startX - currentX;

    if (Math.abs(diffX) > 100) {
      this.activeIndex += diffX > 0 ? 1 : -1;
      if (this.activeIndex < 0) {
        this.activeIndex = this.banners.length - 1;
      } else if (this.activeIndex >= this.banners.length) {
        this.activeIndex = 0;
      }
      this.updateTransformStyle();
      this.startX = currentX;
    }
  }

  endDrag() {
    this.isDragging = false;
    this.startX = 0;
    this.startAutoSlide();
  }

  stopAutoSlide() {
    if (this.autoSlideInterval) {
      clearInterval(this.autoSlideInterval);
      this.autoSlideInterval = null; 
    }
  }

  async openImageModal(imageSrc: string) {
    // (click)="openImageModal(banner.slider_image_link)"
    this.stopAutoSlide();
    this.selectedImage = imageSrc;
    this.showModal = true;
  }

  closeModal() {
    this.showModal = false; 
    this.startAutoSlide();
  }
}
