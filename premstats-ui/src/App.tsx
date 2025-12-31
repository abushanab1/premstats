import { useEffect, useState } from "react";

type Player = { name: string; team: string; pos: string; nation: string };

export default function App() {
  const [players, setPlayers] = useState<Player[]>([]);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    fetch("/api/v1/player")
      .then((r) => {
        if (!r.ok) throw new Error(`HTTP ${r.status}`);
        return r.json();
      })
      .then(setPlayers)
      .catch((e) => setError(String(e)));
  }, []);

  return (
    <div style={{ padding: 24 }}>
      <h1>Premstats UI</h1>
      {error && <p style={{ color: "crimson" }}>{error}</p>}
      <ul>
        {players.map((p) => (
          <li key={p.name}>
            {p.name} — {p.team} — {p.pos} — {p.nation}
          </li>
        ))}
      </ul>
    </div>
  );
}
