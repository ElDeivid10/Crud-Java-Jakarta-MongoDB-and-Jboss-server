// Ajusta esta ruta si el contexto de tu aplicación en Wildfly es diferente
// Por ejemplo: '/tu-proyecto/api/versiones'
const API_URL = 'api/versiones';

document.addEventListener('DOMContentLoaded', () => {
    loadVersiones();

    const form = document.getElementById('versionForm');
    const btnCancel = document.getElementById('btnCancel');

    form.addEventListener('submit', handleFormSubmit);
    btnCancel.addEventListener('click', resetForm);
});

// GET: Leer todos los registros
async function loadVersiones() {
    try {
        const response = await fetch(API_URL);
        const data = await response.json();
        renderTable(data);
    } catch (error) {
        console.error('Error cargando versiones:', error);
    }
}

// Renderizar la tabla en el HTML
function renderTable(versiones) {
    const tbody = document.getElementById('tableBody');
    tbody.innerHTML = '';

    versiones.forEach(v => {
        // CORRECCIÓN: Leer los datos en camelCase tal como los devuelve Java
        const id = v.stringId;
        const tr = document.createElement('tr');
        tr.className = "border-b border-gray-100 hover:bg-gray-50";

        const fecha = v.fechaLanzamiento ? new Date(v.fechaLanzamiento).toISOString().split('T')[0] : 'N/A';

        tr.innerHTML = `
            <td class="p-3 font-medium text-gray-700">${v.nombrePaquete}</td>
            <td class="p-3">${v.version}</td>
            <td class="p-3">${fecha}</td>
            <td class="p-3 text-right space-x-2">
                <button onclick='editVersion(${JSON.stringify(v)})' class="text-gray-500 hover:text-gray-800 underline">Editar</button>
                <button onclick='deleteVersion("${id}")' class="text-red-400 hover:text-red-600 underline">Eliminar</button>
            </td>
        `;
        tbody.appendChild(tr);
    });
}

// POST / PUT: Crear o Actualizar registro
// POST / PUT: Crear o Actualizar registro
async function handleFormSubmit(event) {
    event.preventDefault();

    const id = document.getElementById('versionId').value;
    const dependenciasStr = document.getElementById('dependencias').value;

    // CORRECCIÓN: Usamos camelCase para que Java (JAX-RS) lo entienda correctamente
    const payload = {
        nombrePaquete: document.getElementById('nombrePaquete').value,
        version: document.getElementById('version').value,
        dependencias: dependenciasStr ? dependenciasStr.split(',').map(s => s.trim()) : [],
        checksum: document.getElementById('checksum').value,
        fechaLanzamiento: new Date(document.getElementById('fechaLanzamiento').value).toISOString(),
        notasCambios: document.getElementById('notasCambios').value
    };

    const method = id ? 'PUT' : 'POST';
    const url = id ? `${API_URL}/${id}` : API_URL;

    try {
        const response = await fetch(url, {
            method: method,
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(payload)
        });

        if (response.ok) {
            resetForm();
            loadVersiones();
        } else {
            // Aquí puedes ver el status exacto (ej. 500, 400) en consola si vuelve a fallar
            console.error("Error del servidor HTTP:", response.status);
            alert('Error guardando el registro. Revisa la consola de tu IDE para ver el detalle.');
        }
    } catch (error) {
        console.error('Error de red:', error);
    }
}

// Rellenar formulario para edición
function editVersion(v) {
    document.getElementById('formTitle').innerText = "Editar Versión";
    document.getElementById('btnCancel').classList.remove('hidden');

    document.getElementById('versionId').value = v.stringId;

    // CORRECCIÓN: Asignar valores desde las propiedades en camelCase
    document.getElementById('nombrePaquete').value = v.nombrePaquete || '';
    document.getElementById('version').value = v.version || '';
    document.getElementById('dependencias').value = v.dependencias ? v.dependencias.join(', ') : '';
    document.getElementById('checksum').value = v.checksum || '';

    if (v.fechaLanzamiento) {
        document.getElementById('fechaLanzamiento').value = new Date(v.fechaLanzamiento).toISOString().split('T')[0];
    }

    document.getElementById('notasCambios').value = v.notasCambios || '';
}

// DELETE: Eliminar registro
async function deleteVersion(id) {
    if (!confirm('¿Estás seguro de eliminar este registro?')) return;

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: 'DELETE'
        });

        if (response.ok) {
            loadVersiones();
        } else {
            alert('Error eliminando el registro');
        }
    } catch (error) {
        console.error('Error:', error);
    }
}

// Limpiar formulario
function resetForm() {
    document.getElementById('versionForm').reset();
    document.getElementById('versionId').value = '';
    document.getElementById('formTitle').innerText = "Nueva Versión";
    document.getElementById('btnCancel').classList.add('hidden');
}

//cosole.log("Hola mundo");
//fkjdakjdfhjks