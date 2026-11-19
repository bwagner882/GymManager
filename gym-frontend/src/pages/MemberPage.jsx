import { useState, useEffect } from 'react';
import MemberList from '../components/MemberList';
import { getJson } from '../utils/api.js';


export default function MemberPage(){
	const [members, setMembers] = useState([]);
	const [loading, setLoading] = useState(true);
	const [error, setError] = useState(null);
	useEffect(() => {
		let ignore = false;

		async function loadMembers() {
			try {
                const data = await getJson('/api/members');
                if (!ignore) setMembers(data);
                }catch (err){
					if(!ignore){
						setError(err.message);
					}
				}
				finally{
					setLoading(false);
				}
			}
		loadMembers();
		return () => { ignore = true; }
	}, []);
	if(loading){
		return <div>Loading...</div>;
	}
	if(error){
		return <div>Error: {error}</div>;
	}
	return <MemberList members={members} />;
}