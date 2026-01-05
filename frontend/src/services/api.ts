import axios from 'axios';
import { BuyerProfile, Property, PropertyWithScore, AddPropertyRequest } from '../types/types';

const API_BASE_URL = 'http://localhost:8080/api';

const apiClient = axios.create({
    baseURL: API_BASE_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

export const api = {
    // Buyer Profile APIs
    createBuyerProfile: async (profile: BuyerProfile): Promise<BuyerProfile> => {
        const response = await apiClient.post<BuyerProfile>('/buyer-profile', profile);
        return response.data;
    },

    getBuyerProfile: async (id: number): Promise<BuyerProfile> => {
        const response = await apiClient.get<BuyerProfile>(`/buyer-profile/${id}`);
        return response.data;
    },

    // Property APIs
    addProperty: async (request: AddPropertyRequest): Promise<Property> => {
        const response = await apiClient.post<Property>('/properties', request);
        return response.data;
    },

    getProperties: async (profileId: number): Promise<Property[]> => {
        const response = await apiClient.get<Property[]>(`/properties/${profileId}`);
        return response.data;
    },

    getRankedProperties: async (profileId: number): Promise<PropertyWithScore[]> => {
        const response = await apiClient.get<PropertyWithScore[]>(`/properties/${profileId}/ranked`);
        return response.data;
    },

    deleteProperty: async (id: number): Promise<void> => {
        await apiClient.delete(`/properties/${id}`);
    },
};
