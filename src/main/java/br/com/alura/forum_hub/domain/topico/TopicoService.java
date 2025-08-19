package br.com.alura.forum_hub.domain.topico;

import br.com.alura.forum_hub.domain.curso.Curso;
import br.com.alura.forum_hub.domain.usuario.Usuario;
import br.com.alura.forum_hub.repository.CursoRepository;
import br.com.alura.forum_hub.repository.TopicosRepository;
import br.com.alura.forum_hub.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

    @Autowired
    private TopicosRepository topicoRepositorio;

    @Autowired
    private UsuarioRepository usuarioRepositorio;

    @Autowired
    private CursoRepository cursoRepositorio;

    @Transactional
    public DetalhamentoDadosTopico cadastrar(CadastroDadosTopico dados) {
        verificaTopicoExistente(dados.titulo(), dados.mensagem());

        Usuario usuario = usuarioRepositorio.findById(dados.idAutor()).get();
        Curso curso = cursoRepositorio.findById(dados.idAutor()).get();

        Topico novoTopico = new Topico(dados.titulo(), dados.mensagem(), usuario, curso);
        topicoRepositorio.save(novoTopico);

        return new DetalhamentoDadosTopico(novoTopico);
    }

    public Page<ListaDadosTopico> listar(Pageable paginacao) {
        return topicoRepositorio.findAllByAtivoTrue(paginacao)
                .map(DetalhamentoDadosTopico::new)
                .map(ListaDadosTopico::new);
    }

    @Transactional
    public DetalhamentoDadosTopico atualizar(AtualizacaoDadosTopico dados) {
        verificaTopicoExistente(dados.titulo(), dados.mensagem());

        var topico = topicoRepositorio.findById(dados.id()).get();
        topico.atualizarInfoTopico(dados);

        return new DetalhamentoDadosTopico(topico);
    }

    public DetalhamentoDadosTopico detalhar(Long id) {
        var topico = topicoRepositorio.findById(id).get();

        return new DetalhamentoDadosTopico(topico);
    }

    @Transactional
    public void deletar(Long id) {
        var topico = topicoRepositorio.getReferenceById(id);
        topico.desativar();
    }

    private void verificaTopicoExistente(String titulo, String mensagem) {
        if (topicoRepositorio.existsByTituloAndMensagem(titulo, mensagem)) {
            throw new IllegalStateException("Já existe um topico idêntico a este!");
        }
    }
}