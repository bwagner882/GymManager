import './App.css'
import MemberList from './components/MemberList';


const members = [
	{
		id: 12345,
		firstName: 'John',
		lastName: 'Doe',
		email: 'john.doe@example.com',
		phoneNumber: '123-456-7890',
		joinedAt: '2023-01-01',
		updatedAt: '2023-01-01',
		active: true,
		archived: false,
	},
	{
		id: 67890,
		firstName: 'Jane',
		lastName: 'Smith',
		email: 'Jsmith.@example.com',
		phoneNumber: '987-654-3210',
		joinedAt: '2023-02-01',
		updatedAt: '2023-02-01',
		active: true,
		archived: false,
	},
	{
		id: 54321,
		firstName: 'Alice',
		lastName: 'Johnson',
		email: 'alice.johnson@example.com',
		phoneNumber: '555-1234',
		joinedAt: '2023-03-01',
		updatedAt: '2023-03-01',
		active: true,
		archived: false,
	},
	{
		id: 98765,
		firstName: 'Bob',
		lastName: 'Williams',
		email: 'bob.williams@example.com',
		phoneNumber: '555-5678',
		joinedAt: '2023-04-01',
		updatedAt: '2023-04-01',
		active: false,
		archived: true,
	},
	{
		id: 24680,
		firstName: 'Charlie',
		lastName: 'Brown',
		email: 'charlie.brown@example.com',
		phoneNumber: '555-9012',
		joinedAt: '2023-05-01',
		updatedAt: '2023-05-01',
		active: false,
		archived: false,
	},
];
function App() {
  return( 
    <div>
      <h1>Gym Manager</h1>
      <MemberList members={members} />
    </div>
  );
}

export default App
