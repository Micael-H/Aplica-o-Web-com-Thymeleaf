package com.portfolio.app;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class PortfolioController {

    // ── Rota principal: página inicial (Home + todas as seções) ──────────────
    @GetMapping("/")
    public String index(Model model) {

        // Dados do desenvolvedor enviados ao Thymeleaf
        model.addAttribute("nome", "Micael Humberto");
        model.addAttribute("titulo", "Desenvolvedor Full Stack");
        model.addAttribute("descricaoCurta",
                "Apaixonado por transformar ideias em soluções digitais elegantes.");

        // Habilidades
        List<String> habilidades = Arrays.asList(
                "Java", "Spring Boot", "Thymeleaf",
                "HTML5", "CSS3", "JavaScript",
                "MySQL", "Git", "Docker"
        );
        model.addAttribute("habilidades", habilidades);

        // Projetos
        List<Projeto> projetos = Arrays.asList(
                new Projeto(
                        "Sistema de Estoque",
                        "CRUD completo para gerenciamento de produtos, com autenticação de usuários e relatórios em PDF.",
                        "Java · Spring Boot · MySQL",
                        "📦",
                        "#"
                ),
                new Projeto(
                        "E-Commerce Web",
                        "Loja virtual responsiva com carrinho de compras, pagamento integrado e painel administrativo.",
                        "HTML · CSS · JavaScript · Node.js",
                        "🛒",
                        "#"
                ),
                new Projeto(
                        "App de Tarefas",
                        "Aplicativo de produtividade com drag-and-drop, notificações e sincronização em nuvem.",
                        "React · Firebase",
                        "✅",
                        "#"
                ),
                new Projeto(
                        "API RESTful",
                        "API completa para gerenciamento de biblioteca, com documentação Swagger e testes unitários.",
                        "Spring Boot · Swagger · JUnit",
                        "🔗",
                        "#"
                )
        );
        model.addAttribute("projetos", projetos);

        // Informações de contato
        model.addAttribute("email", "seuemail@exemplo.com");
        model.addAttribute("github", "https://github.com/seuusuario");
        model.addAttribute("linkedin", "https://linkedin.com/in/seuusuario");
        model.addAttribute("anoAtual", java.time.Year.now().getValue());

        return "index";  // → templates/index.html
    }

    // ── Rota dedicada para a seção de projetos (opcional / extra) ────────────
    @GetMapping("/projetos")
    public String projetos(Model model) {
        model.addAttribute("nome", "Micael Humberto");

        List<Projeto> projetos = Arrays.asList(
                new Projeto(
                        "Sistema de Estoque",
                        "CRUD completo para gerenciamento de produtos, com autenticação de usuários e relatórios em PDF.",
                        "Java · Spring Boot · MySQL",
                        "📦",
                        "#"
                ),
                new Projeto(
                        "E-Commerce Web",
                        "Loja virtual responsiva com carrinho de compras, pagamento integrado e painel administrativo.",
                        "HTML · CSS · JavaScript · Node.js",
                        "🛒",
                        "#"
                ),
                new Projeto(
                        "App de Tarefas",
                        "Aplicativo de produtividade com drag-and-drop, notificações e sincronização em nuvem.",
                        "React · Firebase",
                        "✅",
                        "#"
                ),
                new Projeto(
                        "API RESTful",
                        "API completa para gerenciamento de biblioteca, com documentação Swagger e testes unitários.",
                        "Spring Boot · Swagger · JUnit",
                        "🔗",
                        "#"
                )
        );
        model.addAttribute("projetos", projetos);
        return "projetos";  // → templates/projetos.html
    }

    // ── Rota sobre / sobre mim ────────────────────────────────────────────────
    @GetMapping("/sobre")
    public String sobre(Model model) {
        model.addAttribute("nome", "Seu Nome");
        model.addAttribute("titulo", "Desenvolvedor Full Stack");
        model.addAttribute("bio",
                "Sou desenvolvedor com experiência em aplicações web modernas. " +
                "Estudante de Sistemas de Informação, apaixonado por " +
                "tecnologia, design e código limpo.");
        model.addAttribute("localizacao", "São Paulo, Brasil");
        model.addAttribute("experiencia", "2+ anos");

        List<String> habilidades = Arrays.asList(
                "Java", "Spring Boot", "Thymeleaf",
                "HTML5", "CSS3", "JavaScript",
                "MySQL", "Git", "Docker"
        );
        model.addAttribute("habilidades", habilidades);
        return "sobre";  // → templates/sobre.html
    }
}
