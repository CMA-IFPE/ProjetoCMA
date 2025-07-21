import { Component } from '@angular/core';
import { AuthService } from 'src/app/features/auth/services/auth.service';

@Component({
  selector: 'app-sidebar',
  templateUrl: './sidebar.component.html',
  styleUrls: ['./sidebar.component.css'],
})
export class SidebarComponent {
  openMenus: { [key: string]: boolean } = {};

  constructor(private authService: AuthService) {}

  toggleMenu(menu: string): void {
    this.openMenus[menu] = !this.openMenus[menu];
  }

  isMenuOpen(menu: string): boolean {
    return this.openMenus[menu] || false;
  }

  logout(): void {
    this.authService.logout();
  }
}
