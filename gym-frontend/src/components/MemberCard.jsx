

function MemberCard({ member }) {
    
    return (
        <div className="member-card">
            <h2>{member.firstName} {member.lastName}</h2>
            <p>Membership ID: {member.id}</p>
            <p>Email: {member.email}</p>
            <p>Phone: {member.phoneNumber}</p>
            <p>Joined At: {new Date(member.joinedAt).toLocaleDateString()}</p>
        </div>
    );
}

export default MemberCard;