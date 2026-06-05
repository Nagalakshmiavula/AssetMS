import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface DashboardCounts {
    totalEmployees: number;
    totalAssets: number;
    assignedAssets: number;
    availableAssets: number;
    overdueAssets: number;
    lostAssets: number;
    openTickets: number;
}

@Injectable({ providedIn: 'root' })
export class DashboardService {
    private baseUrl = 'http://localhost:8080/dashboard';

    constructor(private http: HttpClient) { }

    getCounts(): Observable<DashboardCounts> {
        return this.http.get<DashboardCounts>(this.baseUrl + '/counts');
    }
}
