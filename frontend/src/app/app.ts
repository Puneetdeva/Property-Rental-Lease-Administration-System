import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RentalApiService } from './services/rental-api.service';
import {
  Property,
  RentalUnit,
  Tenant,
  Lease,
  MaintenanceRequest
} from './models/rental.models';

type ActiveTab = 'properties' | 'units' | 'tenants' | 'leases' | 'maintenance';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {
  private api = inject(RentalApiService);

  activeTab = signal<ActiveTab>('properties');
  errorMessage = signal<string>('');
  successMessage = signal<string>('');

  properties = signal<Property[]>([]);
  units = signal<RentalUnit[]>([]);
  tenants = signal<Tenant[]>([]);
  leases = signal<Lease[]>([]);
  maintenanceRequests = signal<MaintenanceRequest[]>([]);

  // Form models
  newProperty: Property = {
    propertyCode: '',
    propertyName: '',
    propertyType: 'Apartment',
    address: '',
    city: '',
    managerName: '',
    active: true
  };

  newUnit: RentalUnit = {
    propertyId: 0,
    unitNumber: '',
    floor: 1,
    bedrooms: 2,
    monthlyRent: 1200,
    unitStatus: 'Vacant'
  };

  newTenant: Tenant = {
    tenantCode: '',
    fullName: '',
    phone: '',
    email: '',
    currentAddress: ''
  };

  newLease: Lease = {
    leaseNumber: '',
    unitId: 0,
    tenantId: 0,
    startDate: '',
    endDate: '',
    monthlyRent: 1200,
    depositAmount: 2400,
    leaseStatus: 'Active'
  };

  newMaintenance: MaintenanceRequest = {
    unitId: 0,
    tenantId: 0,
    issueCategory: 'Plumbing',
    description: '',
    priority: 'Medium',
    status: 'Open',
    resolutionNotes: ''
  };

  ngOnInit(): void {
    this.loadAllData();
  }

  setTab(tab: ActiveTab): void {
    this.activeTab.set(tab);
    this.clearMessages();
  }

  clearMessages(): void {
    this.errorMessage.set('');
    this.successMessage.set('');
  }

  loadAllData(): void {
    this.api.getProperties().subscribe({
      next: (data) => this.properties.set(data),
      error: (err) => this.handleError('Failed to load properties', err)
    });
    this.api.getUnits().subscribe({
      next: (data) => this.units.set(data),
      error: (err) => this.handleError('Failed to load units', err)
    });
    this.api.getTenants().subscribe({
      next: (data) => this.tenants.set(data),
      error: (err) => this.handleError('Failed to load tenants', err)
    });
    this.api.getLeases().subscribe({
      next: (data) => this.leases.set(data),
      error: (err) => this.handleError('Failed to load leases', err)
    });
    this.api.getMaintenanceRequests().subscribe({
      next: (data) => this.maintenanceRequests.set(data),
      error: (err) => this.handleError('Failed to load maintenance requests', err)
    });
  }

  // Properties CRUD
  addProperty(): void {
    this.clearMessages();
    this.api.createProperty(this.newProperty).subscribe({
      next: () => {
        this.successMessage.set('Property added successfully.');
        this.newProperty = {
          propertyCode: '',
          propertyName: '',
          propertyType: 'Apartment',
          address: '',
          city: '',
          managerName: '',
          active: true
        };
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not add property', err)
    });
  }

  removeProperty(id?: number): void {
    if (!id) return;
    this.api.deleteProperty(id).subscribe({
      next: () => {
        this.successMessage.set('Property deleted.');
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not delete property', err)
    });
  }

  // Units CRUD
  addUnit(): void {
    this.clearMessages();
    const payload: any = {
      ...this.newUnit,
      property: { propertyId: Number(this.newUnit.propertyId) }
    };
    this.api.createUnit(payload).subscribe({
      next: () => {
        this.successMessage.set('Rental unit added successfully.');
        this.newUnit = {
          propertyId: 0,
          unitNumber: '',
          floor: 1,
          bedrooms: 2,
          monthlyRent: 1200,
          unitStatus: 'Vacant'
        };
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not add unit', err)
    });
  }

  removeUnit(id?: number): void {
    if (!id) return;
    this.api.deleteUnit(id).subscribe({
      next: () => {
        this.successMessage.set('Rental unit deleted.');
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not delete unit', err)
    });
  }

  // Tenants CRUD
  addTenant(): void {
    this.clearMessages();
    this.api.createTenant(this.newTenant).subscribe({
      next: () => {
        this.successMessage.set('Tenant registered successfully.');
        this.newTenant = {
          tenantCode: '',
          fullName: '',
          phone: '',
          email: '',
          currentAddress: ''
        };
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not register tenant', err)
    });
  }

  removeTenant(id?: number): void {
    if (!id) return;
    this.api.deleteTenant(id).subscribe({
      next: () => {
        this.successMessage.set('Tenant removed.');
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not delete tenant', err)
    });
  }

  // Leases CRUD
  addLease(): void {
    this.clearMessages();
    const payload: any = {
      ...this.newLease,
      unit: { unitId: Number(this.newLease.unitId) },
      tenant: { tenantId: Number(this.newLease.tenantId) }
    };
    this.api.createLease(payload).subscribe({
      next: () => {
        this.successMessage.set('Lease created successfully.');
        this.newLease = {
          leaseNumber: '',
          unitId: 0,
          tenantId: 0,
          startDate: '',
          endDate: '',
          monthlyRent: 1200,
          depositAmount: 2400,
          leaseStatus: 'Active'
        };
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not create lease', err)
    });
  }

  removeLease(id?: number): void {
    if (!id) return;
    this.api.deleteLease(id).subscribe({
      next: () => {
        this.successMessage.set('Lease deleted.');
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not delete lease', err)
    });
  }

  // Maintenance CRUD
  addMaintenance(): void {
    this.clearMessages();
    const payload: any = {
      ...this.newMaintenance,
      unit: { unitId: Number(this.newMaintenance.unitId) },
      tenant: { tenantId: Number(this.newMaintenance.tenantId) }
    };
    this.api.createMaintenanceRequest(payload).subscribe({
      next: () => {
        this.successMessage.set('Maintenance request logged.');
        this.newMaintenance = {
          unitId: 0,
          tenantId: 0,
          issueCategory: 'Plumbing',
          description: '',
          priority: 'Medium',
          status: 'Open',
          resolutionNotes: ''
        };
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not submit maintenance request', err)
    });
  }

  resolveMaintenance(req: MaintenanceRequest): void {
    if (!req.requestId) return;
    const updated: any = {
      ...req,
      status: 'Resolved',
      resolutionNotes: req.resolutionNotes || 'Resolved by property management.'
    };
    this.api.updateMaintenanceRequest(req.requestId, updated).subscribe({
      next: () => {
        this.successMessage.set('Maintenance request marked as Resolved.');
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not update request', err)
    });
  }

  removeMaintenance(id?: number): void {
    if (!id) return;
    this.api.deleteMaintenanceRequest(id).subscribe({
      next: () => {
        this.successMessage.set('Maintenance request deleted.');
        this.loadAllData();
      },
      error: (err) => this.handleError('Could not delete request', err)
    });
  }

  private handleError(context: string, err: any): void {
    const detail = err?.error?.message || err?.message || 'Check backend console or CORS configuration.';
    this.errorMessage.set(`${context}: ${detail}`);
  }
}