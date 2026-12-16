package com.example.gestorTareas.model;


    public class TareasDTO{
        private Long id;

        private String titulo;

        private boolean completada;

        public TareasDTO() {
        }

        public TareasDTO(String titulo, boolean completada) {
            this.titulo = titulo;
            this.completada = completada;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitulo() {
            return titulo;
        }

        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public boolean isCompletada() {
            return completada;
        }

        public void setCompletada(boolean completada) {
            this.completada = completada;
        }
    }
