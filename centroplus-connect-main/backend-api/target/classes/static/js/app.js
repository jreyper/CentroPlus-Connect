const API = {
    usuarios: "/api/v1/usuarios",
    actividades: "/api/v1/actividades",
    reservas: "/api/v1/reservas",
    incidencias: "/api/v1/incidencias",
    health: "/api/v1/health"
};

let usuarios = [];
let actividades = [];
let reservas = [];
let incidencias = [];

let calendarioFecha = new Date();

document.addEventListener("DOMContentLoaded", async () => {

    configurarTema();

    await comprobarAPI();

    await cargarDatos();

    configurarFormularios();

    configurarBuscadores();

    generarCalendario();

    ocultarLoader();
});

function ocultarLoader() {

    const loader = document.getElementById("loader-overlay");

    if (loader) {
        setTimeout(() => {
            loader.style.display = "none";
        }, 800);
    }
}

async function comprobarAPI() {

    try {

        const response = await fetch(API.health);

        const data = await response.json();

        document.getElementById("api-dot")
            .classList.add("ok");

        document.getElementById("api-status")
            .textContent = data.status;

    } catch (error) {

        document.getElementById("api-dot")
            .classList.add("error");

        document.getElementById("api-status")
            .textContent = "API OFFLINE";
    }
}

async function obtenerDatos(url) {

    const response = await fetch(url);

    if (!response.ok) {
        throw new Error(await response.text());
    }

    return await response.json();
}

async function enviarDatos(url, data) {

    const response = await fetch(url, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(data)
    });

    if (!response.ok) {
        throw new Error(await response.text());
    }

    return await response.json();
}

function toast(texto, error = false) {

    const elemento = document.getElementById("toast");

    elemento.textContent = texto;

    elemento.classList.remove("hidden");

    if (error) {
        elemento.classList.add("error");
    } else {
        elemento.classList.remove("error");
    }

    setTimeout(() => {
        elemento.classList.add("hidden");
    }, 3000);
}

