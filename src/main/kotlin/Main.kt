/**
 * SISTEMA DE LISTA DE TAREFAS
 */

import java.time.LocalDate

enum class Status {
    PENDENTE,
    EM_ANDAMENTO,
    CONCLUIDA
}

data class Tarefa(
    val id: Int,
    var titulo: String,
    var descricao: String,
    var status: Status,
    val dataCriacao: LocalDate
)

var tarefas = mutableListOf<Tarefa>()
var proximoId = 1

fun main() {
    var sair = false

    while (!sair) {
        println("\n=== LISTA DE TAREFAS ===")
        println("1 - Adicionar tarefa")
        println("2 - Listar tarefas")
        println("3 - Atualizar tarefa")
        println("4 - Deletar tarefa")
        println("5 - Filtrar por status")
        println("6 - Sair")
        println("=========================")
        print("Digite sua opção: ")

        val opcao = readln().toIntOrNull()

        when (opcao) {
            1 -> adicionarTarefa()
            2 -> listarTarefas(tarefas)
            3 -> atualizarTarefa()
            4 -> deletarTarefa()
            5 -> filtrarPorStatus()
            6 -> {
                println("Encerrando sistema...")
                sair = true
            }
            else -> println("Opção inválida!")
        }
    }
}

fun adicionarTarefa() {
    println("\n--- NOVA TAREFA ---")

    print("Título: ")
    val titulo = readln()
    if (titulo.isBlank()) {
        println("Título obrigatório!")
        return
    }

    print("Descrição: ")
    val descricao = readln()

    val tarefa = Tarefa(proximoId, titulo, descricao, Status.PENDENTE, LocalDate.now())
    tarefas.add(tarefa)
    proximoId++

    println("Tarefa adicionada com sucesso!")
}

fun listarTarefas(lista: List<Tarefa>) {
    println("\n--- LISTA DE TAREFAS ---")

    if (lista.isEmpty()) {
        println("Nenhuma tarefa cadastrada")
        return
    }

    for (tarefa in lista) {
        println("----------------------------------------")
        println("ID: ${tarefa.id}")
        println("Título: ${tarefa.titulo}")
        println("Descrição: ${tarefa.descricao}")
        println("Status: ${tarefa.status}")
        println("Data: ${tarefa.dataCriacao}")
    }
    println("----------------------------------------")
}

fun atualizarTarefa() {
    println("\n--- ATUALIZAR TAREFA ---")

    print("Digite o ID da tarefa: ")
    val id = readln().toIntOrNull()

    if (id == null) {
        println("ID inválido!")
        return
    }

    val tarefa = tarefas.find { it.id == id }

    if (tarefa == null) {
        println("Tarefa não encontrada!")
        return
    }

    println("Deixe em branco para manter o valor atual")

    print("Novo título (${tarefa.titulo}): ")
    val novoTitulo = readln()
    if (novoTitulo.isNotBlank()) {
        tarefa.titulo = novoTitulo
    }

    print("Nova descrição (${tarefa.descricao}): ")
    val novaDescricao = readln()
    if (novaDescricao.isNotBlank()) {
        tarefa.descricao = novaDescricao
    }

    println("Status atual: ${tarefa.status}")
    println("1 - PENDENTE")
    println("2 - EM_ANDAMENTO")
    println("3 - CONCLUIDA")
    print("Novo status: ")
    val statusOpcao = readln().toIntOrNull()

    tarefa.status = when (statusOpcao) {
        1 -> Status.PENDENTE
        2 -> Status.EM_ANDAMENTO
        3 -> Status.CONCLUIDA
        else -> tarefa.status
    }

    println("Tarefa atualizada com sucesso!")
}

fun deletarTarefa() {
    println("\n--- DELETAR TAREFA ---")

    print("Digite o ID da tarefa: ")
    val id = readln().toIntOrNull()

    if (id == null) {
        println("ID inválido!")
        return
    }

    val tarefa = tarefas.find { it.id == id }

    if (tarefa == null) {
        println("Tarefa não encontrada!")
        return
    }

    println("Tarefa: ${tarefa.titulo}")
    print("Confirma exclusão? (s/n): ")
    val confirmacao = readln()

    if (confirmacao.equals("s", ignoreCase = true)) {
        tarefas.remove(tarefa)
        println("Tarefa removida com sucesso!")
    } else {
        println("Exclusão cancelada!")
    }
}

fun filtrarPorStatus() {
    println("\n--- FILTRAR POR STATUS ---")
    println("1 - PENDENTE")
    println("2 - EM_ANDAMENTO")
    println("3 - CONCLUIDA")
    print("Digite o status desejado: ")

    val opcao = readln().toIntOrNull()

    val statusFiltro = when (opcao) {
        1 -> Status.PENDENTE
        2 -> Status.EM_ANDAMENTO
        3 -> Status.CONCLUIDA
        else -> {
            println("Status inválido!")
            return
        }
    }

    val tarefasFiltradas = tarefas.filter { it.status == statusFiltro }
    listarTarefas(tarefasFiltradas)
}