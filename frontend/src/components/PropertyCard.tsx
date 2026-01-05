import React from 'react';
import { Property, PropertyScore } from '../types/types';
import ScoreBreakdown from './ScoreBreakdown';
import './PropertyCard.css';

interface PropertyCardProps {
    property: Property;
    score: PropertyScore | null;
    rank?: number;
    onDelete: () => void;
}

const PropertyCard: React.FC<PropertyCardProps> = ({ property, score, rank, onDelete }) => {
    const getScoreColor = (totalScore: number) => {
        if (totalScore >= 80) return 'excellent';
        if (totalScore >= 60) return 'good';
        if (totalScore >= 40) return 'fair';
        return 'poor';
    };

    const formatCurrency = (value?: number) => {
        if (!value) return 'N/A';
        return `$${value.toLocaleString()}`;
    };

    const formatNumber = (value?: number) => {
        if (!value) return 'N/A';
        return value.toLocaleString();
    };

    return (
        <div className={`property-card ${score?.isDealBreaker ? 'deal-breaker' : ''}`}>
            {rank && (
                <div className="rank-badge">
                    {rank === 1 && '🥇'}
                    {rank === 2 && '🥈'}
                    {rank === 3 && '🥉'}
                    {rank > 3 && `#${rank}`}
                </div>
            )}

            <div className="property-header">
                <h3 className="property-address">{property.address}</h3>
                {score && (
                    <div className={`total-score ${getScoreColor(score.totalScore)}`}>
                        <div className="score-value">{score.totalScore.toFixed(1)}</div>
                        <div className="score-label">Total Score</div>
                    </div>
                )}
            </div>

            {score?.isDealBreaker && (
                <div className="deal-breaker-warning">
                    ⚠️ Deal Breaker: Score capped at 40
                </div>
            )}

            <div className="property-details">
                <div className="detail-item">
                    <span className="detail-icon">🏠</span>
                    <span className="detail-label">Type:</span>
                    <span className="detail-value">{property.propertyType || 'N/A'}</span>
                </div>
                <div className="detail-item">
                    <span className="detail-icon">🛏️</span>
                    <span className="detail-label">Beds:</span>
                    <span className="detail-value">{property.bedrooms || 'N/A'}</span>
                </div>
                <div className="detail-item">
                    <span className="detail-icon">🚿</span>
                    <span className="detail-label">Baths:</span>
                    <span className="detail-value">{property.bathrooms || 'N/A'}</span>
                </div>
                <div className="detail-item">
                    <span className="detail-icon">📏</span>
                    <span className="detail-label">Sq Ft:</span>
                    <span className="detail-value">{formatNumber(property.squareFeet)}</span>
                </div>
                <div className="detail-item">
                    <span className="detail-icon">💰</span>
                    <span className="detail-label">Value:</span>
                    <span className="detail-value">{formatCurrency(property.avmValue)}</span>
                </div>
                <div className="detail-item">
                    <span className="detail-icon">🚨</span>
                    <span className="detail-label">Crime:</span>
                    <span className="detail-value">{property.crimeIndex || 'N/A'}</span>
                </div>
            </div>

            {score && (
                <div className="score-section">
                    <h4>Score Breakdown</h4>
                    <ScoreBreakdown score={score} />

                    {score.explanation && (
                        <details className="explanation">
                            <summary>View Detailed Explanation</summary>
                            <pre className="explanation-text">{score.explanation}</pre>
                        </details>
                    )}
                </div>
            )}

            <button
                className="btn btn-danger delete-btn"
                onClick={onDelete}
            >
                Remove Property
            </button>
        </div>
    );
};

export default PropertyCard;
