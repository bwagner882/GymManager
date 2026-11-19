import { useState } from 'react';
import { postJson } from '../utils/api';
import { formatLocalDate } from '../utils/dates';

export default function MembershipItem({ memberId, membership, onCancelled }) {
  const [confirming, setConfirming] = useState(false);
  const [saving, setSaving] = useState(false);
  const [error, setError] = useState(null);

  const isActive = membership.status === 'ACTIVE';

  async function handleConfirmCancel() {
    setSaving(true);
    setError(null);
    try {
      const updated = await postJson(
        `/api/members/${memberId}/memberships/${membership.id}/cancel`
      );
      onCancelled(updated);
      setConfirming(false);
    } catch (err) {
      setError(err.message);
    } finally {
      setSaving(false);
    }
  }

  return (
    <li className={isActive ? 'membership' : 'membership membership-inactive'}>
      <p>
        <strong>{membership.planName}</strong> — {membership.status}
      </p>
      <p>
        {formatLocalDate(membership.startDate)} → {formatLocalDate(membership.endDate)}
      </p>

      {error && <p className="error">{error}</p>}

      {isActive && !confirming && (
        <button type="button" onClick={() => setConfirming(true)}>
          Cancel membership…
        </button>
      )}

      {isActive && confirming && (
        <div className="confirm-box">
          <p>
            Cancel <strong>{membership.planName}</strong>? This cannot be undone.
          </p>
          <button type="button" onClick={handleConfirmCancel} disabled={saving}>
            {saving ? 'Cancelling…' : 'Confirm cancel'}
          </button>
          <button type="button" onClick={() => setConfirming(false)} disabled={saving}>
            Keep membership
          </button>
        </div>
      )}
    </li>
  );
}
