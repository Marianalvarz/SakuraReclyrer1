package com.example.sakurarecycler

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.sakurarecycler.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var binding: ActivityMainBinding
        lateinit var sakuraAdapter: SakuraAdapter
        lateinit var linearLayoutManager: GridLayoutManager
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar Adapter y LayoutManager
        sakuraAdapter = SakuraAdapter(getSakuras())
        linearLayoutManager = GridLayoutManager(this, 2)

        // Configurar RecyclerView
        binding.recyclerSakura.apply {
            layoutManager = linearLayoutManager
            adapter = sakuraAdapter
        }
    }

    private fun getSakuras(): List<Sakura> {
        val sakuras = mutableListOf<Sakura>()

        val sakura1 = Sakura(
            1,
            "Viento",
            descripcion = "Carta que controla el aire y las corrientes.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/6d/Viento.jpg/revision/latest?cb=20181225230616&path-prefix=es"
        )

        val sakura2 = Sakura(
            2,
            "Vuelo",
            descripcion = "Añade grandes alas al extremo del báculo que permiten a Sakura poder volar.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/a1/Vuelo.jpg/revision/latest?cb=20181225230857&path-prefix=es"
        )

        val sakura3 = Sakura(
            3,
            "Sombra",
            descripcion = "Cuando se activa, esta permite el control de las sombras.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/37/Sombra.jpg/revision/latest?cb=20181225230610&path-prefix=es"
        )

        val sakura4 = Sakura(
            4,
            "Agua",
            descripcion = "Proporciona control sobre el agua, el cual, ella misma puede crear..",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/a3/Agua.jpg/revision/latest?cb=20181225212102&path-prefix=es"
        )

        val sakura5 = Sakura(
            5,
            "Lluvia",
            descripcion = "Cuando se activa, puede producir lluvia..",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/39/Lluvia.jpg/revision/latest?cb=20181225223919&path-prefix=es"
        )

        val sakura6 = Sakura(
            6,
            "Bosque",
            descripcion = "Cuando se activa, hace crecer toda especie de vegetación.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/5/5a/Bosque.jpg/revision/latest?cb=20181225221138&path-prefix=es"

        )

        val sakura7 = Sakura(
            7,
            "Salto",
            descripcion = "Cuando se activa, proporciona la habilidad de dar saltos de gran altura.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/9/98/Salto.jpg/revision/latest?cb=20181225230609&path-prefix=es"

        )

        val sakura8 = Sakura(
            8,
            "Ilusión",
            descripcion = "Cuando se activa, muestra una imagen a la persona que la vea relacionada sobre lo que más quiere su corazón.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/60/Ilusi%C3%B3n.jpg/revision/latest?cb=20181225223918&path-prefix=es"

        )

        val sakura9 = Sakura(
            9,
            "Silencio",
            descripcion = "Cuando se activa, puede silenciar una habitacion completa del menor ruido existente.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/a9/Silencio.jpg/revision/latest?cb=20181225230610&path-prefix=es"

        )

        val sakura10 = Sakura(
            10,
            "Trueno",
            descripcion = "Cuando se activa, crea grandes relámpagos.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/8/81/Trueno.jpg/revision/latest?cb=20181225230615&path-prefix=es"

        )

        val sakura11 = Sakura(
            11,
            "Espada",
            descripcion = "Cuando se activa, es una espada que puede cortar casi cualquier cosa.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/5/55/Espada.jpg/revision/latest?cb=20181225222826&path-prefix=es"

        )

        val sakura12 = Sakura(
            12,
            "Flor",
            descripcion = "Cuando se activa, puede crear cualquier tipo de flores.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/e/ed/Flor.jpg/revision/latest?cb=20181225223912&path-prefix=es"

        )

        val sakura13 = Sakura(
            13,
            "Escudo",
            descripcion = "Cuando se activa, proporciona protección de cualquier tipo de ataque físico o mágico.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/2/2a/Escudo.jpg/revision/latest?cb=20181225222826&path-prefix=es"

        )

        val sakura14 = Sakura(
            14,
            "Tiempo",
            descripcion = "Cuando se activa, proporciona el control sobre el tiempo.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/1/15/Tiempo.jpg/revision/latest?cb=20181225230611&path-prefix=es"

        )

        val sakura15 = Sakura(
            15,
            "Poder",
            descripcion = "Cuando se activa, proporciona una fuerza sobre humana.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/7/70/Poder.jpg/revision/latest?cb=20181225225701&path-prefix=es"

        )

        val sakura16 = Sakura(
            16,
            "Niebla",
            descripcion = "Cuando se activa, es una niebla que corroe cualquier tipo de material.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/60/Niebla.jpg/revision/latest?cb=20181225225657&path-prefix=es"

        )

        val sakura17 = Sakura(
            17,
            "Tormenta",
            descripcion = "Cuando se activa, provoca huracanes y tormentas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/3a/Tormenta.jpg/revision/latest?cb=20181225230612&path-prefix=es"

        )

        val sakura18 = Sakura(
            18,
            "Flote",
            descripcion = "Cuando se activa, hace flotar en el aire cualquier tipo de objetos.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/ae/Flote.jpg/revision/latest?cb=20181225223913&path-prefix=es"

        )

        val sakura19 = Sakura(
            19,
            "Borrar",
            descripcion = "Cuando se activa, puede hacer desaparecer cualquier tipo de cosas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/1/1a/Borrar.jpg/revision/latest?cb=20181225221137&path-prefix=es"

        )

        val sakura20 = Sakura(
            20,
            "Brillo",
            descripcion = "Cuando se activa, crea cientos de diminutas luces.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/1/19/Brillo.jpg/revision/latest?cb=20181225221138&path-prefix=es"

        )

        val sakura21 = Sakura(
            21,
            "Movimiento",
            descripcion = "Cuando se activa, puede mover pequeños objetos.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/c/cd/Movimiento.jpg/revision/latest?cb=20181225225656&path-prefix=es"

        )

        val sakura22 = Sakura(
            22,
            "Pelea",
            descripcion = "Cuando se activa, proporciona al usuario habilidades de combate.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/c/cf/Pelea.jpg/revision/latest?cb=20181225225700&path-prefix=es"

        )

        val sakura23 = Sakura(
            23,
            "Aro",
            descripcion = "Cuando se activa, crea una especie de dimensión de la que no se puede salir, y se repite continuamente.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/ac/Aro.jpg/revision/latest?cb=20181225221136&path-prefix=es"

        )

        val sakura24 = Sakura(
            24,
            "Dormir",
            descripcion = "Cuando se activa, es una carta capaz de dormir a las personas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/c/ce/Dormir.jpg/revision/latest?cb=20181225222825&path-prefix=es"

        )

        val sakura25 = Sakura(
            25,
            "Canción",
            descripcion = "Cuando se activa, imita una voz prodigiosa y canta.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/b/b2/Canci%C3%B3n.jpg/revision/latest?cb=20181225221140&path-prefix=es"

        )

        val sakura26 = Sakura(
            26,
            "Pequeño",
            descripcion = "Cuando se activa, sirve para encoger las cosas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/b/be/Peque%C3%B1o.jpg/revision/latest?cb=20181225225700&path-prefix=es"

        )

        val sakura27 = Sakura(
            27,
            "Espejo",
            descripcion = "Cuando se activa, crea una copia de lo que refleja en el espejo.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/d/d4/Espejo.jpg/revision/latest?cb=20181225222827&path-prefix=es"

        )

        val sakura28 = Sakura(
            28,
            "Laberinto",
            descripcion = "Cuando se activa, crea algún tipo de laberinto.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/9/9e/Laberinto.jpg/revision/latest?cb=20181225223919&path-prefix=es"

        )

        val sakura29 = Sakura(
            29,
            "Regreso",
            descripcion = "Cuando se activa, permite al usuario viajar al pasado.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/4/42/Regreso.jpg/revision/latest?cb=20181225225701&path-prefix=es"

        )

        val sakura30 = Sakura(
            30,
            "Disparo",
            descripcion = "Cuando se activa, dispara rayos a su objetivo.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/1/17/Disparo.jpg/revision/latest?cb=20181225222824&path-prefix=es"

        )

        val sakura31 = Sakura(
            31,
            "Dulce",
            descripcion = "Cuando se activa, sirve para endulzar las cosas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/3d/Dulce.jpg/revision/latest?cb=20181225222825&path-prefix=es"

        )

        val sakura32 = Sakura(
            32,
            "Carrera",
            descripcion = "Cuando se activa, proporciona un aumento de velocidad. ",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/68/Carrera.jpg/revision/latest?cb=20181225222823&path-prefix=es"

        )

        sakuras.add(sakura1)
        sakuras.add(sakura2)
        sakuras.add(sakura3)
        sakuras.add(sakura4)
        sakuras.add(sakura5)
        sakuras.add(sakura6)
        sakuras.add(sakura7)
        sakuras.add(sakura8)
        sakuras.add(sakura9)
        sakuras.add(sakura10)
        sakuras.add(sakura11)
        sakuras.add(sakura12)
        sakuras.add(sakura13)
        sakuras.add(sakura14)
        sakuras.add(sakura15)
        sakuras.add(sakura16)
        sakuras.add(sakura17)
        sakuras.add(sakura18)
        sakuras.add(sakura19)
        sakuras.add(sakura20)
        sakuras.add(sakura21)
        sakuras.add(sakura22)
        sakuras.add(sakura23)
        sakuras.add(sakura24)
        sakuras.add(sakura25)
        sakuras.add(sakura26)
        sakuras.add(sakura27)
        sakuras.add(sakura28)
        sakuras.add(sakura29)
        sakuras.add(sakura30)
        sakuras.add(sakura31)
        sakuras.add(sakura32)

        return sakuras
    }
}
