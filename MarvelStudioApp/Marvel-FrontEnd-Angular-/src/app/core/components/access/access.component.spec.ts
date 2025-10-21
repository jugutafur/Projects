import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AccessComponent } from './AccessComponent';
import { of, throwError } from 'rxjs';

describe('Test to AccessComponent', () => {
  let service: AccessComponent;
  let apiServiceSpy: { post: jasmine.Spy };
  let fixture: ComponentFixture<AccessComponent>;

  beforeEach(() => {
    apiServiceSpy = jasmine.createSpyObj('HttpClient', ['post']);
    service = new AccessComponent(apiServiceSpy as any);
  });

  it('should create', () => {
    expect(service).toBeTruthy();
  });

  it('should return Objet user (Login Correcto)',() => {
    const mockUserCredentials = {
      email: 'juanlopez@gmail.com',
      password: '123456'
    }

    const mockResultLogin = {
      "data": {
        "id": 2,
        "user": "Juan"
      }
    }

    apiServiceSpy.post.and.returnValue(of(mockResultLogin))
  });


});

