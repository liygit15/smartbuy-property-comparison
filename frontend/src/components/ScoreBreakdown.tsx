import React from 'react';
import { PropertyScore } from '../types/types';
import './ScoreBreakdown.css';

interface ScoreBreakdownProps {
    score: PropertyScore;
}

const ScoreBreakdown: React.FC<ScoreBreakdownProps> = ({ score }) => {
    const scores = [
        { label: 'Price Fit', value: score.priceScore, icon: '💰', color: '#3b82f6' },
        { label: 'Space Fit', value: score.spaceScore, icon: '🏠', color: '#10b981' },
        { label: 'Safety', value: score.crimeScore, icon: '🛡️', color: '#8b5cf6' },
        { label: 'Schools', value: score.schoolScore, icon: '🎓', color: '#f59e0b' },
    ];

    return (
        <div className="score-breakdown">
            {scores.map((item) => (
                <div key={item.label} className="score-item">
                    <div className="score-item-header">
                        <span className="score-icon">{item.icon}</span>
                        <span className="score-label">{item.label}</span>
                        <span className="score-number">{item.value.toFixed(0)}</span>
                    </div>
                    <div className="progress-bar">
                        <div
                            className="progress-fill"
                            style={{
                                width: `${item.value}%`,
                                background: item.color
                            }}
                        />
                    </div>
                </div>
            ))}
        </div>
    );
};

export default ScoreBreakdown;
