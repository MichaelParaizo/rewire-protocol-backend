package com.rewire.backend.config;

import com.rewire.backend.model.LibraryArticle;
import com.rewire.backend.model.Phase;
import com.rewire.backend.model.SosAudio;
import com.rewire.backend.model.SosPrompt;
import com.rewire.backend.repository.LibraryArticleRepository;
import com.rewire.backend.repository.PhaseRepository;
import com.rewire.backend.repository.SosAudioRepository;
import com.rewire.backend.repository.SosPromptRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * ============================================================================
 * TEMPORARIO - REMOVER DEPOIS.
 *
 * Popula dados de exemplo (fases, biblioteca, SOS) so para dar massa de
 * teste em desenvolvimento - conteudo de verdade vai ser cadastrado depois
 * por uma area de admin. Cada bloco so insere se a tabela correspondente
 * estiver vazia, entao e seguro rodar em todo start da aplicacao.
 * ============================================================================
 */
@Slf4j
@Component
@Order(2) // roda depois do DevUserSeeder
@RequiredArgsConstructor
public class DevContentSeeder implements CommandLineRunner {

    private final PhaseRepository phaseRepository;
    private final LibraryArticleRepository libraryArticleRepository;
    private final SosPromptRepository sosPromptRepository;
    private final SosAudioRepository sosAudioRepository;

    @Override
    public void run(String... args) {
        seedPhases();
        seedLibraryArticles();
        seedSosPrompts();
        seedSosAudios();
    }

    private void seedPhases() {
        if (phaseRepository.count() > 0) {
            return;
        }

        phaseRepository.save(phase(0, "Fase 00 - Preparacao", "Antes de comecar",
                "Conteudo de exemplo: nesta fase voce organiza o ambiente e define seu motivo principal "
                        + "para iniciar o protocolo das proximas 72 horas.",
                0));
        phaseRepository.save(phase(1, "Fase 01 - Primeiras 24h", "O periodo mais dificil",
                "Conteudo de exemplo: as primeiras 24 horas concentram o pico do desconforto. "
                        + "Este capitulo traz tecnicas para atravessar esse periodo.",
                1));
        phaseRepository.save(phase(2, "Fase 02 - Resistindo ao impulso", "Segurando a virada",
                "Conteudo de exemplo: entre 24h e 48h os impulsos costumam vir em ondas. "
                        + "Aqui ficam estrategias praticas para cada uma delas.",
                2));
        phaseRepository.save(phase(3, "Fase 03 - Consolidando a mudanca", "Fechando o ciclo de 72h",
                "Conteudo de exemplo: nas ultimas horas o foco muda para consolidar o que foi construido "
                        + "e planejar os proximos passos depois do protocolo.",
                3));

        log.warn("[DEV-SEED] 4 fases de exemplo inseridas.");
    }

