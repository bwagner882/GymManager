import { useEffect, useState } from "react";
import { Link, useParams } from "react-router";
import { getJson } from "../utils/api";
import { formatLocalDate } from "../utils/dates";
import MemberCard from "../components/MemberCard";
import AssignMembershipForm from "../components/AssignMembershipForm";
import MembershipItem from "../components/MembershipItem";


export default function MemberDetailPage() {
    const { id } = useParams();
    const [member, setMember] = useState(null);
    const [memberships, setMemberships] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);
    const [plans, setPlans] = useState([]);

    function handleMembershipCreated(newMembership) {
        setMemberships(prev => [...prev, newMembership]);
    }
    function handleMembershipCancelled(updated) {
    setMemberships(prev => prev.map(m => (m.id === updated.id ? updated : m)));
}

const hasActive = memberships.some(m => m.status === 'ACTIVE');


    useEffect(() => {
        let ignore = false;

        async function load() {
            try {
                const [memberData, membershipsData, plansData] = await Promise.all([
                    getJson(`/api/members/${id}`),
                    getJson(`/api/members/${id}/memberships`),
                    getJson('/api/plans')
                ]);
                if (!ignore) {
                    setMember(memberData);
                    setMemberships(membershipsData);
                    setPlans(plansData);
                }
            } catch (err) {
                if (!ignore) setError(err.message);
            } finally {
                if (!ignore) setLoading(false);
            }
        }

        load();
        return () => { ignore = true; };
    }, [id]);


    if (loading) { return <p>Loading...</p>; }
    if (error) { return <p>Error: {error}</p>; }
    return (
        <div>
            <Link to="/members">Back to Members</Link>
            <MemberCard member={member} />
            <p>Address: {member?.address}</p>
            <p>Date of Birth: {member?.dateOfBirth && formatLocalDate(member.dateOfBirth)}</p>
            <h3>Memberships</h3>
            {memberships.length === 0 ? (
                <p>No memberships found for this member.</p>
            ) : (
                <ul className="membership-list">
                    {memberships.map(m => (
                        <MembershipItem
                            key={m.id}
                            memberId={id}
                            membership={m}
                            onCancelled={handleMembershipCancelled}
                        />
                    ))}
                </ul>
            )}
            <AssignMembershipForm memberId={id} plans={plans} hasActive={hasActive} onCreated={handleMembershipCreated} />
        </div>
    )

} 