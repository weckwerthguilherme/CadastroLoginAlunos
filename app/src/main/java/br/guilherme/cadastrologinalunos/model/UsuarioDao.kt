package br.guilherme.cadastrologinalunos.model

interface UsuarioDao {
    fun adiccionarUsuario(usuario: Usuario)
    fun obterUsuarios(): List<Usuario>

}