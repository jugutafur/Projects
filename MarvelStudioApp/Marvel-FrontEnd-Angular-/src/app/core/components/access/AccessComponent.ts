import { Component, OnInit } from '@angular/core';
import { ApiService } from '../../services/api/api.service';
import { usuarios } from '../../models/galeria.models';
import { FormControl, FormGroup, Validators } from '@angular/forms';


@Component({
  selector: 'app-access',
  templateUrl: './access.component.html',
  styleUrls: ['./access.component.scss']
})
export class AccessComponent implements OnInit {

  registro: usuarios;
  public registros;
  usuarioCorrecto: any;
  emailUsarioIngresado: string;
  passwordUsuarioIngresado: string;
  usuariosRegistrados: usuarios[];
  usuarioCorrecto2 : usuarios[];


  constructor(private apiService: ApiService) { }

  ngOnInit(): void {
  }

  validarUsuario() {
    this.emailUsarioIngresado = this.formularioLogin.get('email').value;
    this.passwordUsuarioIngresado = this.formularioLogin.get('password').value;

    this.apiService.loginAcount()
      .subscribe(data => {
        if(data != null){
          let json = JSON.stringify(data);
          this.usuariosRegistrados = JSON.parse(json);
        }else{
            console.log('falla en cargar los registros de la BD, intente de nuevo');
          }
      });
    if(this.usuariosRegistrados != null){
      this.usuarioCorrecto2 = this.usuariosRegistrados.filter(usuario =>
        usuario.email == this.emailUsarioIngresado && usuario.password === this.passwordUsuarioIngresado
      );
    }
    if (this.usuarioCorrecto2 !=null && this.usuarioCorrecto2.length > 0) {
      console.log("Credenciales correctas OUT");
      console.log(this.usuarioCorrecto2);
    } else {
      console.log("Credenciales Incorrectas OUT");
    }
  }

  formularioLogin = new FormGroup({
    email: new FormControl("", [
      Validators.required,
      Validators.email,
      Validators.minLength(5),
      Validators.maxLength(100)
    ]),
    password: new FormControl("", [
      Validators.required,
      Validators.minLength(4)
    ])
  });

}
