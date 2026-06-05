import { Asset } from './asset.model';
import { Employee } from './employee.model';

export interface Allocation {
  allocationId: number;
  employee: Employee;
  asset: Asset;
  allocatedDate: string;
  returnDeadline: string;
  returnedDate: string | null;
  allocationStatus: string;
}
