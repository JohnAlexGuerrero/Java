package org.example.records;

public class Main {

    /*
        Un record es una estructura superior o igual que una clase,
        los enumerados o la interfaces pero que permiten conseguir algo parecido
        a lo que podemos hacer con las clases tradicionales, utilizando menos código
     */

    public record prestamoLibro(String codeBar, String title) {
        // optional: definir metodos

        /*
        * Limitaciones: No se puede agregar setters (es inmutable)
        *               Los campos no pueden ser modificados despues de la creación
        *               No se heredan de otros records ( son final implicitamente)
        *
        * Por que usarlos?
        *   Menos codido ideal para DTO, modelos simples
        *   Seguro inmutable por diseño
        *   Legible Sintaxis clara y concisa
        * */
    }

    public static void main(String[] args) {
        prestamoLibro libro = new prestamoLibro("209093289349893", "Redes Cisco");

        System.out.println(libro.title());
        System.out.println(libro.codeBar());
    }
}
