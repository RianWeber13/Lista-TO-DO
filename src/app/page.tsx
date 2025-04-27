'use client';

import { useState } from 'react';
import './globals.css'; // Importa o arquivo de estilos CSS

export default function Page() {
  const [tarefa, setTarefa] = useState('');
  const [tarefas, setTarefas] = useState<string[]>([]);

  const adicionarTarefa = () => {
    if (tarefa !== '') {
      setTarefas([...tarefas, tarefa]);
      setTarefa('');
    }
  };

  const concluirTarefa = (indice: number) => {
    const novasTarefas = [...tarefas];
    novasTarefas.splice(indice, 1);
    setTarefas(novasTarefas);
  };

  return (
    <div className="container">
      <h1 className="titulo">Lista de Tarefas 📝</h1>

      <div className="grupo-input">
        <input
          type="text"
          value={tarefa}
          onChange={(e) => setTarefa(e.target.value)}
          placeholder="Digite uma tarefa..."
          className="input"
        />
        <button onClick={adicionarTarefa} className="botao-adicionar">
          Adicionar
        </button>
      </div>

      <ul className="lista-tarefas">
        {tarefas.map((t, indice) => (
          <li key={indice} className="item-tarefa">
            <span>{indice+1}{"- "}{t}</span>
            <button onClick={() => concluirTarefa(indice)} className="botao-concluida">
              Concluida
            </button>
          </li>
        ))}
      </ul>
    </div>
  );
}
