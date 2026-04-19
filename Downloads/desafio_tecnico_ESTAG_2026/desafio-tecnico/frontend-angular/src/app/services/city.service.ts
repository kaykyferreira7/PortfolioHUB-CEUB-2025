import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CityDTO } from '../models/city.dto';

@Injectable({
  providedIn: 'root'
})
export class CityService {
  private readonly baseUrl = 'http://localhost:8080/placeti/cidades';

  constructor(private readonly http: HttpClient) {}

  listar(): Observable<CityDTO[]> {
    return this.http.get<CityDTO[]>(this.baseUrl);
  }

  buscarPorId(id: number): Observable<CityDTO> {
    return this.http.get<CityDTO>(`${this.baseUrl}/${id}`);
  }

  adicionar(city: CityDTO): Observable<CityDTO> {
    return this.http.post<CityDTO>(this.baseUrl, city);
  }

  editar(city: CityDTO): Observable<CityDTO> {
    return this.http.put<CityDTO>(this.baseUrl, city);
  }

  excluir(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
