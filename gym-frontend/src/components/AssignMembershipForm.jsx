import { useState } from 'react';
import { postJson } from '../utils/api';
import { formatLocalDate, todayLocalDate } from '../utils/dates';

export default function AssignMembershipForm({ memberId, plans, onCreated }) {
  // All hooks first, before any early return (Rules of Hooks)
  const [open, setOpen] = useState(false);
  const [confirming, setConfirming] = useState(false);
  const [planId, setPlanId] = useState('');
  const [startDate, setStartDate] = useState(todayLocalDate());
  const [error, setError] = useState(null);
  const [saving, setSaving] = useState(false);

  function reset() {
    setOpen(false);
    setConfirming(false);
    setPlanId('');
    setStartDate(todayLocalDate());
    setError(null);
  }

  // Step 1 of 2: validate and show the summary. No request yet.
  function handleSubmit(e) {
    e.preventDefault();
    setError(null);
    if (!planId) {
      setError('Please choose a plan.');
      return;
    }
    if (!startDate) {
      setError('Please choose a start date.');
      return;
    }
    setConfirming(true);
  }

  // Step 2 of 2: the user explicitly confirmed, so now POST.
  async function handleConfirm() {
    setSaving(true);
    try {
      const saved = await postJson(
        `/api/members/${memberId}/memberships`,
        { planId: Number(planId), startDate }
      );
      onCreated(saved);
      reset();
    } catch (err) {
      setError(err.message);   // e.g. the 409 from Spring
      setConfirming(false);    // back to the form so the error is visible
    } finally {
      setSaving(false);
    }
  }

  // View 1: closed
  if (!open) {
    return (
      <button type="button" onClick={() => setOpen(true)}>
        Assign plan…
      </button>
    );
  }

  // View 2: confirmation summary
  if (confirming) {
    const plan = plans.find(p => p.id === Number(planId));
    return (
      <div className="confirm-box">
        <h3>Confirm new membership</h3>
        <p>
          Assign <strong>{plan.name}</strong> (${plan.price.toFixed(2)} for {plan.duration} month(s))
          starting <strong>{formatLocalDate(startDate)}</strong>?
        </p>
        <button type="button" onClick={handleConfirm} disabled={saving}>
          {saving ? 'Saving…' : 'Confirm'}
        </button>
        <button type="button" onClick={() => setConfirming(false)} disabled={saving}>
          Go back
        </button>
      </div>
    );
  }

  // View 3: the form
  return (
    <form onSubmit={handleSubmit}>
      <h3>Assign plan</h3>
      {error && <p className="error">{error}</p>}

      <label>
        Plan
        <select value={planId} onChange={e => setPlanId(e.target.value)}>
          <option value="">-- Choose a plan --</option>
          {plans.map(plan => (
            <option key={plan.id} value={plan.id}>
              {plan.name} — ${plan.price.toFixed(2)} / {plan.duration} month(s)
            </option>
          ))}
        </select>
      </label>

      <label>
        Start date
        <input type="date" value={startDate} onChange={e => setStartDate(e.target.value)} />
      </label>

      <button type="submit">Review</button>
      <button type="button" onClick={reset}>Cancel</button>
    </form>
  );
}
