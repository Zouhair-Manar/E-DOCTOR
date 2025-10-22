import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

import {Observable} from "rxjs";
import {Credentials} from "./credentials";
import {PatientDto} from "./patient-dto";




@Injectable({
  providedIn: 'root'
})
export class AuthServiceService {
  private apiUrl: string = 'http://localhost:8080';
  constructor(private http: HttpClient) {}

  login(credentials: Credentials): Observable<PatientDto> {
    return this.http.post<PatientDto>(`${this.apiUrl}/login`, credentials);
  }



}
