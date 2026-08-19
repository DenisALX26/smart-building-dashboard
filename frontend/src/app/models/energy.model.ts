export interface Zone {
    id: number;
    name: string;
    category: string;
    poweredOn: boolean;
}

export interface EnergyConsumption {
    id: number;
    zone: Zone;
    timestamp: string;
    consumptionKwh: number;
}