import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Ticket } from '../models/ticket.model';

@Injectable({ providedIn: 'root' })
export class TicketService {
  private baseUrl = 'http://localhost:8080/tickets';

  constructor(private http: HttpClient) {}

  createTicket(data: any): Observable<string> {
    return this.http.post(this.baseUrl, data, { responseType: 'text' });
  }

  getTickets(): Observable<Ticket[]> {
    return this.http.get<Ticket[]>(this.baseUrl);
  }

  updateTicketStatus(id: number, ticketStatus: string): Observable<string> {
    return this.http.put(this.baseUrl + '/' + id, { ticketStatus }, { responseType: 'text' });
  }
}
