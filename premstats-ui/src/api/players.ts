import type { Player } from "../types/Player";

export async function getPlayers(): Promise<Player[]> {
  const res = await fetch("/api/v1/player");
  if (!res.ok) throw new Error(`HTTP ${res.status}`);
  return res.json();
}
