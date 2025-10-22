export interface PatientDto {
  id?: number;       // optionnel car souvent généré par la base de données
  nom: string;
  prenom: string;
  sexe: string;
  age: number;
  region: string;
  poids: number;
  email: string;
  password: string;
  token: string;
}
