package br.guilherme.cadastrologinalunos.model

class UsuarioDaoImpl: UsuarioDao {

    companion object {
        private val usuarios = mutableListOf<Usuario>()
    }

    override fun adiccionarUsuario(usuario: Usuario) {
        Companion.usuarios.add(usuario)
    }

    override fun obterUsuarios(): List<Usuario> {
        return Companion.usuarios
    }

}