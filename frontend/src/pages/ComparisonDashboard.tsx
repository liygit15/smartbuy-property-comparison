import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { PropertyWithScore } from '../types/types';
import { api } from '../services/api';
import PropertyCard from '../components/PropertyCard';
import './ComparisonDashboard.css';

const ComparisonDashboard: React.FC = () => {
    const navigate = useNavigate();
    const [properties, setProperties] = useState<PropertyWithScore[]>([]);
    const [loading, setLoading] = useState(true);
    const [sortBy, setSortBy] = useState<'score' | 'price' | 'sqft'>('score');

    const profileId = localStorage.getItem('profileId');

    useEffect(() => {
        if (!profileId) {
            navigate('/');
            return;
        }

        loadProperties();
    }, [profileId]);

    const loadProperties = async () => {
        try {
            setLoading(true);
            const data = await api.getRankedProperties(Number(profileId));
            setProperties(data);
        } catch (error) {
            console.error('Error loading properties:', error);
        } finally {
            setLoading(false);
        }
    };

    const handleDelete = async (propertyId: number) => {
        if (!window.confirm('Are you sure you want to remove this property?')) {
            return;
        }

        try {
            await api.deleteProperty(propertyId);
            await loadProperties(); // Reload to get updated scores
        } catch (error) {
            console.error('Error deleting property:', error);
            alert('Failed to delete property');
        }
    };

    const sortedProperties = [...properties].sort((a, b) => {
        switch (sortBy) {
            case 'price':
                return (a.property.avmValue || 0) - (b.property.avmValue || 0);
            case 'sqft':
                return (b.property.squareFeet || 0) - (a.property.squareFeet || 0);
            case 'score':
            default:
                return (b.score?.totalScore || 0) - (a.score?.totalScore || 0);
        }
    });

    if (loading) {
        return (
            <div className="container">
                <div className="loading-container">
                    <div className="loading"></div>
                    <p>Loading properties...</p>
                </div>
            </div>
        );
    }

    return (
        <div className="container">
            <div className="dashboard">
                <div className="dashboard-header">
                    <div>
                        <h1>Property Comparison Dashboard</h1>
                        <p className="subtitle">Compare and rank your property options</p>
                    </div>
                    <button
                        className="btn btn-primary"
                        onClick={() => navigate('/add-house')}
                    >
                        + Add More Properties
                    </button>
                </div>

                {properties.length === 0 ? (
                    <div className="empty-state">
                        <div className="empty-icon">🏠</div>
                        <h2>No Properties Added Yet</h2>
                        <p>Start by adding some properties to compare</p>
                        <button
                            className="btn btn-primary"
                            onClick={() => navigate('/add-house')}
                        >
                            Add Your First Property
                        </button>
                    </div>
                ) : (
                    <>
                        <div className="controls">
                            <div className="sort-controls">
                                <label>Sort by:</label>
                                <button
                                    className={`sort-btn ${sortBy === 'score' ? 'active' : ''}`}
                                    onClick={() => setSortBy('score')}
                                >
                                    🏆 Total Score
                                </button>
                                <button
                                    className={`sort-btn ${sortBy === 'price' ? 'active' : ''}`}
                                    onClick={() => setSortBy('price')}
                                >
                                    💰 Price
                                </button>
                                <button
                                    className={`sort-btn ${sortBy === 'sqft' ? 'active' : ''}`}
                                    onClick={() => setSortBy('sqft')}
                                >
                                    📏 Square Feet
                                </button>
                            </div>
                            <div className="property-count">
                                {properties.length} {properties.length === 1 ? 'Property' : 'Properties'}
                            </div>
                        </div>

                        <div className="properties-grid">
                            {sortedProperties.map((item, index) => (
                                <PropertyCard
                                    key={item.property.id}
                                    property={item.property}
                                    score={item.score}
                                    rank={sortBy === 'score' ? index + 1 : undefined}
                                    onDelete={() => handleDelete(item.property.id!)}
                                />
                            ))}
                        </div>
                    </>
                )}
            </div>
        </div>
    );
};

export default ComparisonDashboard;
