import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TableModule } from 'primeng/table';
import { DialogModule } from 'primeng/dialog';
import { ButtonModule } from 'primeng/button';
import { InputTextModule } from 'primeng/inputtext';
import { CheckboxModule } from 'primeng/checkbox';
import { ToolbarModule } from 'primeng/toolbar';
import { CityDTO } from './models/city.dto';
import { CityService } from './services/city.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, TableModule, DialogModule, ButtonModule, InputTextModule, CheckboxModule, ToolbarModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {
  cidades: CityDTO[] = [];
  cidadeDialogVisivel = false;
  modoEdicao = false;
  cidadeAtual: CityDTO = this.criarCidadeVazia();

  constructor(private readonly cityService: CityService) {
    this.carregarCidades();
  }

  abrirDialogNovaCidade(): void {
    this.modoEdicao = false;
    this.cidadeAtual = this.criarCidadeVazia();
    this.cidadeDialogVisivel = true;
  }

  abrirDialogEdicao(cidade: CityDTO): void {
    this.modoEdicao = true;
    this.cidadeAtual = { ...cidade };
    this.cidadeDialogVisivel = true;
  }

  salvarCidade(): void {
    const operacao = this.modoEdicao
      ? this.cityService.editar(this.cidadeAtual)
      : this.cityService.adicionar(this.cidadeAtual);

    operacao.subscribe({
      next: () => {
        this.cidadeDialogVisivel = false;
        this.carregarCidades();
      }
    });
  }

  excluirCidade(cidade: CityDTO): void {
    if (!cidade.id) {
      return;
    }
    this.cityService.excluir(cidade.id).subscribe({
      next: () => this.carregarCidades()
    });
  }

  private carregarCidades(): void {
    this.cityService.listar().subscribe({
      next: (cidades) => (this.cidades = cidades)
    });
  }

  private criarCidadeVazia(): CityDTO {
    return {
      nome: '',
      uf: '',
      capital: false
    };
  }
}
