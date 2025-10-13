<template>
  <div class="container">
    <h2>Gestión de Productos</h2>

    <form @submit.prevent="guardarProducto">
      <input v-model="producto.nombre" placeholder="Nombre" />
      <input v-model="producto.codigo" placeholder="Código" />
      <input v-model="producto.categoria" placeholder="Categoría" />
      <input v-model.number="producto.precio" type="number" placeholder="Precio" />
      <input v-model.number="producto.venta" type="number" placeholder="Venta" />
      <button type="submit">{{ producto.id ? "Actualizar" : "Agregar" }}</button>
      <button type="button" v-if="producto.id" @click="cancelarEdicion">Cancelar</button>
    </form>

    <table>
      <thead>
        <tr>
          <th>Nombre</th>
          <th>Código</th>
          <th>Categoría</th>
          <th>Precio</th>
          <th>Venta</th>
          <th>Acciones</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="p in productos" :key="p.id">
          <td>{{ p.nombre }}</td>
          <td>{{ p.codigo }}</td>
          <td>{{ p.categoria }}</td>
          <td>{{ p.precio }}</td>
          <td>{{ p.venta }}</td>
          <td>
            <button @click="editarProducto(p)">Editar</button>
            <button @click="eliminarProducto(p.id)">Eliminar</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script>
import ProductoService from "../services/ProductoService";

export default {
  data() {
    return {
      productos: [],
      producto: {
        id: null,
        nombre: "",
        codigo: "",
        categoria: "",
        precio: null,
        venta: null
      }
    };
  },
  mounted() {
    this.obtenerProductos();
  },
  methods: {
    obtenerProductos() {
      ProductoService.listar()
        .then(response => this.productos = response.data)
        .catch(error => console.error(error));
    },
    guardarProducto() {
      if (this.producto.id) {
        ProductoService.actualizar(this.producto.id, this.producto)
          .then(() => {
            this.obtenerProductos();
            this.limpiarFormulario();
          });
      } else {
        ProductoService.crear(this.producto)
          .then(() => {
            this.obtenerProductos();
            this.limpiarFormulario();
          });
      }
    },
    editarProducto(p) {
      this.producto = { ...p };
    },
    cancelarEdicion() {
      this.limpiarFormulario();
    },
    eliminarProducto(id) {
      if (confirm("¿Seguro que deseas eliminar este producto?")) {
        ProductoService.eliminar(id)
          .then(() => this.obtenerProductos());
      }
    },
    limpiarFormulario() {
      this.producto = { id: null, nombre: "", codigo: "", categoria: "", precio: null, venta: null };
    }
  }
};
</script>
