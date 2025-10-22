// services/patient.service.ts
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {PatientDto} from "./patient-dto";

@Injectable({ providedIn: 'root' })
export class PatientService {
  private apiUrl = 'http://localhost:8080';

  constructor(private http: HttpClient) {}

  register(patient: PatientDto): Observable<any> {
    return this.http.post(`${this.apiUrl}/register`, patient);
  }
}
