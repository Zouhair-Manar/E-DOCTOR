import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DiseasePredictService {
  private apiUrl = 'http://localhost:5000/predict';

  constructor(private http: HttpClient) {}

  predict(symptom: string): Observable<any> {
    const body = { symptom:symptom };
    return this.http.post<any>(this.apiUrl, body);
  }
  sendToFlume(patientId: string, symptoms: string,region: string,age:number,maladie: string): Observable<any> {
    const payload = {
      patientId: patientId,
      symptoms: symptoms,
      region:region,
      age:age,
      maladie:maladie
    };
    const headers = { 'Content-Type': 'application/json' };
    return this.http.post('http:///localhost:8080/submit', payload, { headers });
  }
}

