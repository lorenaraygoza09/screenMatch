package com.aluraCursos.screenMatch.service;

public interface IConvierteDatos {
    <T> T obtenerDatos(String json, Class <T> clase);
}
