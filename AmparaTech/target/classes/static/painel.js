'use strict';

const rotulos = {
  'ASSÉDIO': 'Assédio', 'VIOLÊNCIA': 'Violência', 'DISCRIMINAÇÃO': 'Discriminação', OUTROS: 'Outros',
  ACOMPANHAMENTO: 'Acompanhamento',
  CUMPRIMENTO: 'Cumprimento',
  DESCUMPRIMENTO: 'Descumprimento'
};
const normal = texto => String(texto ?? '').normalize('NFD').replace(/[\u0300-\u036f]/g, '').toLowerCase();
const data = valor => valor?.slice(0, 10).split('-').reverse().join('/');
const rotas = { 'Vítimas': 'vitimas', Agressores: 'agressores', Agentes: 'agentes', Medidas: 'medidas', Rondas: 'rondas' };

async function iniciar() {
  const { createApp } = await import('https://cdn.jsdelivr.net/npm/vue@3.5.13/dist/vue.esm-browser.prod.js');
  const app = createApp({
    data: () => ({ db: null, tela: 'Visão geral', termo: '', rondas: [], editando: null, aviso: '', erro: '', ocupado: false, formulario: {} }),
    computed: {
      abas() {
        if (!this.db) return [];
        const itens = ['Visão geral', 'Vítimas', 'Agressores', 'Agentes', 'Rondas', 'Medidas', 'Relatórios'];
        return itens;
      },
      grupo() { return ['Vítimas', 'Agressores', 'Agentes'].includes(this.tela) ? rotas[this.tela] : null; },
      campoId() {
        return { vitimas: 'id_vitima', agressores: 'id_agressor', agentes: 'id_agente' }[this.grupo];
      },
      pessoas() {
        return this.db[this.grupo].filter(p => normal(p.nome).includes(normal(this.termo)) || String(p.matricula ?? p.cpf ?? '').includes(this.termo));
      },
      ocorrencias() { return [...this.db.ocorrencias].sort((a, b) => b.data_hora.localeCompare(a.data_hora)); },
      falhas() { return this.ocorrencias.filter(o => o.tipo === 'DESCUMPRIMENTO'); },
      proximas() { return this.db.medidas.filter(m => this.situacao(m) === 'Vence em até 7 dias'); },
      vigentes() { return this.db.medidas.filter(m => ['Vigente', 'Vence em até 7 dias'].includes(this.situacao(m))).length; },
      bairros() {
        const grupos = new Map();
        for (const o of this.ocorrencias) {
          const nome = o.ronda?.bairro?.trim() || 'Sem bairro';
          const chave = normal(nome);
          const linha = grupos.get(chave) || { nome, total: 0, falhas: 0 };
          linha.total++;
          if (o.tipo === 'DESCUMPRIMENTO') linha.falhas++;
          grupos.set(chave, linha);
        }
        return [...grupos.values()].sort((a, b) => b.total - a.total);
      },
      acao() {
        if (this.grupo === 'agentes') return 'Cadastrar agente';
        if (this.grupo) return this.tela === 'Vítimas' ? 'Cadastrar vítima' : 'Cadastrar agressor';
        if (this.tela === 'Rondas') return 'Registrar ronda';
        if (this.tela === 'Medidas') return 'Cadastrar medida';
        return '';
      },
      campos() {
        if (!this.acao) return [];
        if (this.grupo === 'agentes') return [
          { nome: 'nome', rotulo: 'Nome completo', max: 100 },
          { nome: 'matricula', rotulo: 'Matrícula', max: 20 },
          { nome: 'posto', rotulo: 'Posto', max: 50, opcional: true },
          { nome: 'contato', rotulo: 'Contato', max: 15, opcional: true }
        ];
        if (this.grupo) return [
          { nome: 'nome', rotulo: 'Nome completo', max: 100 },
          { nome: 'cpf', rotulo: 'CPF (11 dígitos)', pattern: '[0-9]{11}' },
          { nome: 'endereco', rotulo: 'Endereço', max: 200 },
          { nome: 'telefone', rotulo: 'Telefone com DDD', pattern: '[0-9]{10,11}' }
        ];
        const opcoes = (grupo, id) => this.db[grupo].map(p => ({ valor: p[id], rotulo: p.nome }));
        const pessoas = [
          { nome: 'vitima', rotulo: 'Vítima', opcoes: opcoes('vitimas', 'id_vitima') },
          { nome: 'agressor', rotulo: 'Agressor', opcoes: opcoes('agressores', 'id_agressor') }
        ];
        if (this.tela === 'Medidas') return [...pessoas,
          { nome: 'tipo', rotulo: 'Tipo de medida', max: 100 },
          { nome: 'inicio', rotulo: 'Início', tipo: 'date' },
          { nome: 'fim', rotulo: 'Vencimento', tipo: 'date' }
        ];
        return [...pessoas,
          { nome: 'agente', rotulo: 'Agente', opcoes: opcoes('agentes', 'id_agente') },
          { nome: 'data', rotulo: 'Data e hora da visita (Bahia)', tipo: 'datetime-local' },
          { nome: 'bairro', rotulo: 'Bairro', max: 100 },
          { nome: 'local', rotulo: 'Local da ronda', max: 200 },
          { nome: 'tipo', rotulo: 'Situação encontrada', opcoes: Object.entries(rotulos).map(([valor, rotulo]) => ({ valor, rotulo })) },
          { nome: 'observacoes', rotulo: 'Observações', tipo: 'textarea' }
        ];
      }
    },
    provide() { return { nomePessoa: this.nomePessoa, situacao: this.situacao }; },
    methods: {
      instante: valor => new Date(valor).toLocaleString('pt-BR'),
      imprimir: () => window.print(),
      nomePessoa(grupo, id) {
        const campo = grupo === 'vitimas' ? 'id_vitima' : 'id_agressor';
        return this.db[grupo].find(p => p[campo] === id)?.nome || 'Cadastro anterior';
      },
      situacao(m) {
        if (m.status === 'ENCERRADA') return 'Encerrada';
        if (m.data_inicio > this.db.hoje) return 'Programada';
        if (m.data_fim < this.db.hoje) return 'Vencida';
        return Date.parse(m.data_fim) - Date.parse(this.db.hoje) <= 7 * 86400000 ? 'Vence em até 7 dias' : 'Vigente';
      },
      async requisicao(url, opcoes) {
        const res = await fetch(url, opcoes);
        if (res.redirected && new URL(res.url).pathname === '/login') {
          location.assign('/login');
          throw new Error('Sessão encerrada.');
        }
        if (res.ok) return res;
        if (res.status === 409 && url.startsWith('/api/agentes')) {
          const mensagem = opcoes?.method === 'DELETE'
            ? 'Não foi possível excluir o agente. Verifique se ele está vinculado a uma ronda.'
            : 'Não foi possível salvar o agente. Verifique se a matrícula já está em uso.';
          throw new Error(mensagem);
        }
        const erros = { 400: 'Confira os dados informados.', 401: 'Entre novamente.', 403: 'Seu perfil não pode realizar esta operação.', 409: 'CPF já cadastrado nesta categoria.' };
        throw new Error(erros[res.status] || 'O servidor não conseguiu concluir a operação. Código ' + res.status + '.');
      },
      async carregar() {
        const res = await this.requisicao('/api/painel');
        const painel = await res.json();
        const rondas = await this.requisicao('/api/rondas');
        this.rondas = await rondas.json();
        this.db = painel;
      },
      async navegar(aba) {
        this.tela = aba;
        this.termo = '';
        this.aviso = '';
      },
      async editar(id) {
        this.aviso = '';
        const tela = this.tela;
        try {
          const registro = await (await this.requisicao('/api/' + rotas[tela] + '/' + id)).json();
          if (this.tela !== tela) return;
          const ocorrencia = this.ocorrencias.find(o => o.ronda?.id_ronda === id);
          const valores = this.grupo ? registro : {
            ...registro, vitima: registro.vitima?.id_vitima, agressor: registro.agressor?.id_agressor,
            agente: registro.agente?.id_agente, data: registro.data_hora?.slice(0, 19),
            inicio: registro.data_inicio, fim: registro.data_fim,
            tipo: tela === 'Rondas' ? ocorrencia?.tipo : registro.tipo
          };
          this.mostrarFormulario(id, valores);
        } catch (e) { this.aviso = e.message; }
      },
      async excluir(id) {
        if (this.ocupado || !confirm('Excluir este registro?')) return;
        this.ocupado = true;
        try {
          await this.enviar('/api/' + rotas[this.tela] + '/' + id, undefined, 'DELETE');
          await this.atualizar('Registro excluído.');
        } catch (e) { this.aviso = e.message; }
        finally { this.ocupado = false; }
      },
      abrir() {
        if (!this.grupo && (!this.db.vitimas.length || !this.db.agressores.length)) {
          this.aviso = 'Cadastre primeiro uma vítima e um agressor.';
          return;
        }
        this.mostrarFormulario(null, {});
      },
      mostrarFormulario(id, valores) {
        this.editando = id;
        this.erro = '';
        this.formulario = Object.fromEntries(this.campos.map(c => [c.nome, valores[c.nome] ?? '']));
        this.$refs.dialog.showModal();
      },
      bloquearCancelamento(e) { if (this.ocupado) e.preventDefault(); },
      async enviar(url, corpo, method = 'POST') {
        const headers = { 'Content-Type': 'application/json' };
        await this.requisicao(url, { method, headers, body: JSON.stringify(corpo) });
      },
      async atualizar(mensagem) {
        this.aviso = mensagem;
        try { await this.carregar(); }
        catch (e) { this.aviso += ' Atualize a página para consultar os dados.'; }
      },
      async salvar() {
        if (this.ocupado) return;
        this.ocupado = true;
        this.erro = '';
        try {
          const rota = '/api/' + rotas[this.tela];
          const editando = this.editando !== null;
          await this.enviar(editando ? rota + '/' + this.editando : rota, this.formulario, editando ? 'PUT' : 'POST');
          this.$refs.dialog.close();
          await this.atualizar('Registro salvo.');
        } catch (e) { this.erro = e.message; }
        finally { this.ocupado = false; }
      },
      async encerrar(id) {
        if (this.ocupado || !confirm('Encerrar esta medida protetiva?')) return;
        this.ocupado = true;
        try {
          await this.enviar('/api/medidas/' + id + '/encerrar');
          await this.atualizar('Medida encerrada.');
        } catch (e) { this.aviso = e.message; }
        finally { this.ocupado = false; }
      }
    },
    async mounted() {
      const estado = document.querySelector('#estado');
      try { await this.carregar(); estado.hidden = true; }
      catch (e) { estado.textContent = e.message; }
    }
  });

  app.component('medidas-lista', {
    props: { itens: Array, editar: Boolean },
    emits: ['encerrar', 'editar', 'excluir'],
    inject: ['nomePessoa', 'situacao'],
    methods: { data },
    template: `
      <p v-if="!itens.length" class="vazio">Nenhuma medida nesta lista.</p>
      <div v-for="m in itens" :key="m.id_medida" class="linha">
        <strong>{{ m.tipo }}</strong> <span class="tag">{{ situacao(m) }}</span>
        <small>{{ nomePessoa('vitimas', m.vitima?.id_vitima) }} · {{ nomePessoa('agressores', m.agressor?.id_agressor) }}</small>
        {{ data(m.data_inicio) }} a {{ data(m.data_fim) }}
        <div v-if="editar" class="acoes">
          <button @click="$emit('editar', m.id_medida)">Editar</button>
          <button @click="$emit('excluir', m.id_medida)">Excluir</button>
        </div>
        <button v-if="editar && !['Encerrada'].includes(situacao(m))" @click="$emit('encerrar', m.id_medida)">Encerrar</button>
      </div>`
  });
  app.component('rondas-lista', {
    props: { itens: Array },
    inject: ['nomePessoa'],
    methods: { data, tipo: valor => rotulos[valor] || valor },
    template: `
      <p v-if="!itens.length" class="vazio">Nenhuma ocorrência nesta lista.</p>
      <div v-for="o in itens" :key="o.id_ocorrencia" class="linha">
        <strong>{{ tipo(o.tipo) }}</strong> · {{ data(o.data_hora) }} às {{ o.data_hora.slice(11,16) }}
        <small v-if="o.ronda">{{ o.ronda.bairro }} · {{ o.ronda.local }} · {{ nomePessoa('vitimas', o.ronda.vitima?.id_vitima) }} / {{ nomePessoa('agressores', o.ronda.agressor?.id_agressor) }}</small>
        {{ o.descricao }}
      </div>`
  });
  app.mount('#app');
}

iniciar().catch(() => {
  document.querySelector('#estado').textContent = 'Não foi possível carregar o Vue. Confira a conexão e recarregue a página.';
});
