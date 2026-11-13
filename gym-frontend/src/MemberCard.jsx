

function MemberCard({ member }) {
    
    return (
        <div className="member-card">
            <h2>{member.name}</h2>
            <p>Membership ID: {member.id}</p>
            </div>
    );
}

export default MemberCard;