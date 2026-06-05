import { Asset } from './asset.model';
import { Employee } from './employee.model';

export interface Ticket {
  ticketId: number;
  employee: Employee;
  asset: Asset;
  issueType: string;
  issueDescription: string;
  ticketStatus: string;
  createdDate: string;
}
