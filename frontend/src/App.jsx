import React from 'react';
import ErrorBoundary from './components/ErrorBoundary';
import ProcedureList from './components/ProcedureList';
import { Search, User as UserIcon, Bell, Menu, Plus } from 'lucide-react';

function App() {
  const [search, setSearch] = React.useState("");
  const [showModal, setShowModal] = React.useState(false);
  const [newTitle, setNewTitle] = React.useState("");
  const [newDesc, setNewDesc] = React.useState("");

  const handleCreate = (e) => {
    e.preventDefault();
    alert(`Success: Procedure "${newTitle}" created! (Demo Mock)`);
    setShowModal(false);
    setNewTitle("");
    setNewDesc("");
  };

  return (
    <ErrorBoundary>
      <div className="app-container">
        {/* Header */}
        <header className="header">
          <div className="header-left">
            <button className="btn-icon md-hide">
              <Menu size={24} />
            </button>
            <div className="logo-box">T</div>
            <h1 className="h1 md-show">Tool-32</h1>
          </div>

          <div className="search-bar">
            <Search className="search-icon" size={18} />
            <input 
              type="text" 
              placeholder="Search procedures..." 
              className="search-input"
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
          </div>

          <div className="header-right">
            <button className="btn-icon">
              <Bell size={20} />
            </button>
            <button className="btn-icon">
              <UserIcon size={20} />
            </button>
          </div>
        </header>

        {/* Main Content */}
        <main className="container">
          {/* Dashboard KPIs */}
          <div className="kpi-grid">
            <div className="kpi-card">
              <span className="kpi-label">Total Procedures</span>
              <span className="kpi-value">30</span>
            </div>
            <div className="kpi-card">
              <span className="kpi-label">Active</span>
              <span className="kpi-value text-success">22</span>
            </div>
            <div className="kpi-card">
              <span className="kpi-label">Draft</span>
              <span className="kpi-value text-warning">8</span>
            </div>
            <div className="kpi-card">
              <span className="kpi-label">Audit Log</span>
              <span className="kpi-value text-primary">100%</span>
            </div>
          </div>

          <div className="content-header">
            <div className="title-group">
              <h2 className="h2">Procedure Documentation</h2>
              <p className="p-muted">Live synchronization with JPA Audit Logs enabled.</p>
            </div>
            <div className="action-group">
              <button className="btn-secondary" onClick={() => alert('CSV Export Started...')}>
                <Menu size={18} />
                <span>Export CSV</span>
              </button>
              <button className="btn-primary" onClick={() => setShowModal(true)}>
                <Plus size={18} />
                <span>Create New</span>
              </button>
            </div>
          </div>

          <ProcedureList searchQuery={search} />
        </main>

        {/* Create Modal */}
        {showModal && (
          <div className="modal-overlay">
            <div className="modal-content glass-card">
              <h2 className="h2 mb-16">Create New Procedure</h2>
              <form onSubmit={handleCreate}>
                <div className="form-group">
                  <label>Title</label>
                  <input 
                    type="text" 
                    required 
                    className="search-input w-full" 
                    value={newTitle}
                    onChange={(e) => setNewTitle(e.target.value)}
                  />
                </div>
                <div className="form-group">
                  <label>Description</label>
                  <textarea 
                    required 
                    className="search-input w-full h-32 py-8" 
                    value={newDesc}
                    onChange={(e) => setNewDesc(e.target.value)}
                  />
                </div>
                <div className="modal-actions">
                  <button type="button" className="btn-secondary" onClick={() => setShowModal(false)}>Cancel</button>
                  <button type="submit" className="btn-primary">Save Procedure</button>
                </div>
              </form>
            </div>
          </div>
        )}
      </div>



      <style>{`
        .kpi-grid {
          display: grid;
          grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
          gap: 1.5rem;
          margin-bottom: 2.5rem;
        }
        .kpi-card {
          background: white;
          padding: 1.5rem;
          border-radius: 12px;
          border: 1px solid var(--border);
          display: flex;
          flex-direction: column;
          gap: 0.5rem;
        }
        .kpi-label { font-size: 0.85rem; color: var(--text-muted); font-weight: 600; text-transform: uppercase; }
        .kpi-value { font-size: 1.75rem; font-weight: 800; color: var(--primary); }
        .text-success { color: #166534; }
        .text-warning { color: #854d0e; }
        .text-primary { color: var(--primary); }
        
        .action-group { display: flex; gap: 1rem; }
        .btn-secondary {
          background: white;
          color: var(--text-main);
          border: 1px solid var(--border);
          min-height: var(--touch-target);
          padding: 0 1.25rem;
          border-radius: 8px;
          font-weight: 600;
          cursor: pointer;
          display: inline-flex;
          align-items: center;
          justify-content: center;
          gap: 0.5rem;
          transition: all 0.2s;
        }
        .btn-secondary:hover { background: #f8fafc; border-color: var(--text-muted); }

        .modal-overlay {
          position: fixed;
          top: 0; left: 0; right: 0; bottom: 0;
          background: rgba(15, 23, 42, 0.4);
          backdrop-filter: blur(4px);
          display: flex;
          align-items: center;
          justify-content: center;
          z-index: 1000;
          padding: 1.5rem;
        }
        .modal-content {
          width: 100%;
          max-width: 500px;
          padding: 2rem;
        }
        .form-group { margin-bottom: 1.25rem; }
        .form-group label { display: block; font-size: 0.85rem; font-weight: 600; margin-bottom: 0.5rem; }
        .modal-actions { display: flex; justify-content: flex-end; gap: 1rem; margin-top: 2rem; }
        
        .w-full { width: 100%; }
        .h-32 { height: 8rem; }
        .py-8 { padding-top: 0.5rem; padding-bottom: 0.5rem; }
        .mb-16 { margin-bottom: 1rem; }

        .md-hide { display: none; }

        @media (max-width: 768px) {
          .md-hide { display: flex; }
          .md-show { display: none; }
          .search-bar { margin: 0 1rem; }
        }
        .logo-box {
          width: 40px;
          height: 40px;
          background: var(--primary);
          border-radius: 8px;
          display: flex;
          align-items: center;
          justify-content: center;
          color: white;
          font-weight: 800;
          font-size: 1.25rem;
        }
        .search-icon {
          position: absolute;
          left: 12px;
          top: 50%;
          transform: translateY(-50%);
          color: var(--text-muted);
        }
        .content-header {
          display: flex;
          justify-content: space-between;
          align-items: flex-end;
          margin-bottom: 2.5rem;
          gap: 1rem;
        }
        @media (max-width: 640px) {
          .content-header {
            flex-direction: column;
            align-items: stretch;
          }
        }
      `}</style>
    </ErrorBoundary>
  );
}

export default App;

