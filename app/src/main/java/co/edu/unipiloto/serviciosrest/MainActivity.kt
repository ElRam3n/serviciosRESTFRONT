package co.edu.unipiloto.serviciosrest

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import co.edu.unipiloto.serviciosrest.model.User
import co.edu.unipiloto.serviciosrest.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // GET
        obtenerUsuarios()

        // POST
        crearUsuario()
    }


    private fun obtenerUsuarios() {

        RetrofitClient.instance.getUsers()
            .enqueue(object : Callback<List<User>> {

                override fun onResponse(
                    call: Call<List<User>>,
                    response: Response<List<User>>
                ) {

                    if (response.isSuccessful) {

                        response.body()?.forEach {

                            Log.d("GET", "Nombre: ${it.name}")
                        }

                    } else {

                        Log.e("GET", "Error: ${response.code()}")
                    }
                }

                override fun onFailure(
                    call: Call<List<User>>,
                    t: Throwable
                ) {

                    Log.e("GET", t.message.toString())
                }
            })
    }


    private fun crearUsuario() {

        val nuevoUsuario = User(
            id = 1,
            name = "Santiago",
            email = "santiago@gmail.com"
        )

        RetrofitClient.instance.createUser(nuevoUsuario)
            .enqueue(object : Callback<User> {

                override fun onResponse(
                    call: Call<User>,
                    response: Response<User>
                ) {

                    if (response.isSuccessful) {

                        Log.d(
                            "POST",
                            "Usuario creado: ${response.body()}"
                        )

                    } else {

                        Log.e("POST", "Error: ${response.code()}")
                    }
                }

                override fun onFailure(
                    call: Call<User>,
                    t: Throwable
                ) {

                    Log.e("POST", t.message.toString())
                }
            })
    }
}