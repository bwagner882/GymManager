import { useState } from 'react';
import { useNavigate, Link } from 'react-router';
import { postJson } from '../utils/api';

const EMPTY_FORM = {
  firstName: '', lastName: '', email: '',
  address: '', phoneNumber: '', dateOfBirth: '',
};

export default function NewMemberPage() {
  const [form, setForm] = useState(EMPTY_FORM);
  const [error, setError] = useState(null);
  const [saving, setSaving] = useState(false);
  const navigate = useNavigate();

  function handleChange(e) {
    const { name, value } = e.target;
    setForm(prev => ({ ...prev, [name]: value }));
  }

  async function handleSubmit(e) {
    e.preventDefault();
    setError(null);

    if (Object.values(form).some(v => v.trim() === '')) {
      setError('All fields are required.');
      return;
    }
    if (!form.email.includes('@')) {
      setError('Please enter a valid email address.');
      return;
    }

    setSaving(true);
    try {
      const saved = await postJson('/api/members', form);
      navigate(`/members/${saved.id}`)
    } catch (err) {
      setError(err.message);
    } finally {
      setSaving(false);
    }
  }

  return (
    <div>
      <Link to="/members">← Back to members</Link>
      <h2>Add member</h2>

      {error && <p className="error">{error}</p>}

      <form onSubmit={handleSubmit}>
    
        <label>
          First name
          <input name="firstName" value={form.firstName} onChange={handleChange} />
        </label>
        {/* TODO: the other 5 fields the same way.
                  email → type="email", dateOfBirth → type="date", phoneNumber → type="tel" */}
        <label>
          Last name
          <input name="lastName" value={form.lastName} onChange={handleChange} />
        </label>
        <label>
          Email
          <input name="email" type="email" value={form.email} onChange={handleChange} />
        </label>
        <label>
          Address
          <input name="address" value={form.address} onChange={handleChange} />
        </label>
        <label>
          Phone number
          <input name="phoneNumber" type="tel" value={form.phoneNumber} onChange={handleChange} />
        </label>
        <label>
          Date of birth
          <input name="dateOfBirth" type="date" value={form.dateOfBirth} onChange={handleChange} />
        </label>

        <button type="submit" disabled={saving}>
          {saving ? 'Saving…' : 'Save'}
        </button>
      </form>
    </div>
  );
}


