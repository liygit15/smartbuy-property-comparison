import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { BuyerProfile, PriorityMode } from '../types/types';
import { api } from '../services/api';
import './BuyerProfileSetup.css';

const BuyerProfileSetup: React.FC = () => {
    const navigate = useNavigate();
    const [loading, setLoading] = useState(false);
    const [formData, setFormData] = useState<BuyerProfile>({
        maxPrice: 500000,
        maxMonthlyPayment: undefined,
        minBedrooms: 3,
        minBathrooms: 2,
        needsSchool: false,
        priorityMode: PriorityMode.BALANCED,
    });

    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault();
        setLoading(true);

        try {
            const profile = await api.createBuyerProfile(formData);
            // Store profile ID in localStorage for subsequent pages
            localStorage.setItem('profileId', profile.id!.toString());
            navigate('/add-house');
        } catch (error) {
            console.error('Error creating profile:', error);
            alert('Failed to create profile. Please try again.');
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="container">
            <div className="profile-setup">
                <div className="header">
                    <h1>🏡 SmartBuy</h1>
                    <p className="subtitle">Tell us about your ideal home</p>
                </div>

                <form onSubmit={handleSubmit} className="profile-form">
                    <div className="card">
                        <h2>Budget & Financing</h2>

                        <div className="form-group">
                            <label className="form-label">Maximum Property Price *</label>
                            <input
                                type="number"
                                className="form-input"
                                value={formData.maxPrice}
                                onChange={(e) => setFormData({ ...formData, maxPrice: Number(e.target.value) })}
                                required
                                min="0"
                                step="10000"
                            />
                        </div>

                        <div className="form-group">
                            <label className="form-label">Maximum Monthly Payment (Optional)</label>
                            <input
                                type="number"
                                className="form-input"
                                value={formData.maxMonthlyPayment || ''}
                                onChange={(e) => setFormData({
                                    ...formData,
                                    maxMonthlyPayment: e.target.value ? Number(e.target.value) : undefined
                                })}
                                min="0"
                                step="100"
                                placeholder="Leave blank if not applicable"
                            />
                        </div>
                    </div>

                    <div className="card">
                        <h2>Space Requirements</h2>

                        <div className="grid grid-2">
                            <div className="form-group">
                                <label className="form-label">Minimum Bedrooms *</label>
                                <select
                                    className="form-select"
                                    value={formData.minBedrooms}
                                    onChange={(e) => setFormData({ ...formData, minBedrooms: Number(e.target.value) })}
                                    required
                                >
                                    {[1, 2, 3, 4, 5, 6].map(num => (
                                        <option key={num} value={num}>{num}</option>
                                    ))}
                                </select>
                            </div>

                            <div className="form-group">
                                <label className="form-label">Minimum Bathrooms *</label>
                                <select
                                    className="form-select"
                                    value={formData.minBathrooms}
                                    onChange={(e) => setFormData({ ...formData, minBathrooms: Number(e.target.value) })}
                                    required
                                >
                                    {[1, 2, 3, 4, 5].map(num => (
                                        <option key={num} value={num}>{num}</option>
                                    ))}
                                </select>
                            </div>
                        </div>
                    </div>

                    <div className="card">
                        <h2>Preferences</h2>

                        <div className="form-group">
                            <label className="form-label">Do you need access to good schools?</label>
                            <div className="radio-group">
                                <label className="radio-label">
                                    <input
                                        type="radio"
                                        name="needsSchool"
                                        checked={formData.needsSchool}
                                        onChange={() => setFormData({ ...formData, needsSchool: true })}
                                    />
                                    <span>Yes</span>
                                </label>
                                <label className="radio-label">
                                    <input
                                        type="radio"
                                        name="needsSchool"
                                        checked={!formData.needsSchool}
                                        onChange={() => setFormData({ ...formData, needsSchool: false })}
                                    />
                                    <span>No</span>
                                </label>
                            </div>
                        </div>

                        <div className="form-group">
                            <label className="form-label">Priority Mode *</label>
                            <select
                                className="form-select"
                                value={formData.priorityMode}
                                onChange={(e) => setFormData({ ...formData, priorityMode: e.target.value as PriorityMode })}
                                required
                            >
                                <option value={PriorityMode.BALANCED}>Balanced - Even weight across all factors</option>
                                <option value={PriorityMode.BUDGET_DRIVEN}>Budget Driven - Prioritize price</option>
                                <option value={PriorityMode.SAFETY_FIRST}>Safety First - Prioritize low crime</option>
                                <option value={PriorityMode.EDUCATION_FIRST}>Education First - Prioritize schools</option>
                            </select>
                            <p className="help-text">This determines how properties will be scored</p>
                        </div>
                    </div>

                    <button type="submit" className="btn btn-primary btn-large" disabled={loading}>
                        {loading ? <span className="loading"></span> : 'Continue to Add Properties'}
                    </button>
                </form>
            </div>
        </div>
    );
};

export default BuyerProfileSetup;
