import { useState } from 'react'
import './App.css'
import MemberCard from './components/MemberCard';


const members = [{ 
      id: 12345, firstName: 'John', lastName: 'Doe',
       email: 'john.doe@example.com',
       phoneNumber: '123-456-7890',
       joinedAt: '2023-01-01' },
      {id: 67890, firstName: 'Jane', lastName: 'Smith',
        email: 'Jsmith.@example.com',
        phoneNumber: '987-654-3210',
        joinedAt: '2023-02-01'
      }];

function App() {
  return( 
    <div>
      <h1>Gym Manager</h1>
      {members.map((member) =>(
        <MemberCard key={member.id} member={member} />
      ))}
    </div>
  );
}

export default App
