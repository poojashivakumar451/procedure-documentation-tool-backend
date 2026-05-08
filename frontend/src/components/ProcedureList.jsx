import React, { useState, useEffect } from 'react';
import { Package, AlertCircle, Plus, ChevronRight } from 'lucide-react';

const ProcedureList = ({ searchQuery = "" }) => {
  const [procedures, setProcedures] = useState([]);
  const [filteredProcedures, setFilteredProcedures] = useState([]);
  const [filterStatus, setFilterStatus] = useState("ALL");
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    // Simulated fetch to mimic backend sync
    setTimeout(() => {
      const data = [
        { id: 1, title: "Standard Operating Procedure 1", description: "Detailed guidelines and steps for procedure 1. This document ensures compliance and safety across all departments.", status: "ACTIVE", category: "Operations" },
        { id: 2, title: "Safety Protocol 2", description: "Mandatory safety checks for high-voltage environments and chemical storage units.", status: "DRAFT", category: "Safety" },
        { id: 3, title: "Emergency Response Plan", description: "Step-by-step instructions for building evacuation and first-aid response during crises.", status: "ACTIVE", category: "Safety" },
        { id: 4, title: "IT Asset Management", description: "Guidelines for tracking, securing, and auditing all company hardware and software licenses.", status: "ACTIVE", category: "Operations" },
        { id: 5, title: "Employee Onboarding", description: "Standard steps for introducing new hires to the company culture and systems.", status: "DRAFT", category: "HR" }
      ];
      setProcedures(data);
      setFilteredProcedures(data);
      setLoading(false);
    }, 800);
  }, []);

  useEffect(() => {
    let result = procedures;
    if (searchQuery) {
      result = result.filter(p => p.title.toLowerCase().includes(searchQuery.toLowerCase()) || p.description.toLowerCase().includes(searchQuery.toLowerCase()));
    }
    if (filterStatus !== "ALL") {
      result = result.filter(p => p.status === filterStatus);
    }
    setFilteredProcedures(result);
  }, [searchQuery, filterStatus, procedures]);


  if (loading) {
    return (
      <div className="grid">
        {[1, 2, 3, 4, 5, 6].map((i) => (
          <div key={i} className="glass-card h-48 skeleton"></div>
        ))}
      </div>
    );
  }

  return (
    <>
      <div className="filter-bar">
        <span className="p-muted">Filter by Status:</span>
        <select 
          className="filter-select"
          value={filterStatus}
          onChange={(e) => setFilterStatus(e.target.value)}
        >
          <option value="ALL">All Procedures</option>
          <option value="ACTIVE">Active Only</option>
          <option value="DRAFT">Drafts Only</option>
        </select>
      </div>

      <div className="grid">
        {filteredProcedures.length === 0 ? (
          <div className="empty-state">
            <Package size={64} className="icon-muted" />
            <h3 className="h2 text-muted">No Results Found</h3>
            <p className="p-muted">Adjust your search or filter to see more records.</p>
          </div>
        ) : (
          filteredProcedures.map((p) => (
            <div key={p.id} className="glass-card card-animate">
              <div className="card-content">
                <div className="card-meta">
                  <span className={`badge ${p.status === 'ACTIVE' ? 'badge-active' : 'badge-draft'}`}>
                    {p.status || 'ACTIVE'}
                  </span>
                  <span className="category-tag">{p.category}</span>
                </div>
                <h3 className="card-title">{p.title}</h3>
                <p className="card-description">{p.description}</p>
              </div>
              <div className="card-footer">
                <button className="btn-link">
                  View Details
                  <ChevronRight size={16} />
                </button>
              </div>
            </div>
          ))
        )}
      </div>

      <style>{`
        .filter-bar {
          display: flex;
          align-items: center;
          gap: 1rem;
          margin-bottom: 2rem;
        }
        .filter-select {
          background: white;
          border: 1px solid var(--border);
          padding: 0.5rem 1rem;
          border-radius: 8px;
          font-weight: 600;
          outline: none;
          cursor: pointer;
        }
        .filter-select:focus { border-color: var(--primary); }
        .card-meta { display: flex; gap: 0.5rem; align-items: center; }
        .category-tag { font-size: 0.75rem; color: var(--text-muted); font-weight: 500; }


      <style>{`
        .empty-state {
          grid-column: 1 / -1;
          display: flex;
          flex-direction: column;
          align-items: center;
          justify-content: center;
          padding: 5rem 0;
          text-align: center;
        }
        .icon-muted { color: #cbd5e1; margin-bottom: 1.5rem; }
        .card-animate {
          display: flex;
          flex-direction: column;
          justify-content: space-between;
        }
        .card-title {
          font-size: 1.1rem;
          font-weight: 700;
          margin: 0.75rem 0;
          color: var(--primary);
        }
        .card-description {
          font-size: 0.9rem;
          color: var(--text-muted);
          display: -webkit-box;
          -webkit-line-clamp: 3;
          -webkit-box-orient: vertical;
          overflow: hidden;
        }
        .card-footer {
          margin-top: 1.5rem;
          padding-top: 1rem;
          border-top: 1px solid #f1f5f9;
        }
        .btn-link {
          background: none;
          border: none;
          color: var(--primary);
          font-weight: 600;
          font-size: 0.9rem;
          cursor: pointer;
          display: flex;
          align-items: center;
          gap: 0.25rem;
        }
        .h-48 { height: 12rem; }
      `}</style>
    </div>
  );
};

export default ProcedureList;

