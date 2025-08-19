package br.com.alura.forum_hub.domain.topico;
import java.time.LocalDateTime;

public record ListaDadosTopico(
        Long id,
        String titulo,
        String mensagem,
        LocalDateTime dataCriacao,
        StatusTopico status,
        String nome,
        String curso
) {

    public ListaDadosTopico(DetalhamentoDadosTopico topico) {
        this(
                topico.id(),
                topico.titulo(),
                topico.mensagem(),
                topico.dataCriacao(),
                topico.status(),
                topico.autor().nome(),
                topico.curso().nome()
        );
    }
}