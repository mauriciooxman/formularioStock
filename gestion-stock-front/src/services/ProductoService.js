import axios from "axios";

const API_URL = "http://localhost:8080/productos"; 

export default {
  listar() {
    return axios.get(API_URL);
  },
  crear(producto) {
    return axios.post(API_URL, producto);
  },
  actualizar(id, producto) {
    return axios.put(`${API_URL}/${id}`, producto);
  },
  eliminar(id) {
    return axios.delete(`${API_URL}/${id}`);
  }
};
