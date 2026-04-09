const API_URL = ""

const inputBusca = document.getElementById("busca__input");
const tabelaCompleta = document.getElementById("tabela-funcionarios");
const tableBody = document.getElementById("tabela__corpo");

const inputId = document.getElementById("cadastro__input-id");
const inputNome = document.getElementById("cadastro__input-nome");
const inputCargo = document.getElementById("cadastro__input-cargo");
const inputSalario = document.getElementById("cadastro__input-salario");

const divMensagem = document.getElementById("mensagem");


async function buscarFuncionario() {
    const idBuscado = inputBusca.value;

    tableBody.innerHTML = "";
    esconderTabela()

    try {
        const resposta = await fetch(`${API_URL}/busca?id=${idBuscado}`);
        const dados = await resposta.json();
        const funcionario = dados.funcionario

        if (funcionario) {
            tableBody.innerHTML += organizaTabela(funcionario);
            exibirTabela()
        } else {
            divMensagem.innerText = "Funcionário não encontrado";
        }

    } catch (erro) {
        console.log(erro)
    }
}

async function consultarFuncionarios() {

    tableBody.innerHTML = "";
    esconderTabela()

    try {
        const resposta = await fetch(`${API_URL}/consulta`);
        const dados = await resposta.json();
        const funcionarios = dados.funcionarios;

        if (funcionarios) {
            for (let i = 0; i < funcionarios.length; i++) {
                let funcionario = funcionarios[i];
                tableBody.innerHTML += organizaTabela(funcionario);
            }
            exibirTabela()
        } else {
            divMensagem.innerText = "Não foi possível acessar os dados";
        }
    } catch (erro) {
        console.log(erro)
    }
}

async function salvarFuncionario(event) {
    event.preventDefault();

    const id = inputId.value;
    const nome = inputNome.value;
    const cargo = inputCargo.value;
    const salario = inputSalario.value;

    const dadosFuncionario = {nome, cargo, salario};

    const metodo = id ? "PUT" : "POST";
    const url = id ? `${API_URL}/editar/${id}` : `${API_URL}/adicionar`

    try {
        await fetch(url, {
            method: metodo,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(dadosFuncionario)
        });

        await consultarFuncionarios();
        limparFormulario();

        divMensagem.innerText = "Funcionário salvo com sucesso";
        divMensagem.style.color = "green"

    } catch (erro) {
        divMensagem.innerText = "Não foi possível adicionar funcionário";
        console.log(erro)
    }
}

async function excluirFuncionario(id) {
    try {
        await fetch(`${API_URL}/excluir/${id}`, {
            method: "DELETE",
        });
        await consultarFuncionarios();

        divMensagem.innerText = "Funcionário excluído com sucesso";
        divMensagem.style.color = "green"

    } catch (erro) {
        divMensagem.innerText = "Não foi possível excluir funcionário";
        console.log(erro)
    }
}

async function preencherFuncionario(id) {
    try {
        const resposta = await fetch(`${API_URL}/busca?id=${id}`);
        const dados = await resposta.json();
        const funcionario = dados.funcionario;

        inputId.value = funcionario.id;
        inputNome.value = funcionario.nome;
        inputCargo.value = funcionario.cargo;
        inputSalario.value = funcionario.salario;

    } catch (erro) {
        divMensagem.innerText = "Não foi possível editar funcionário";
        console.log(erro)
    }
}

function limparFormulario() {
    inputId.value = "";
    inputNome.value = "";
    inputCargo.value = "";
    inputSalario.value = "";
}

function organizaTabela(funcionario) {
    return `
        <tr class="tabela__linha">
            <td>${funcionario.id}</td>
            <td>${funcionario.nome}</td>
            <td>${funcionario.cargo}</td>
            <td>R$ ${funcionario.salario}</td>
            <td>
                <button onclick="preencherFuncionario(${funcionario.id})">Editar</button>
                <button onclick="excluirFuncionario(${funcionario.id})">Excluir</button>
            </td>
        </tr>
    `
}

function esconderTabela() {
    tabelaCompleta.classList.add('tabela--oculta');
}

function exibirTabela() {
    tabelaCompleta.classList.remove('tabela--oculta');
}
