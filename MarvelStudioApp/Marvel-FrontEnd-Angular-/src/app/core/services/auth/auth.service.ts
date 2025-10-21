import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../../environments/environment';
@Injectable({
  providedIn: 'root'
})
export class AuthService {

  constructor ( private httpClient: HttpClient ){}

  public login(email: string, password: string){
    const body= {email, password};
    return this.httpClient.post(`${environment.api}/auth/login`, body);
  }

}
