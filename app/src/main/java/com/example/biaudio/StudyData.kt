package com.example.biaudio

data class StudyItem(val question: String, val answer: String)

object StudyData {
    val items = listOf(
        StudyItem("¿Qué es un ecosistema?", "Es el conjunto de los seres vivos, el ambiente físico y las relaciones que se establecen entre ellos."),
        StudyItem("¿Qué son los componentes bióticos y abióticos?", "Los bióticos son los seres vivos. Los abióticos son los elementos sin vida, como el agua, el aire, la luz y el suelo."),
        StudyItem("¿Qué es una red trófica?", "Es el conjunto de relaciones alimentarias entre los organismos de un ecosistema."),
        StudyItem("¿Qué puede pasar si desaparece un eslabón de la red trófica?", "Puede alterarse el equilibrio del ecosistema y afectar a las poblaciones que se alimentaban de ese organismo o de las que él consumía."),
        StudyItem("¿Qué son las relaciones intraespecíficas?", "Son las relaciones que se producen entre individuos de la misma especie."),
        StudyItem("¿Qué son las relaciones interespecíficas?", "Son las relaciones que se producen entre individuos de distintas especies."),
        StudyItem("¿Qué es una sucesión ecológica?", "Es el proceso de cambios graduales en la composición de una comunidad a lo largo del tiempo."),
        StudyItem("¿Cuál es la diferencia entre sucesión primaria y secundaria?", "La primaria comienza en un lugar donde no había suelo desarrollado. La secundaria ocurre en un lugar donde ya había una comunidad y permanece el suelo."),
        StudyItem("¿Cómo impactan las actividades humanas en los ecosistemas?", "Pueden modificar o degradar los ambientes mediante la contaminación, la deforestación, la urbanización y la explotación de recursos."),
        StudyItem("¿Qué son los ciclos biogeoquímicos?", "Son procesos por los que elementos como el agua, el carbono y el nitrógeno circulan entre los seres vivos y el ambiente."),
        StudyItem("¿Qué es un agroecosistema?", "Es un ecosistema modificado y manejado por las personas para producir alimentos u otros recursos."),
        StudyItem("¿Qué es la contaminación?", "Es la incorporación de sustancias o formas de energía que alteran el ambiente y pueden perjudicar a los seres vivos."),
        StudyItem("¿Qué función cumple el sistema digestivo?", "Transforma los alimentos, obtiene nutrientes y elimina los restos que no se aprovechan."),
        StudyItem("¿Cuál es el recorrido de los alimentos?", "Boca, faringe, esófago, estómago, intestino delgado, intestino grueso, recto y ano."),
        StudyItem("¿Cuál es la diferencia entre alimentación y nutrición?", "La alimentación es el acto voluntario de elegir e ingerir alimentos. La nutrición es el conjunto de procesos internos por los que el cuerpo obtiene y utiliza nutrientes."),
        StudyItem("¿Qué función cumple el sistema respiratorio?", "Incorpora oxígeno al organismo y elimina dióxido de carbono."),
        StudyItem("¿Dónde ocurre el intercambio gaseoso?", "En los alvéolos pulmonares, donde el oxígeno pasa a la sangre y el dióxido de carbono pasa desde la sangre al aire."),
        StudyItem("¿Cuál es el recorrido del aire?", "Fosas nasales, faringe, laringe, tráquea, bronquios, bronquiolos y alvéolos."),
        StudyItem("¿Qué función cumple el sistema circulatorio?", "Transporta la sangre, que lleva oxígeno y nutrientes a las células y recoge dióxido de carbono y otros desechos."),
        StudyItem("¿Qué son la circulación mayor y la menor?", "La mayor lleva sangre desde el corazón hacia el cuerpo y vuelve al corazón. La menor va del corazón a los pulmones y regresa al corazón."),
        StudyItem("¿Qué función cumple el sistema urinario?", "Filtra la sangre, elimina desechos y exceso de agua y sales, y forma la orina."),
        StudyItem("¿Cuál es el recorrido de la orina?", "Riñones, uréteres, vejiga urinaria y uretra.")
    )
}
