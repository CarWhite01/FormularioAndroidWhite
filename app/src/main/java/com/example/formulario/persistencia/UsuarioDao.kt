

/*

interface UsuarioDao  {

    @Query(value= "SELECT * FROM usuario")
    fun getAll(): List<Usuario>

    @Query(value= "SELECT * FROM usuario WHERE uid In (:userIds)")
    fun loadAllByIds(userIds: IntArray): List<Usuario>

    @Query(value= "SELECT * FROM usuario WHERE nombre LIKE :nombre AND"
        "email LIKE :email LIMIT 1")
    fun FindByNAme (nombre: String, email: String): Usuario List<Usuario>

    @Insert
    fun insertAll(vararg usuarios: Usuario)

    @Delete
    fun delete(user: usuario)
}*/