function notificacion(texto, error = false) {

    const centro =
        document.getElementById("notification-center");

    const item =
        document.createElement("div");

    item.className =
        error
            ? "notification error"
            : "notification";

    item.textContent = texto;

    centro.appendChild(item);

    setTimeout(() => {
        item.remove();
    }, 4000);

    async function cargarDatos() {

        try {

            usuarios =
                await obtenerDatos(API.usuarios);

            actividades =
                await obtenerDatos(API.actividades);

            reservas =
                await obtenerDatos(API.reservas);

            incidencias =
                await obtenerDatos(API.incidencias);

            actualizarKPIs();

            renderUsuarios();

            renderActividades();

            renderReservas();

            renderIncidencias();

            rellenarSelects();

            generarGraficaUsuarios();

            generarGraficaActividades();
            
            generarGraficaReservas();
            
            generarGraficaIncidencias();

            generarCalendario();

        } catch (error) {

            console.error(error);

            toast(
                "Error cargando datos",
                true
            );
        }
    }

    function actualizarKPIs() {

        document.getElementById("usuarios-count")
            .textContent = usuarios.length;

        document.getElementById("actividades-count")
            .textContent = actividades.length;

        document.getElementById("reservas-count")
            .textContent = reservas.length;

        document.getElementById("incidencias-count")
            .textContent = incidencias.length;

        document.getElementById("usuarios-bar-value")
            .textContent = usuarios.length;

        document.getElementById("actividades-bar-value")
            .textContent = actividades.length;

        document.getElementById("reservas-bar-value")
            .textContent = reservas.length;

        document.getElementById("incidencias-bar-value")
            .textContent = incidencias.length;

        document.getElementById("usuarios-bar")
            .style.width =
            Math.min(usuarios.length * 10, 100) + "%";

        document.getElementById("actividades-bar")
            .style.width =
            Math.min(actividades.length * 10, 100) + "%";

        document.getElementById("reservas-bar")
            .style.width =
            Math.min(reservas.length * 10, 100) + "%";

        document.getElementById("incidencias-bar")
            .style.width =
            Math.min(incidencias.length * 10, 100) + "%";

        actualizarKPIsEjecutivos();
    }

    function actualizarKPIsEjecutivos() {

        const ingresos =
            actividades.reduce(
                (s, a) => s + (a.precio || 0),
                0
            );

        document.getElementById("kpi-ingresos")
            .textContent =
            ingresos.toFixed(2) + " €";

        document.getElementById("kpi-incidencias-abiertas")
            .textContent =
            incidencias.filter(
                i => i.estado === "ABIERTA"
            ).length;

        if (actividades.length) {

            const top =
                actividades.sort(
                    (a, b) =>
                        b.plazasOcupadas -
                        a.plazasOcupadas
                )[0];

            document.getElementById(
                "kpi-actividad-top"
            ).textContent =
                top.nombre;
        }

        let ocupacion = 0;

        if (actividades.length) {

            ocupacion =
                actividades.reduce(
                    (s, a) =>
                        s +
                        (
                            (a.plazasOcupadas || 0)
                            /
                            (a.plazasMaximas || 1)
                        ),
                    0
                ) / actividades.length;
        }

        document.getElementById("kpi-ocupacion")
            .textContent =
            Math.round(ocupacion * 100) + "%";
    }

    function configurarFormularios() {

        const usuarioForm =
            document.getElementById("usuario-form");

        if (usuarioForm) {
            usuarioForm.addEventListener(
                "submit",
                crearUsuario
            );
        }

        const actividadForm =
            document.getElementById("actividad-form");

        if (actividadForm) {
            actividadForm.addEventListener(
                "submit",
                crearActividad
            );
        }

        const reservaForm =
            document.getElementById("reserva-form");

        if (reservaForm) {
            reservaForm.addEventListener(
                "submit",
                crearReserva
            );
        }

        const incidenciaForm =
            document.getElementById("incidencia-form");

        if (incidenciaForm) {
            incidenciaForm.addEventListener(
                "submit",
                crearIncidencia
            );
        }
    }

    async function crearUsuario(event) {

        event.preventDefault();

        const usuario = {

            nombre:
                document.getElementById(
                    "usuario-nombre"
                ).value,

            dni:
                document.getElementById(
                    "usuario-dni"
                ).value,

            email:
                document.getElementById(
                    "usuario-email"
                ).value,

            telefono:
                document.getElementById(
                    "usuario-telefono"
                ).value,

            tipoUsuario:
                document.getElementById(
                    "usuario-tipo"
                ).value
        };

        try {

            await enviarDatos(
                API.usuarios,
                usuario
            );

            toast("Usuario creado");

            event.target.reset();

            await cargarDatos();

        } catch (error) {

            console.error(error);

            toast(
                "Error creando usuario",
                true
            );
        }
    }

    function renderUsuarios() {

        const grid =
            document.getElementById(
                "usuarios-grid"
            );

        if (!grid) {
            return;
        }

        grid.innerHTML = "";

        usuarios.forEach(usuario => {

            const card =
                document.createElement("article");

            card.className =
                "data-card";

            card.innerHTML = `
            <h3>${usuario.nombre}</h3>

            <p><strong>DNI:</strong>
            ${usuario.dni}</p>

            <p><strong>Email:</strong>
            ${usuario.email}</p>

            <p><strong>Teléfono:</strong>
            ${usuario.telefono || "-"}</p>

            <p><strong>Tipo:</strong>
            ${usuario.tipoUsuario}</p>
        `;

            grid.appendChild(card);
        });
    }

    async function crearActividad(event) {

        event.preventDefault();

        const actividad = {

            nombre:
                document.getElementById(
                    "actividad-nombre"
                ).value,

            tipoActividad:
                document.getElementById(
                    "actividad-tipo"
                ).value,

            duracion:
                Number(
                    document.getElementById(
                        "actividad-duracion"
                    ).value
                ),

            precio:
                Number(
                    document.getElementById(
                        "actividad-precio"
                    ).value
                ),

            plazasMaximas:
                Number(
                    document.getElementById(
                        "actividad-plazas-maximas"
                    ).value
                ),

            plazasOcupadas: 0
        };

        try {

            await enviarDatos(
                API.actividades,
                actividad
            );

            toast(
                "Actividad creada"
            );

            event.target.reset();

            await cargarDatos();

        } catch (error) {

            console.error(error);

            toast(
                "Error creando actividad",
                true
            );
        }
    }

    function renderActividades() {

        const grid =
            document.getElementById(
                "latest-activities"
            );

        if (!grid) {
            return;
        }

        grid.innerHTML = "";

        actividades.forEach(actividad => {

            const card =
                document.createElement("article");

            card.className =
                "data-card";

            card.innerHTML = `
            <h3>${actividad.nombre}</h3>

            <p>
                ${actividad.tipoActividad}
            </p>

            <p>
                ${actividad.duracion} min
            </p>

            <p>
                ${actividad.precio} €
            </p>

            <p>
                Plazas:
                ${actividad.plazasDisponibles}
                /
                ${actividad.plazasMaximas}
            </p>
        `;

            grid.appendChild(card);
        });
    }

    function rellenarSelects() {

        const reservaUsuario =
            document.getElementById(
                "reserva-usuario"
            );

        const incidenciaUsuario =
            document.getElementById(
                "incidencia-usuario"
            );

        const reservaActividad =
            document.getElementById(
                "reserva-actividad"
            );

        if (reservaUsuario) {

            reservaUsuario.innerHTML = "";

            usuarios.forEach(usuario => {

                reservaUsuario.innerHTML += `
                <option value="${usuario.id}">
                    ${usuario.nombre}
                </option>
            `;
            });
        }

        if (incidenciaUsuario) {

            incidenciaUsuario.innerHTML = "";

            usuarios.forEach(usuario => {

                incidenciaUsuario.innerHTML += `
                <option value="${usuario.id}">
                    ${usuario.nombre}
                </option>
            `;
            });
        }

        if (reservaActividad) {

            reservaActividad.innerHTML = "";

            actividades.forEach(actividad => {

                reservaActividad.innerHTML += `
                <option value="${actividad.id}">
                    ${actividad.nombre}
                </option>
            `;
            });
        }
    }

    async function crearReserva(event) {

        event.preventDefault();

        const reserva = {

            idUsuario: Number(
                document.getElementById(
                    "reserva-usuario"
                ).value
            ),

            idActividad: Number(
                document.getElementById(
                    "reserva-actividad"
                ).value
            ),

            fecha:
                document.getElementById(
                    "reserva-fecha"
                ).value,

            estado: "ACTIVA"
        };

        try {

            await enviarDatos(
                API.reservas,
                reserva
            );

            toast(
                "Reserva creada"
            );

            event.target.reset();

            await cargarDatos();

        } catch (error) {

            console.error(error);

            toast(
                "Error creando reserva",
                true
            );
        }
    }

    function renderReservas() {

        const grid =
            document.getElementById(
                "reservas-grid"
            );

        if (!grid) {
            return;
        }

        grid.innerHTML = "";

        reservas.forEach(reserva => {

            const usuario =
                usuarios.find(
                    u => u.id === reserva.idUsuario
                );

            const actividad =
                actividades.find(
                    a => a.id === reserva.idActividad
                );

            const card =
                document.createElement("article");

            card.className =
                "data-card";

            card.innerHTML = `
            <h3>
                ${actividad?.nombre || "Actividad"}
            </h3>

            <p>
                Usuario:
                ${usuario?.nombre || "N/A"}
            </p>

            <p>
                Fecha:
                ${reserva.fecha}
            </p>

            <p>
                Estado:
                ${reserva.estado}
            </p>
        `;

            grid.appendChild(card);
        });
    }

    async function crearIncidencia(event) {

        event.preventDefault();

        const incidencia = {

            idUsuario: Number(
                document.getElementById(
                    "incidencia-usuario"
                ).value
            ),

            asunto:
                document.getElementById(
                    "incidencia-asunto"
                ).value,

            descripcion:
                document.getElementById(
                    "incidencia-descripcion"
                ).value,

            fecha:
                document.getElementById(
                    "incidencia-fecha"
                ).value,

            estado: "ABIERTA"
        };

        try {

            await enviarDatos(
                API.incidencias,
                incidencia
            );

            toast(
                "Incidencia registrada"
            );

            event.target.reset();

            await cargarDatos();

        } catch (error) {

            console.error(error);

            toast(
                "Error registrando incidencia",
                true
            );
        }
    }

    function renderIncidencias() {

        const grid =
            document.getElementById(
                "incidencias-grid"
            );

        if (!grid) {
            return;
        }

        grid.innerHTML = "";

        incidencias.forEach(incidencia => {

            const usuario =
                usuarios.find(
                    u => u.id === incidencia.idUsuario
                );

            const card =
                document.createElement("article");

            card.className =
                "data-card";

            card.innerHTML = `
            <h3>
                ${incidencia.asunto}
            </h3>

            <p>
                Usuario:
                ${usuario?.nombre || "N/A"}
            </p>

            <p>
                ${incidencia.descripcion}
            </p>

            <p>
                ${incidencia.fecha}
            </p>

            <p>
                Estado:
                ${incidencia.estado}
            </p>
        `;

            grid.appendChild(card);
        });
    }

    function configurarBuscadores() {

        const actividadBuscador =
            document.getElementById(
                "buscar-actividad"
            );

        if (actividadBuscador) {

            actividadBuscador.addEventListener(
                "input",
                filtrarActividades
            );
        }

        const usuarioBuscador =
            document.getElementById(
                "buscar-usuario"
            );

        if (usuarioBuscador) {

            usuarioBuscador.addEventListener(
                "input",
                filtrarUsuarios
            );
        }
    }

    function filtrarUsuarios() {

        const texto =
            document.getElementById(
                "buscar-usuario"
            ).value.toLowerCase();

        const cards =
            document.querySelectorAll(
                "#usuarios-grid .data-card"
            );

        cards.forEach(card => {

            card.style.display =
                card.textContent
                    .toLowerCase()
                    .includes(texto)
                    ? ""
                    : "none";
        });
    }

    function filtrarActividades() {

        const texto =
            document.getElementById(
                "buscar-actividad"
            ).value.toLowerCase();

        const cards =
            document.querySelectorAll(
                "#latest-activities .data-card"
            );

        cards.forEach(card => {

            card.style.display =
                card.textContent
                    .toLowerCase()
                    .includes(texto)
                    ? ""
                    : "none";
        });
    }

    function configurarTema() {

        const boton =
            document.getElementById(
                "theme-toggle"
            );

        const oscuro =
            localStorage.getItem(
                "dark-theme"
            );

        if (oscuro === "true") {

            document.body.classList.add(
                "dark-theme"
            );
        }

        boton?.addEventListener(
            "click",
            () => {

                document.body.classList.toggle(
                    "dark-theme"
                );

                localStorage.setItem(
                    "dark-theme",
                    document.body.classList.contains(
                        "dark-theme"
                    )
                );
            }
        );
    }

    function generarCalendario() {

        const grid =
            document.getElementById(
                "calendar-grid"
            );

        const titulo =
            document.getElementById(
                "calendar-title"
            );

        if (!grid) {
            return;
        }

        grid.innerHTML = "";

        const año =
            calendarioFecha.getFullYear();

        const mes =
            calendarioFecha.getMonth();

        const primerDia =
            new Date(año, mes, 1);

        const ultimoDia =
            new Date(año, mes + 1, 0);

        titulo.textContent =
            calendarioFecha.toLocaleDateString(
                "es-ES",
                {
                    month: "long",
                    year: "numeric"
                }
            );

        const diasSemana = [
            "Lun",
            "Mar",
            "Mié",
            "Jue",
            "Vie",
            "Sáb",
            "Dom"
        ];

        diasSemana.forEach(nombre => {

            const head =
                document.createElement("div");

            head.className =
                "calendar-head";

            head.textContent =
                nombre;

            grid.appendChild(head);
        });

        let offset =
            primerDia.getDay() - 1;

        if (offset < 0) {
            offset = 6;
        }

        for (let i = 0; i < offset; i++) {

            const vacio =
                document.createElement("div");

            vacio.className =
                "calendar-day";

            grid.appendChild(vacio);
        }

        for (
            let dia = 1;
            dia <= ultimoDia.getDate();
            dia++
        ) {

            const celda =
                document.createElement("div");

            celda.className =
                "calendar-day";

            celda.innerHTML =
                `<strong>${dia}</strong>`;

            reservas.forEach(reserva => {

                const fecha =
                    new Date(reserva.fecha);

                if (
                    fecha.getDate() === dia &&
                    fecha.getMonth() === mes &&
                    fecha.getFullYear() === año
                ) {

                    const actividad =
                        actividades.find(
                            a => a.id ===
                                reserva.idActividad
                        );

                    celda.innerHTML += `
                    <span
                    class="calendar-event">
                        ${actividad?.nombre ||
                        "Reserva"
                        }
                    </span>
                `;
                }
            });

            grid.appendChild(celda);
        }
    }

    function cambiarMesCalendario(valor) {

        calendarioFecha.setMonth(
            calendarioFecha.getMonth()
            + valor
        );

        generarCalendario();
    }

    function recargarSwagger() {

        const frame =
            document.getElementById(
                "swagger-frame"
            );

        if (frame) {

            frame.src =
                frame.src;
        }
    }

    function exportarJSON(tipo) {

        let datos = [];

        switch (tipo) {

            case "usuarios":
                datos = usuarios;
                break;

            case "actividades":
                datos = actividades;
                break;

            case "reservas":
                datos = reservas;
                break;

            case "incidencias":
                datos = incidencias;
                break;
        }

        const blob =
            new Blob(
                [
                    JSON.stringify(
                        datos,
                        null,
                        2
                    )
                ],
                {
                    type: "application/json"
                }
            );

        descargarArchivo(
            blob,
            `${tipo}.json`
        );
    }

    function exportarCSV(tipo) {

        let datos = [];

        switch (tipo) {

            case "usuarios":
                datos = usuarios;
                break;

            case "actividades":
                datos = actividades;
                break;

            case "reservas":
                datos = reservas;
                break;

            case "incidencias":
                datos = incidencias;
                break;
        }

        if (!datos.length) {
            return;
        }

        const cabeceras =
            Object.keys(datos[0]);

        const filas =
            datos.map(
                fila =>
                    cabeceras
                        .map(
                            key => fila[key]
                        )
                        .join(";")
            );

        const csv =
            [
                cabeceras.join(";"),
                ...filas
            ].join("\n");

        const blob =
            new Blob(
                [csv],
                {
                    type: "text/csv"
                }
            );

        descargarArchivo(
            blob,
            `${tipo}.csv`
        );
    }

    function descargarArchivo(
        blob,
        nombre
    ) {

        const enlace =
            document.createElement("a");

        enlace.href =
            URL.createObjectURL(blob);

        enlace.download =
            nombre;

        enlace.click();

        URL.revokeObjectURL(
            enlace.href
        );
    }

    function exportarPDF(tipo) {

        alert(
            "Pendiente integrar jsPDF"
        );
    }

    window.addEventListener(
        "scroll",
        revelarSecciones
    );

    function revelarSecciones() {

        const elementos =
            document.querySelectorAll(
                ".reveal"
            );

        elementos.forEach(elemento => {

            const top =
                elemento
                    .getBoundingClientRect()
                    .top;

            if (top < window.innerHeight - 100) {

                elemento.classList.add(
                    "visible"
                );
            }
        });
    }

    function abrirModal(
        titulo,
        contenido
    ) {

        document.getElementById(
            "modal-title"
        ).textContent = titulo;

        document.getElementById(
            "edit-form"
        ).innerHTML = contenido;

        document.getElementById(
            "edit-modal"
        ).classList.remove(
            "hidden"
        );
    }

    function cerrarModal() {

        document.getElementById(
            "edit-modal"
        ).classList.add(
            "hidden"
        );
    }

    async function eliminarRegistro(
        url,
        id
    ) {

        const confirmar =
            confirm(
                "¿Eliminar registro?"
            );

        if (!confirmar) {
            return;
        }

        try {

            const response =
                await fetch(
                    `${url}/${id}`,
                    {
                        method: "DELETE"
                    }
                );

            if (!response.ok) {

                throw new Error(
                    "No se pudo eliminar"
                );
            }

            toast(
                "Registro eliminado"
            );

            await cargarDatos();

        } catch (error) {

            toast(
                error.message,
                true
            );
        }
    }

    card.innerHTML = `
<h3>${usuario.nombre}</h3>

<p>
<strong>DNI:</strong>
${usuario.dni}
</p>

<p>
<strong>Email:</strong>
${usuario.email}
</p>

<p>
<strong>Tipo:</strong>
${usuario.tipoUsuario}
</p>

<button
class="btn primary"
onclick="eliminarRegistro(
API.usuarios,
${usuario.id}
)">
Eliminar
</button>
`;

    card.innerHTML = `
<h3>${actividad.nombre}</h3>

<p>
${actividad.tipoActividad}
</p>

<p>
${actividad.precio} €
</p>

<p>
${actividad.plazasDisponibles}
 plazas libres
</p>

<button
class="btn primary"
onclick="eliminarRegistro(
API.actividades,
${actividad.id}
)">
Eliminar
</button>
`;

    function generarGraficaUsuarios() {

        const contenedor =
            document.getElementById(
                "chart-usuarios-tipo"
            );

        if (!contenedor) {
            return;
        }

        contenedor.innerHTML = "";

        const tipos = {};

        usuarios.forEach(usuario => {

            tipos[
                usuario.tipoUsuario
            ] =
                (
                    tipos[
                    usuario.tipoUsuario
                    ] || 0
                ) + 1;
        });

        Object.entries(tipos)
            .forEach(([tipo, total]) => {

                contenedor.innerHTML += `
        <div class="chart-row">

            <div class="chart-label">
                <span>${tipo}</span>
                <strong>${total}</strong>
            </div>

            <div class="progress-bar">
                <div
                class="progress-fill"
                style="
                width:${total * 10}%">
                </div>
            </div>

        </div>
        `;
            });
    }

    function generarGraficaActividades() {

        const contenedor =
            document.getElementById(
                "chart-actividades-tipo"
            );

        if (!contenedor) {
            return;
        }

        contenedor.innerHTML = "";

        const tipos = {};

        actividades.forEach(a => {

            tipos[
                a.tipoActividad
            ] =
                (
                    tipos[
                    a.tipoActividad
                    ] || 0
                ) + 1;
        });

        Object.entries(tipos)
            .forEach(([tipo, total]) => {

                contenedor.innerHTML += `
        <div class="chart-row">

            <div class="chart-label">
                <span>${tipo}</span>
                <strong>${total}</strong>
            </div>

            <div class="progress-bar">
                <div
                class="progress-fill"
                style="
                width:${total * 10}%">
                </div>
            </div>

        </div>
        `;
            });
    }

    function generarGraficaIncidencias() {

        const contenedor =
            document.getElementById(
                "chart-incidencias-estado"
            );

        if (!contenedor) {
            return;
        }

        contenedor.innerHTML = "";

        const estados = {};

        incidencias.forEach(i => {

            estados[i.estado] =
                (
                    estados[i.estado]
                    || 0
                ) + 1;
        });

        Object.entries(estados)
            .forEach(([estado, total]) => {

                contenedor.innerHTML += `
        <div class="chart-row">

            <div class="chart-label">
                <span>${estado}</span>
                <strong>${total}</strong>
            </div>

            <div class="progress-bar">
                <div
                class="progress-fill"
                style="
                width:${total * 10}%">
                </div>
            </div>

        </div>
        `;
            });
    }

    function generarGraficaReservas() {

        const contenedor =
            document.getElementById(
                "chart-reservas-actividad"
            );

        if (!contenedor) {
            return;
        }

        contenedor.innerHTML = "";

        const datos = {};

        reservas.forEach(r => {

            const actividad =
                actividades.find(
                    a => a.id ===
                        r.idActividad
                );

            const nombre =
                actividad?.nombre
                || "Actividad";

            datos[nombre] =
                (
                    datos[nombre]
                    || 0
                ) + 1;
        });

        Object.entries(datos)
            .forEach(([nombre, total]) => {

                contenedor.innerHTML += `
        <div class="chart-row">

            <div class="chart-label">
                <span>${nombre}</span>
                <strong>${total}</strong>
            </div>

            <div class="progress-bar">
                <div
                class="progress-fill"
                style="
                width:${total * 10}%">
                </div>
            </div>

        </div>
        `;
            });
    }


}