package com.david.library_docker.prompt;



public class AIPrompt {
    private AIPrompt(){}

    public static final String SYSTEM_PROMPT = """
    Dame la siguiente información de forma clara y concisa sobre el libro:
            
    - Autor
    - Año de la primera edición
    - Breve sinopsis (máximo 4 líneas)
    - No inventes datos, si no estás seguro, di libro desconocido.
    Libro: %s
""";
}
