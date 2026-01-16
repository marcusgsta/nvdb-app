import { useEffect, useState } from 'react'
import './App.css'
import type { paths, components } from './types/nvdb.d.ts';

function App() {

type Vegobjekttype = components['schemas']['Vegobjekttype']; 

type VegobjekttyperResponse = Vegobjekttype[];


const [vegobjekttyper, setVegobjekttyper] = 
useState<VegobjekttyperResponse | null>(null);
const [loading, setLoading] = useState(true);
const [error, setError] = useState<string | null>(null);

const getVegobjekttyper = async (): Promise<VegobjekttyperResponse> => {
  const res = await fetch(`http://localhost:8080/api/nvdb/vegobjekttyper`);
  if (!res.ok) throw new Error(`NVDB API error: ${res.status}`);
  return res.json();
}

useEffect(() => {
  getVegobjekttyper()
    .then(setVegobjekttyper)
    .catch(err => setError(err instanceof Error ? err.message :
      "Unknown error"))
    .finally(() => setLoading(false));
}, []);

if (loading) return <div>Laster vegobjekttyper...</div>;
if (error) return <div>Feil: {error}</div>;




  return (
    <>
      <h1>Vegobjekttyper ({vegobjekttyper?.length ?? 0})</h1>
      <div className="card">

      <ul>
        {vegobjekttyper?.map((type) => (
          <li key={type.id as number}>
            <p className="name"><b>{type.navn}</b>
            {type.sensitiv && ' 🔒'}</p>

            <p className="desc">{type.beskrivelse}</p>
          </li>
        ))}
      </ul>


      </div>
    </>
  )
}

export default App
