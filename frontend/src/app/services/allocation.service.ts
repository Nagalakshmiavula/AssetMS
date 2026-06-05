import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Allocation } from '../models/allocation.model';

@Injectable({ providedIn: 'root' })
export class AllocationService {
  private baseUrl = 'http://localhost:8080/allocations';

  constructor(private http: HttpClient) { }

  assignAsset(data: any): Observable<string> {
    return this.http.post(this.baseUrl, data, { responseType: 'text' });
  }

  getAllocations(): Observable<Allocation[]> {
    return this.http.get<Allocation[]>(this.baseUrl);
  }

  getOverdueAllocations(): Observable<Allocation[]> {
    return this.http.get<Allocation[]>(this.baseUrl + '/overdue');
  }

  getEmployeeHistory(empId: number): Observable<Allocation[]> {
    return this.http.get<Allocation[]>(this.baseUrl + '/employee/' + empId);
  }

  unassignAsset(allocationId: number): Observable<string> {
    return this.http.put(this.baseUrl + '/' + allocationId + '/unassign', {}, { responseType: 'text' });
  }
}