    private void seedLibraryArticles() {
        if (libraryArticleRepository.count() > 0) {
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        libraryArticleRepository.save(article(
                "Por que o cerebro busca recompensas rapidas", "Entendendo o mecanismo por tras do impulso",
                "Conteudo de exemplo (artigo gratuito): explicacao introdutoria sobre o circuito de "
                        + "recompensa e por que ele pesa tanto nos primeiros dias.",
                "https://example.com/images/artigo-recompensa.jpg", now.minusDays(1), false));

        libraryArticleRepository.save(article(
                "Os primeiros sinais de recaida", "Como perceber a tempo",
                "Conteudo de exemplo (artigo premium): sinais de alerta comuns nas semanas seguintes "
                        + "ao protocolo, com um checklist detalhado.",
                "https://example.com/images/artigo-sinais.jpg", now.minusDays(3), true));

        libraryArticleRepository.save(article(
                "Como montar sua rede de apoio", "Voce nao precisa fazer isso sozinho",
                "Conteudo de exemplo (artigo gratuito): passo a passo para identificar e acionar "
                        + "pessoas de confianca durante o processo.",
                "https://example.com/images/artigo-rede-apoio.jpg", now.minusDays(5), false));

        libraryArticleRepository.save(article(
                "Rotina matinal para os primeiros 90 dias", "Estrutura reduz decisao no impulso",
                "Conteudo de exemplo (artigo premium): um roteiro de rotina matinal detalhado, "
                        + "com variacoes para dias mais dificeis.",
                "https://example.com/images/artigo-rotina.jpg", now.minusDays(7), true));

        libraryArticleRepository.save(article(
                "Entendendo a fissura (craving)", "O que esta acontecendo no seu corpo",
                "Conteudo de exemplo (artigo gratuito): explicacao sobre a curva temporal de uma "
                        + "fissura e por que ela sempre passa.",
                "https://example.com/images/artigo-fissura.jpg", now.minusDays(10), false));

        log.warn("[DEV-SEED] 5 artigos de biblioteca inseridos (3 gratuitos, 2 premium).");
    }

    private void seedSosPrompts() {
        if (sosPromptRepository.count() > 0) {
            return;
        }

        sosPromptRepository.save(prompt(1, "Respire",
                "Conteudo de exemplo: pare por 60 segundos e faca 4 respiracoes lentas antes de qualquer decisao."));
        sosPromptRepository.save(prompt(2, "Pergunte a si mesmo",
                "Conteudo de exemplo: o que eu vou sentir daqui 10 minutos se eu ceder agora?"));
        sosPromptRepository.save(prompt(3, "Ligue para alguem",
                "Conteudo de exemplo: escolha uma pessoa da sua rede de apoio e mande uma mensagem agora, "
                        + "mesmo que curta."));
        sosPromptRepository.save(prompt(4, "Lembre seu motivo",
                "Conteudo de exemplo: releia o motivo que voce escreveu na Fase 00 antes de decidir qualquer coisa."));

        log.warn("[DEV-SEED] 4 prompts de SOS inseridos.");
    }

    private void seedSosAudios() {
        if (sosAudioRepository.count() > 0) {
            return;
        }

        sosAudioRepository.save(audio("Respiracao guiada 3 minutos",
                "Audio curto de respiracao guiada para momentos de crise.",
                "https://example.com/audio/respiracao-3min.mp3", false));

        sosAudioRepository.save(audio("Audio de acolhimento",
                "Uma mensagem curta de acolhimento para ouvir quando o impulso aparecer.",
                "https://example.com/audio/acolhimento.mp3", false));

        sosAudioRepository.save(audio("Meditacao guiada completa (15 min)",
                "Meditacao guiada mais longa, indicada para momentos de crise mais intensos.",
                "https://example.com/audio/meditacao-15min.mp3", true));

        log.warn("[DEV-SEED] 3 audios de SOS inseridos (2 gratuitos, 1 premium).");
    }

    private Phase phase(int phaseNumber, String title, String subtitle, String content, int orderIndex) {
        Phase phase = new Phase();
        phase.setPhaseNumber(phaseNumber);
        phase.setTitle(title);
        phase.setSubtitle(subtitle);
        phase.setContent(content);
        phase.setOrderIndex(orderIndex);
        return phase;
    }

    private LibraryArticle article(String title, String subtitle, String content, String imageUrl,
            LocalDateTime publishedAt, boolean isPremium) {
        LibraryArticle article = new LibraryArticle();
        article.setTitle(title);
        article.setSubtitle(subtitle);
        article.setContent(content);
        article.setImageUrl(imageUrl);
        article.setPublishedAt(publishedAt);
        article.setPremium(isPremium);
        return article;
    }

    private SosPrompt prompt(int promptNumber, String title, String content) {
        SosPrompt prompt = new SosPrompt();
        prompt.setPromptNumber(promptNumber);
        prompt.setTitle(title);
        prompt.setContent(content);
        return prompt;
    }

    private SosAudio audio(String title, String description, String audioUrl, boolean isPremium) {
        SosAudio audio = new SosAudio();
        audio.setTitle(title);
        audio.setDescription(description);
        audio.setAudioUrl(audioUrl);
        audio.setPremium(isPremium);
        return audio;
    }
}
