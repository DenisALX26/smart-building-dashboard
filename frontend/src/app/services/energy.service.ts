// frontend/src/app/services/energy.service.ts

import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Zone, EnergyConsumption } from '../models/energy.model';

@Injectable({
    providedIn: 'root'
})
export class EnergyService {

    private apiUrl = 'http://localhost:8080/api/v1/energy';

    constructor(private http: HttpClient) { }

    getZones(): Observable<Zone[]> {
        return this.http.get<Zone[]>(`${this.apiUrl}/zones`);
    }

    toggleZonePower(zoneId: number, powerState: boolean): Observable<Zone> {
        return this.http.put<Zone>(`${this.apiUrl}/zones/${zoneId}/toggle?powerState=${powerState}`, {});
    }

    getConsumption(zoneId: number): Observable<EnergyConsumption[]> {
        return this.http.get<EnergyConsumption[]>(`${this.apiUrl}/zones/${zoneId}/consumption`);
    }
}