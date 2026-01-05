import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { api } from '../services/api';
import './AddHouse.css';

const AddHouse: React.FC = () => {
    const navigate = useNavigate();
    const [address, setAddress] = useState('');
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');

    const profileId = localStorage.getItem('profileId');

    const handleAddProperty = async (e: React.FormEvent) => {
        e.preventDefault();

        if (!profileId) {
            alert('Profile not found. Please start over.');
            navigate('/');
            return;
        }

        setLoading(true);
        setError('');

        try {
            await api.addProperty({
                profileId: Number(profileId),
                address: address.trim(),
            });

            setAddress('');
            alert('Property added successfully!');
        } catch (err: any) {
            console.error('Error adding property:', err);
            setError(err.response?.data?.message || 'Failed to add property. Please check the address and try again.');
        } finally {
            setLoading(false);
        }
    };

    const goToDashboard = () => {
        navigate('/dashboard');
    };

    return (
        <div className="container">
            <div className="add-house">
                <div className="header">
                    <h1>Add Properties to Compare</h1>
                    <p className="subtitle">Enter property addresses to get started</p>
                </div>

                <div className="card main-card">
                    <form onSubmit={handleAddProperty} className="add-form">
                        <div className="form-group">
                            <label className="form-label">Property Address</label>
                            <input
                                type="text"
                                className="form-input address-input"
                                value={address}
                                onChange={(e) => setAddress(e.target.value)}
                                placeholder="e.g., 123 Main St, San Francisco, CA 94102"
                                required
                            />
                            {error && <p className="error-text">{error}</p>}
                        </div>

                        <div className="button-group">
                            <button
                                type="submit"
                                className="btn btn-primary"
                                disabled={loading || !address.trim()}
                            >
                                {loading ? <span className="loading"></span> : '+ Add Property'}
                            </button>

                            <button
                                type="button"
                                className="btn btn-secondary"
                                onClick={goToDashboard}
                            >
                                View Comparison Dashboard →
                            </button>
                        </div>
                    </form>

                    <div className="info-box">
                        <h3>💡 Tips</h3>
                        <ul>
                            <li>Enter the complete address including city and state</li>
                            <li>Add at least 2-3 properties for meaningful comparison</li>
                            <li>Properties will be automatically scored based on your preferences</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    );
};

export default AddHouse;
