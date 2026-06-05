import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Employee } from '../models/employee.model';

@Injectable({ providedIn: 'root' })
export class EmployeeService {
  private baseUrl = 'http://localhost:8080/employees';

  constructor(private http: HttpClient) { }

  getEmployees(): Observable<Employee[]> {
    return this.http.get<Employee[]>(this.baseUrl);
  }

  deleteEmployee(id: number): Observable<string> {
    return this.http.delete(this.baseUrl + '/' + id, { responseType: 'text' });
  }

  getEmployeeDetails(id: number): Observable<any> {
    return this.http.get<any>(this.baseUrl + '/' + id + '/details');
  }
}
