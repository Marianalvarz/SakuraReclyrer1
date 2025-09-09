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

        val sakura33 = Sakura(
            33,
            "Grande",
            descripcion = "Cuando se activa, sirve para agrandar las cosas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/5/57/Grande.jpg/revision/latest?cb=20181225223917&path-prefix=es"

        )

        val sakura34 = Sakura(
            34,
            "Creación",
            descripcion = "Cuando se activa, vuelve realidad lo que se escribe sobre ella.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/ae/Creaci%C3%B3n.jpg/revision/latest?cb=20181225222824&path-prefix=es"

        )

        val sakura35 = Sakura(
            35,
            "Creación",
            descripcion = "Cuando se activa, puede cambiar las cosas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/4/44/Cambio.jpg/revision/latest?cb=20181225221139&path-prefix=es"

        )

        val sakura36 = Sakura(
            36,
            "Fuego",
            descripcion = "Simboliza la creatividad, la creación, la fuerza de voluntad y el amor.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/3/30/Fuego.jpg/revision/latest?cb=20181225223915&path-prefix=es"

        )

        val sakura37 = Sakura(
            37,
            "Flecha",
            descripcion = "Cuando se activa, lanza una flecha que se divide en varias más.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/0/00/Flecha.jpg/revision/latest?cb=20181225222827&path-prefix=es"

        )

        val sakura38 = Sakura(
            38,
            "Burbujas",
            descripcion = "Cuando se activa, su poder consiste en hacer burbujas.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/5/5f/Burbujas.jpg/revision/latest?cb=20181225221139&path-prefix=es"

        )
        val sakura39 = Sakura(
            39,
            "Ola",
            descripcion = "Cuando se activa, crea grandes olas de marea.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/5/51/Ola.jpg/revision/latest?cb=20181225225658&path-prefix=es"

        )
        val sakura40 = Sakura(
            40,
            "Equilibrio",
            descripcion = "Cuando se activa, puede decir si una persona está mintiendo o no.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/5/57/Equilibrio.jpg/revision/latest?cb=20181225222825&path-prefix=es"

        )
        val sakura41 = Sakura(
            41,
            "Atravesar",
            descripcion = "Cuando se activa, sirve para traspasar objetos sólidos.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/d/d2/Atravesar.jpg/revision/latest?cb=20181225221137&path-prefix=es"

        )
        val sakura42 = Sakura(
            42,
            "Nieve",
            descripcion = "Cuando se activa, sirve para crear nieve.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/63/Nieve.jpg/revision/latest?cb=20181225225657&path-prefix=es"

        )
        val sakura43 = Sakura(
            43,
            "Voz",
            descripcion = "Simboliza la creatividad, la creación, la fuerza de voluntad y el amor.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/f/f8/Voz.jpg/revision/latest?cb=20181225230627&path-prefix=es"

        )
        val sakura44 = Sakura(
            44,
            "Candado",
            descripcion = "Cuando se activa, es una versión más débil del Escudo, capaz de bloquear habitaciones y objetos, que no pueden abrirse por medios convencionales y corrientes.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/a/ab/Candado.jpg/revision/latest?cb=20181225221140&path-prefix=es"

        )
        val sakura45 = Sakura(
            45,
            "Nube",
            descripcion = "Cuando se activa, crea gran cantidad de nubes..",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/6/66/Nube.jpg/revision/latest?cb=20181225225658&path-prefix=es"

        )
        val sakura48 = Sakura(
            48,
            "Oscuridad",
            descripcion = "Cuando se activa, crea una oscuridad total.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/e/e7/Oscuridad.jpg/revision/latest?cb=20181225225659&path-prefix=es"

        )
        val sakura49 = Sakura(
            49,
            "Luz",
            descripcion = "Cuando se activa, crea gran cantidad de luz.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/9/97/Luz.jpg/revision/latest?cb=20181225223919&path-prefix=es"

        )
        val sakura51 = Sakura(
            51,
            "Tierra",
            descripcion = "Cuando se activa, puede controlar la tierra.",
            image = "https://static.wikia.nocookie.net/sakuracardcaptors/images/b/b6/Tierra.jpg/revision/latest?cb=20181225230612&path-prefix=es"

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
        sakuras.add(sakura15)
        sakuras.add(sakura16)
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
        sakuras.add(sakura30)
        sakuras.add(sakura31)
        sakuras.add(sakura33)
        sakuras.add(sakura34)
        sakuras.add(sakura35)
        sakuras.add(sakura36)
        sakuras.add(sakura37)
        sakuras.add(sakura38)
        sakuras.add(sakura39)
        sakuras.add(sakura40)
        sakuras.add(sakura41)
        sakuras.add(sakura42)
        sakuras.add(sakura43)
        sakuras.add(sakura44)
        sakuras.add(sakura45)
        sakuras.add(sakura48)
        sakuras.add(sakura49)
        sakuras.add(sakura51)

        return sakuras
    }
}
