import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EnergyService } from '../services/energy.service';
import { Zone } from '../models/energy.model';
import { NgChartsModule } from 'ng2-charts';
import { ChartConfiguration } from 'chart.js';
    
@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, NgChartsModule],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  zones: Zone[] = [];
  selectedZone: Zone | null = null;
  
  public lineChartData: ChartConfiguration<'line'>['data'] = {
    labels: [],
    datasets: [{ data: [], label: 'Consum (kWh)' }]
  };
  public lineChartOptions: ChartConfiguration<'line'>['options'] = { responsive: true };

  private energyService = inject(EnergyService);

  ngOnInit(): void {
    this.loadZones();
  }

  loadZones(): void {
    this.energyService.getZones().subscribe({
      next: (data) => this.zones = data,
      error: (err) => console.error('Eroare', err)
    });
  }

  togglePower(zone: Zone): void {
    const newState = !zone.poweredOn;
    this.energyService.toggleZonePower(zone.id, newState).subscribe({
      next: (updatedZone) => {
        const index = this.zones.findIndex(z => z.id === updatedZone.id);
        if (index !== -1) {
          this.zones[index] = updatedZone;
        }
      },
      error: (err) => console.error('Eroare', err)
    });
  }

  viewChart(zone: Zone): void {
    this.selectedZone = zone;
    this.energyService.getConsumption(zone.id).subscribe({
      next: (data) => {
        const labels = data.map(d => new Date(d.timestamp).toLocaleTimeString());
        const values = data.map(d => d.consumptionKwh);
        
        this.lineChartData = {
          labels: labels,
          datasets: [{ 
            data: values, 
            label: `Consum curent (kWh) - ${zone.name}`, 
            fill: true, 
            tension: 0.4,
            borderColor: '#005b9f', 
            backgroundColor: 'rgba(0, 91, 159, 0.2)' 
          }]
        };
      },
      error: (err) => console.error('Eroare la încărcarea consumului', err)
    });
  }
}