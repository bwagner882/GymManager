

function MemberCard({ member }) {
    
    return (
        <div className="member-card">
            <div className ={member.active ? 'active-card' : 'inactive-card'}>
                <h2>{member.firstName} {member.lastName}
                    {member.archived && <span className="badge">Archived</span>}
                </h2>
                <p>Membership ID: {member.id}</p>
                <p>Email: {member.email}</p>
                <p>Phone: {member.phoneNumber}</p>
                <p>Joined At: {new Date(member.joinedAt).toLocaleDateString()}</p>
                <p>Updated At: {new Date(member.updatedAt).toLocaleDateString()}</p>
                <p>Status: {member.active ? 'Active' : 'Inactive'}</p>
                <p></p>
            </div>
        </div>
    );
}

export default MemberCard;