import { useEffect, useState } from "react";
import { Link, useParams } from "react-router";
import { getJson } from "../utils/api";
import { formatLocalDate } from "../utils/dates";
import MemberCard from "../components/MemberCard";

export default function MemberDetailPage() {
    const { id } = useParams();
    const [member, setMember] = useState(null);
    const [memberships, setMemberships] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    useEffect(() => {
        let ignore = false;

        async function load() {
            try {
                const [memberData, membershipsData] = await Promise.all([
                    getJson(`/api/members/${id}`),
                    getJson(`/api/members/${id}/memberships`)
                ]);
                if (!ignore) {
                    setMember(memberData);
                    setMemberships(membershipsData);
                }
            } catch (err) {
                if (!ignore) setError(err.message);
            } finally {
                if (!ignore) setLoading(false);
            }
        }                                   // ← load() ends HERE

        load();                             // ← now outside load, inside the effect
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
                <ul>
                    {memberships.map((membership) => (
                        <li key={membership.id}>
                            <p>Membership {membership.planName}</p>
                            <p>Status: {membership.status}</p>
                            <p>Start Date: {formatLocalDate(membership.startDate)}</p>
                            <p>End Date: {formatLocalDate(membership.endDate)}</p>
                        </li>
                    ))}
                </ul>
            )}
        </div>
    )

} 