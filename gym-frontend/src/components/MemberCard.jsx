import {formatLocalDate} from '../utils/dates';
import { Link } from 'react-router';

function MemberCard({ member }) {
    
    return (
        <div className="member-card">
            <div className ={member.active ? 'active-card' : 'inactive-card'}>
                <h2>
                    <Link to={`/members/${member.id}`}>{member.firstName} {member.lastName}</Link>
                    {member.archived && <span className="badge">Archived</span>}
                </h2>
                <p>Membership ID: {member.id}</p>
                <p>Email: {member.email}</p>
                <p>Phone: {member.phoneNumber}</p>
                <p>Joined At: {formatLocalDate(member.joinedAt)}</p>
                <p>Updated At: {formatLocalDate(member.updatedAt)}</p>
                <p>Status: {member.active ? 'Active' : 'Inactive'}</p>
                <p></p>
            </div>
        </div>
    );
}

export default MemberCard;