import { Component, OnInit } from '@angular/core';
import { PatientDto } from "../patient-dto";
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-welcome',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './welcome.component.html',
  styleUrls: ['./welcome.component.css']
})
export class WelcomeComponent implements OnInit {
  patient!: PatientDto;

  ngOnInit(): void {
    const stored = localStorage.getItem('currentPatient');
    if (stored) {
      this.patient = JSON.parse(stored);
    }
  }
}
