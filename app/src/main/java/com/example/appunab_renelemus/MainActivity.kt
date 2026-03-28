package com.example.appunab_renelemus

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

data class Persona(
    val nombre: String,
    val edad: Int,
    val departamento: String
)

class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etEdad: EditText
    private lateinit var etDepartamento: EditText
    private lateinit var btnAgregar: Button
    private lateinit var listView: ListView
    private lateinit var tvResultado: TextView

    private val listaPersonas = mutableListOf<Persona>()
    private val listaNombres = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias
        etNombre = findViewById(R.id.etNombre)
        etEdad = findViewById(R.id.etEdad)
        etDepartamento = findViewById(R.id.etDepartamento)
        btnAgregar = findViewById(R.id.btnAgregar)
        listView = findViewById(R.id.listView)
        tvResultado = findViewById(R.id.tvResultado)

        // Adapter para ListView
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listaNombres)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val persona = listaPersonas[position]

            tvResultado.text = """
            👤 Nombre: ${persona.nombre}
            🎂 Edad: ${persona.edad}
            📍 Departamento: ${persona.departamento}
        """.trimIndent()
        }

        // Botón agregar
        btnAgregar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val edad = etEdad.text.toString()
            val departamento = etDepartamento.text.toString()

            if (nombre.isNotEmpty() && edad.isNotEmpty() && departamento.isNotEmpty()) {

                val persona = Persona(nombre, edad.toInt(), departamento)
                listaPersonas.add(persona)
                listaNombres.add(nombre)

                adapter.notifyDataSetChanged()

                // Limpiar campos
                etNombre.text.clear()
                etEdad.text.clear()
                etDepartamento.text.clear()

            } else {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        // Evento click en ListView
        listView.setOnItemClickListener { _, _, position, _ ->
            val persona = listaPersonas[position]

            tvResultado.text = "Edad: ${persona.edad}\nDepartamento: ${persona.departamento}"
        }
    }
}