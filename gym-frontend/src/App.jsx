import './App.css';
import { Routes, Route, Navigate, Link } from 'react-router';
import MemberPage from './pages/MemberPage';
import MemberDetailPage from './pages/MemberDetailPage';
import NewMemberPage from './pages/NewMemberPage';

function App() {
  return (
    <div>
      <h1>Gym Manager</h1>
      <nav>
        <Link to="/members">Members</Link>
        <Link to="/members/new">New Member</Link>
      </nav>

      <Routes>
        <Route path="/" element={<Navigate to="/members" replace />} />
        <Route path="/members" element={<MemberPage />} />
        <Route path="*" element={<p>Page not found</p>} />
        <Route path="/members/new" element={<NewMemberPage />} />
        <Route path="/members/:id" element={<MemberDetailPage />} />

      </Routes>
    </div>
  );
}

export default App;
