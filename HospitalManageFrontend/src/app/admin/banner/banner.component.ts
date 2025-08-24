import { Component, OnInit } from '@angular/core';
import { ToastController } from '@ionic/angular';
import { AdminServiceService } from 'src/app/service/admin-service.service';
import { LoadingController } from '@ionic/angular';


@Component({
  selector: 'app-banner',
  templateUrl: './banner.component.html',
  styleUrls: ['./banner.component.scss'],
})
export class BannerComponent implements OnInit {
  selectedFiles: File[] = [];
  errorMessage: string | null = null;
  banners: any[] = [];

  constructor(
    private toastController: ToastController, 
    private adminservice: AdminServiceService, 
    private loadingController: LoadingController

  ) {}

  ngOnInit() {
    this.getBanners();
  }

  onFileSelected(event: Event) {
    const input = event.target as HTMLInputElement;
    if (input.files) {
      this.selectedFiles = Array.from(input.files);
      this.errorMessage = null; // Clear error message if files are selected
    }
  }

  async uploadBanner() {
    if (this.selectedFiles.length === 0) {
      this.errorMessage = 'Please select at least one image to upload.';
      return;
    }

    const loading = await this.loadingController.create({
      message: 'Uploading...',
      spinner: 'crescent'
    });
    await loading.present();
    this.adminservice.uploadImages(this.selectedFiles).subscribe(
      async (response) => {
        await loading.dismiss();
        this.getBanners()
        this.presentToast('Images uploaded successfully!', 'success');
        this.selectedFiles = [];
      },
      async error => {
        await loading.dismiss();
        this.presentToast('Failed to upload images. Please try again.', 'danger');
      }
    );
  }

  async presentToast(message: string, color: string) {
    const toast = await this.toastController.create({
      message: message,
      duration: 2000,
      color: color,
      position: 'top',
    });
    toast.present();
  }

  getBanners() {
    this.adminservice.getBanners().subscribe(
      (response: any) => {
        this.banners = response.response;
        
      },
      error => {
        this.presentToast('Failed to load banners.', 'danger');
      }
    );
  }

  deleteBanner(id: number) {
    this.adminservice.deleteBanner(id).subscribe(
      (response) => {
        this.banners = this.banners.filter(banner => banner.slider_image_id !== id);
        
        this.presentToast('Banner deleted successfully!', 'success');
      },
      error => {
        this.presentToast('Failed to delete banner. Please try again.', 'danger');
      }
    );
  }
}