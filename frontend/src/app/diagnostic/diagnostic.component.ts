import { Component } from '@angular/core';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { DiseasePredictService } from '../disease-predict.service';
import { CommonModule } from '@angular/common';
import {Router} from "@angular/router";

@Component({
  selector: 'app-diagnostic',
  standalone: true,
  imports: [ReactiveFormsModule, CommonModule],
  templateUrl: './diagnostic.component.html',
  styleUrls: ['./diagnostic.component.css'] // ← attention : c'était `styleUrl`, c'est `styleUrls`
})
export class DiagnosticComponent {
  symptomForm: FormGroup;
  isLoading = false;

  // Champs de résultat
  maladiePredite: string | null = null;
  precautions: string[] = [];
  diagnosisResult: {
    maladie_predite: string;
    precautions: string[];
  } | null = null;
  patientId: any;
  region: any;
  age: any;
   maladie: any;

  constructor(
    private fb: FormBuilder,
    private predictService: DiseasePredictService,private router: Router
  ) {
    this.symptomForm = this.fb.group({
      symptoms: ['', [Validators.required, Validators.minLength(10)]]
    });
  }

  onSubmit(): void {
    if (this.symptomForm.invalid) return;

    this.isLoading = true;
    const symptom = this.symptomForm.value.symptoms;

    this.predictService.predict(symptom).subscribe({
      next: (result) => {
        this.diagnosisResult = result;
        this.maladiePredite = result.maladie_predite;
        this.precautions = result.precautions;
        this.isLoading = false;

        // Envoi à Flume
        //const logMessage = `Symptôme: ${symptom}, Maladie: ${this.maladiePredite}`;
        const SYMPTOM =  this.symptomForm.value.symptoms;
        const patientData = localStorage.getItem('currentPatient');

        if (patientData) {
          const patient = JSON.parse(patientData);
           this.patientId = patient.id;
           this.region=patient.region
          this.age=patient.age
          this.maladie=this.maladiePredite;
        }
        this.predictService.sendToFlume(this.patientId,SYMPTOM,this.region,this.age,this.maladie).subscribe({
          error: (err) => {
            console.warn("Erreur lors de l'envoi à Flume :", err);
          }
        });
      },
      error: (err) => {
        console.error('Erreur lors du diagnostic :', err);
        this.isLoading = false;
      }
    });
  }

  newDiagnosis(): void {
    this.diagnosisResult = null;
    this.maladiePredite = null;
    this.precautions = [];
    this.symptomForm.reset();
  }

  disconnect(): void {
    // Logique de déconnexion
    this.router.navigate(['/']);

  }
}
