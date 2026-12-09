package com.kepler.keplerjuego.model;

/**
 * Nivel inicial, centrado en el crecimiento y la preparación de la colonia.
 */
public class NivelUno extends Nivel {

    /** Crea el nivel Crecer con sus metas y límite de errores. */
    public NivelUno() {
        super(1, "Crecer", 0, 50, 0, 3);
    }

    /** Carga los cuatro eventos y sus alternativas para el primer nivel. */
    @Override
    protected void cargarEventos() {
        // Evento 1: Granizada inesperada
        CartaEvento granizada = new CartaEvento(
                "Granizada",
                "Una tormenta de granizo amenaza los primeros cultivos de la colonia.",
                "/com/kepler/keplerjuego/view/images/evento_granizada.png"
        );
        granizada.agregarOpcion(new CartaOpcion(
                "Comprar madera para reparar las casas",
                "Los pobladores repararon sus techos y ya duermen secos y abrigados.",
                "", -50, 20, 0, "MEJOR"
        ));
        granizada.agregarOpcion(new CartaOpcion(
                "Instalar calefacción en todas las casas",
                "Todas las casas tienen calefacción y la gente ya no pasa frío.",
                "", -400, 30, 0, "BUENA"
        ));
        granizada.agregarOpcion(new CartaOpcion(
                "Regalar una manta a cada familia",
                "Las familias recibieron mantas, pero los techos siguen rotos y muchos se resfriaron.",
                "", -20, -25, 0, "MALA"
        ));
        this.eventos.add(granizada);

        // Evento 2: Sequía estacional
        CartaEvento sequia = new CartaEvento(
                "Sequía",
                "Las reservas superficiales de agua han bajado drásticamente.",
                "/com/kepler/keplerjuego/view/images/evento_sequia.png"
        );
        sequia.agregarOpcion(new CartaOpcion(
                "Planta recicladora",
                "Construir un sistema cerrado de purificación hídrica.",
                "", -450, 15, 5, "MEJOR"
        ));
        sequia.agregarOpcion(new CartaOpcion(
                "Racionamiento estricto",
                "Limitar el consumo diario de agua en todos los sectores.",
                "", -50, 5, 0, "BUENA"
        ));
        sequia.agregarOpcion(new CartaOpcion(
                "Sobreexplotar acuíferos",
                "Extraer agua profunda sin filtrar contaminantes.",
                "", 50, -35, 0, "MALA"
        ));
        this.eventos.add(sequia);

        // Evento 3: Plaga agrícola
        CartaEvento plaga = new CartaEvento(
                "Plaga en los cultivos",
                "Insectos nativos de Kepler están devorando las cosechas.",
                "/com/kepler/keplerjuego/view/images/evento_plaga.png"
        );
        plaga.agregarOpcion(new CartaOpcion(
                "Fumigar los campos",
                "Los insectos desaparecieron y los alimentos vuelven a estar sanos.",
                "", -120, 20, 5, "MEJOR"
        ));
        plaga.agregarOpcion(new CartaOpcion(
                "Comprar comida a otro planeta",
                "Hay comida para todos, aunque los campos siguen con plaga.",
                "", -300, 25, 0, "BUENA"
        ));
        plaga.agregarOpcion(new CartaOpcion(
                "Ignorar la plaga",
                "La plaga se extendió y más personas se enfermaron.",
                "", 0, -50, 0, "MALA"
        ));
        this.eventos.add(plaga);

        // Evento 4: Tormenta solar menor
        CartaEvento tormentaSolar = new CartaEvento(
                "Tormenta Solar Menor",
                "La radiación estelar interfiere con las comunicaciones y paneles.",
                "/com/kepler/keplerjuego/view/images/evento_tormenta.png"
        );
        tormentaSolar.agregarOpcion(new CartaOpcion(
                "Escudo magnético",
                "Activar bobinas protectoras alrededor de la base.",
                "", -150, 5, 15, "MEJOR"
        ));
        tormentaSolar.agregarOpcion(new CartaOpcion(
                "Apagón preventivo",
                "Desconectar equipos sensibles durante el pico solar.",
                "", -50, 0, 5, "BUENA"
        ));
        tormentaSolar.agregarOpcion(new CartaOpcion(
                "Mantener potencia",
                "Forzar los generadores al máximo sin protección.",
                "", 100, -15, -10, "MALA"
        ));
        this.eventos.add(tormentaSolar);
    }
}
