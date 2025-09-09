package com.example.sakurarecycler

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.sakurarecycler.databinding.ActivityMainBinding

class PantallaSyaoran : AppCompatActivity() {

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

        val sakura17 = Sakura(
            17,
            "Tormenta",
            descripcion = "Cuando se activa, provoca huracanes y tormentas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/3a/Tormenta.jpg/revision/latest?cb=20181225230612&path-prefix=es"

        )

        val sakura29 = Sakura(
            29,
            "Regreso",
            descripcion = "Cuando se activa, permite al usuario viajar al pasado.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/4/42/Regreso.jpg/revision/latest?cb=20181225225701&path-prefix=es"

        )
        val sakura32 = Sakura(
            32,
            "Carrera",
            descripcion = "Cuando se activa, proporciona un aumento de velocidad. ",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/68/Carrera.jpg/revision/latest?cb=20181225222823&path-prefix=es"

        )
        val sakura36 = Sakura(
            36,
            "Hielo",
            descripcion = "Cuando se activa, puede congelarlo todo.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/1/1d/Hielo.jpg/revision/latest?cb=20181225223918&path-prefix=es"

        )
        val sakura46 = Sakura(
            46,
            "Sueño",
            descripcion = "Cuando se activa, muestra los sueños de las personas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/e/e2/Sue%C3%B1o.jpg/revision/latest?cb=20181225230611&path-prefix=es"

        )
        val sakura47 = Sakura(
            47,
            "Arena",
            descripcion = "Cuando se activa, crea y controla la arena.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/36/Arena.jpg/revision/latest?cb=20181225221136&path-prefix=es"

        )

        val sakura50 = Sakura(
            50,
            "Gemelos",
            descripcion = "Cuando se activa, puede hacer un doble de todo.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/b/b2/Gemelos.jpg/revision/latest?cb=20181225223917&path-prefix=es"

        )

        sakuras.add(sakura14)
        sakuras.add(sakura17)
        sakuras.add(sakura29)
        sakuras.add(sakura32)
        sakuras.add(sakura36)
        sakuras.add(sakura46)
        sakuras.add(sakura47)
        sakuras.add(sakura50)

        return sakuras
    }
}