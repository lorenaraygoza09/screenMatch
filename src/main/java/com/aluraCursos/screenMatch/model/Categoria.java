package com.aluraCursos.screenMatch.model;

public enum Categoria {
    ACCION ("Action", "Acción", "accion"),
    ROMANCE ("Romance", "Romance", "romance"),
    COMEDIA("Comedy", "Comedia", "comedia"),
    DRAMA ("Drama", "Drama", "drama"),
    ANIME ("Animation", "Anime", "Animación","Animacion"),
    CRIMEN ("Crime", "Crimen", "crimen");

private String categoriaOmdb;
private String categoriaEspanol;
private String categoriaOtros;
private String categoriaOtros2;

    Categoria (String categoriaOmdb, String categoriaEspanol, String categoriaOtros, String categoriaOtros2){
        this.categoriaOmdb = categoriaOmdb;
        this.categoriaEspanol = categoriaEspanol;
        this.categoriaOtros = categoriaOtros;
        this.categoriaOtros2 = categoriaOtros2;
    }
    Categoria (String categoriaOmdb, String categoriaEspanol, String categoriaOtros){
        this.categoriaOmdb = categoriaOmdb;
        this.categoriaEspanol = categoriaEspanol;
        this.categoriaOtros = categoriaOtros;
        this.categoriaOtros2 = null;
    }

    public static Categoria fromString(String text){
        for (Categoria categoria : Categoria.values()){
            if (categoria.categoriaOmdb.equalsIgnoreCase(text)){
                return categoria;
            }
        }
        throw new IllegalArgumentException("La categoría/genero no fue encontrada: " + text);
    }

    public static Categoria fromEspanol(String text){
        for (Categoria categoria : Categoria.values()){
            if (categoria.categoriaEspanol.equalsIgnoreCase(text)
                    || categoria.categoriaOtros.equalsIgnoreCase(text)
                    || (categoria.categoriaOtros2 != null && categoria.categoriaOtros2.equalsIgnoreCase(text))) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("La categoría/genero no fue encontrada: " + text);
    }


}
