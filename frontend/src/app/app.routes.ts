import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { AdminDashboardComponent } from './components/admin-dashboard/admin-dashboard.component';
import { EmployeeDashboardComponent } from './components/employee-dashboard/employee-dashboard.component';
import { AssetManagementComponent } from './components/asset-management/asset-management.component';
import { AssetAssignmentComponent } from './components/asset-assignment/asset-assignment.component';
import { AssetTrackingComponent } from './components/asset-tracking/asset-tracking.component';
import { EmployeeManagementComponent } from './components/employee-management/employee-management.component';
import { TicketManagementComponent } from './components/ticket-management/ticket-management.component';
import { EmployeeDetailsComponent } from './components/employee-details/employee-details.component';
import { authGuard } from './guards/auth.guard';

export const appRoutes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  { path: 'admin-dashboard', component: AdminDashboardComponent, canActivate: [authGuard] },
  { path: 'employee-dashboard', component: EmployeeDashboardComponent, canActivate: [authGuard] },
  { path: 'asset-management', component: AssetManagementComponent, canActivate: [authGuard] },
  { path: 'asset-assignment', component: AssetAssignmentComponent, canActivate: [authGuard] },
  { path: 'asset-tracking', component: AssetTrackingComponent, canActivate: [authGuard] },
  { path: 'employee-management', component: EmployeeManagementComponent, canActivate: [authGuard] },
  { path: 'employee-details/:id', component: EmployeeDetailsComponent, canActivate: [authGuard] },
  { path: 'ticket-management', component: TicketManagementComponent, canActivate: [authGuard] },
  { path: '**', redirectTo: 'login' }
];
