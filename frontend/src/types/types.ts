export interface BuyerProfile {
    id?: number;
    maxPrice: number;
    maxMonthlyPayment?: number;
    minBedrooms: number;
    minBathrooms: number;
    needsSchool: boolean;
    priorityMode: PriorityMode;
}

export enum PriorityMode {
    BALANCED = 'BALANCED',
    BUDGET_DRIVEN = 'BUDGET_DRIVEN',
    SAFETY_FIRST = 'SAFETY_FIRST',
    EDUCATION_FIRST = 'EDUCATION_FIRST'
}

export interface Property {
    id?: number;
    profileId: number;
    address: string;
    attomId?: string;
    geoIdV4?: string;
    bedrooms?: number;
    bathrooms?: number;
    squareFeet?: number;
    propertyType?: string;
    avmValue?: number;
    schoolRating?: number;
    crimeIndex?: number;
}

export interface PropertyScore {
    id?: number;
    propertyId: number;
    totalScore: number;
    priceScore: number;
    spaceScore: number;
    crimeScore: number;
    schoolScore: number;
    explanation?: string;
    isDealBreaker?: boolean;
}

export interface PropertyWithScore {
    property: Property;
    score: PropertyScore | null;
}

export interface AddPropertyRequest {
    profileId: number;
    address: string;
}
