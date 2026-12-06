export interface Property {
  propertyId?: number;
  propertyCode: string;
  propertyName: string;
  propertyType: string;
  address: string;
  city: string;
  managerName: string;
  active: boolean;
}

export interface RentalUnit {
  unitId?: number;
  property?: Property;
  propertyId?: number;
  unitNumber: string;
  floor: number;
  bedrooms: number;
  monthlyRent: number;
  unitStatus: string;
}

export interface Tenant {
  tenantId?: number;
  tenantCode: string;
  fullName: string;
  phone: string;
  email: string;
  currentAddress: string;
}

export interface Lease {
  leaseId?: number;
  leaseNumber: string;
  unit?: RentalUnit;
  unitId?: number;
  tenant?: Tenant;
  tenantId?: number;
  startDate: string;
  endDate: string;
  monthlyRent: number;
  depositAmount: number;
  leaseStatus: string;
}

export interface MaintenanceRequest {
  requestId?: number;
  unit?: RentalUnit;
  unitId?: number;
  tenant?: Tenant;
  tenantId?: number;
  requestDate?: string;
  issueCategory: string;
  description: string;
  priority: string;
  status: string;
  resolutionNotes?: string;
}