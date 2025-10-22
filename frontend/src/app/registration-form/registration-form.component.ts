import { Component } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { CommonModule } from '@angular/common';
import {PatientDto} from "../patient-dto";
import {PatientService} from "../patient.service";


@Component({
  selector: 'app-registration-form',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './registration-form.component.html',
  styleUrl: './registration-form.component.css'
})
export class RegistrationFormComponent {
  nom = '';
  prenom = '';
  sexe = '';
  age: number | null = null;
  region = '';
  poids: number | null = null;
  email = '';
  password = '';
  successMessage = '';
  errorMessage = '';

  constructor(private patientService: PatientService) {}

  onSubmit(form: NgForm) {
    if (form.valid) {
      const patient: PatientDto = {
        nom: this.nom,
        prenom: this.prenom,
        sexe: this.sexe,
        age: this.age!,
        region: this.region,
        poids: this.poids!,
        email: this.email,
        password: this.password,
        token:''
      };

      this.patientService.register(patient).subscribe({
        next: () => {
          this.successMessage = 'Inscription réussie !';
          this.errorMessage = '';
          form.resetForm();
        },
        error: (err) => {
          this.successMessage = '';
          this.errorMessage = err.error.message || 'Erreur lors de l’inscription.';
        }
      });
    }
  }
}
