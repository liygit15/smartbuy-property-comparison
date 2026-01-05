import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import BuyerProfileSetup from './pages/BuyerProfileSetup';
import AddHouse from './pages/AddHouse';
import ComparisonDashboard from './pages/ComparisonDashboard';
import './App.css';

const App: React.FC = () => {
    return (
        <Router>
            <div className="app">
                <Routes>
                    <Route path="/" element={<BuyerProfileSetup />} />
                    <Route path="/add-house" element={<AddHouse />} />
                    <Route path="/dashboard" element={<ComparisonDashboard />} />
                </Routes>
            </div>
        </Router>
    );
};

export default App;
