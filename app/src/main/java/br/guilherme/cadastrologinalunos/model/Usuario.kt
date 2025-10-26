package br.guilherme.cadastrologinalunos.model

data class Usuario(
    val emailUsuario: String,
    val senhaUsuario: String,
    val nomeUsuario: String,
    val celUsuario: String,
    val idadeUsuario: Int
    // Vou usar o nome depois quando eu tiver saco pra implementar uma tela nova pro cadastro, por enquanto vai ficar assim mesmo
)
