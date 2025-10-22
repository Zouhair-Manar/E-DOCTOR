import { Component } from '@angular/core';
import { AuthServiceService } from "../auth-service.service";
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Credentials } from "../credentials"; // Pour ngModel
import { Router } from '@angular/router';
import { jwtDecode } from "jwt-decode";


// Import de jwt-decode


@Component({
  selector: 'app-login-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login-form.component.html',
  styleUrl: './login-form.component.css'
})
export class LoginFormComponent {
  email: string = '';
  password: string = '';
  errorMessage: string = '';
  role: string ='';  // Pour stocker les rôles après login

  constructor(private authservice: AuthServiceService,
              private router: Router) {}

  onLogin(): void {
    const credentials: Credentials = {
      email: this.email,
      password: this.password
    };

    this.authservice.login(credentials).subscribe({
      next: (patient) => {
        console.log('Login réussi:', patient);

        // Stocker token et infos utilisateur
        localStorage.setItem('jwtToken', patient.token);
        localStorage.setItem('currentPatient', JSON.stringify(patient));

        // Décoder le token pour extraire les rôles

        const decodedToken: any = ( jwtDecode as any)(patient.token);
        this.role = decodedToken.role || [];
        console.log('Rôle:', this.role);

        // Exemple de redirection conditionnelle selon rôle
        if (this.role=='ROLE_ADMIN') {
          this.router.navigate(['/admindashboard']);
        } else {
          this.router.navigate(['/welcome']);
        }
      },
      error: (err) => {
        console.error('Erreur lors du login:', err);
        this.errorMessage = err.error.message;
      }
    });
  }

  onCreateAccount(): void {
    // Logique création compte

  }
}
