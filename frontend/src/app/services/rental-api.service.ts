import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {
  Property,
  RentalUnit,
  Tenant,
  Lease,
  MaintenanceRequest
} from '../models/rental.models';

@Injectable({
  providedIn: 'root'
})
export class RentalApiService {
  private http = inject(HttpClient);
  private baseUrl = 'http://localhost:8080/api';

  // Properties
  getProperties(): Observable<Property[]> {
    return this.http.get<Property[]>(`${this.baseUrl}/properties`);
  }
  createProperty(data: Property): Observable<Property> {
    return this.http.post<Property>(`${this.baseUrl}/properties`, data);
  }
  updateProperty(id: number, data: Property): Observable<Property> {
    return this.http.put<Property>(`${this.baseUrl}/properties/${id}`, data);
  }
  deleteProperty(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/properties/${id}`);
  }

  // Rental Units
  getUnits(): Observable<RentalUnit[]> {
    return this.http.get<RentalUnit[]>(`${this.baseUrl}/units`);
  }
  createUnit(data: RentalUnit): Observable<RentalUnit> {
    return this.http.post<RentalUnit>(`${this.baseUrl}/units`, data);
  }
  updateUnit(id: number, data: RentalUnit): Observable<RentalUnit> {
    return this.http.put<RentalUnit>(`${this.baseUrl}/units/${id}`, data);
  }
  deleteUnit(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/units/${id}`);
  }

  // Tenants
  getTenants(): Observable<Tenant[]> {
    return this.http.get<Tenant[]>(`${this.baseUrl}/tenants`);
  }
  createTenant(data: Tenant): Observable<Tenant> {
    return this.http.post<Tenant>(`${this.baseUrl}/tenants`, data);
  }
  updateTenant(id: number, data: Tenant): Observable<Tenant> {
    return this.http.put<Tenant>(`${this.baseUrl}/tenants/${id}`, data);
  }
  deleteTenant(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/tenants/${id}`);
  }

  // Leases
  getLeases(): Observable<Lease[]> {
    return this.http.get<Lease[]>(`${this.baseUrl}/leases`);
  }
  getExpiringLeases(): Observable<Lease[]> {
    return this.http.get<Lease[]>(`${this.baseUrl}/leases/expiring`);
  }
  createLease(data: Lease): Observable<Lease> {
    return this.http.post<Lease>(`${this.baseUrl}/leases`, data);
  }
  updateLease(id: number, data: Lease): Observable<Lease> {
    return this.http.put<Lease>(`${this.baseUrl}/leases/${id}`, data);
  }
  deleteLease(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/leases/${id}`);
  }

  // Maintenance Requests
  getMaintenanceRequests(): Observable<MaintenanceRequest[]> {
    return this.http.get<MaintenanceRequest[]>(`${this.baseUrl}/maintenance-requests`);
  }
  createMaintenanceRequest(data: MaintenanceRequest): Observable<MaintenanceRequest> {
    return this.http.post<MaintenanceRequest>(`${this.baseUrl}/maintenance-requests`, data);
  }
  updateMaintenanceRequest(id: number, data: MaintenanceRequest): Observable<MaintenanceRequest> {
    return this.http.put<MaintenanceRequest>(`${this.baseUrl}/maintenance-requests/${id}`, data);
  }
  deleteMaintenanceRequest(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/maintenance-requests/${id}`);
  }
}