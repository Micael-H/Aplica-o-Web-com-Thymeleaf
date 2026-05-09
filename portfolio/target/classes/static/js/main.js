/* ═══════════════════════════════════════════════════════════════
   main.js — Portfolio interações
═══════════════════════════════════════════════════════════════ */

document.addEventListener('DOMContentLoaded', () => {

    // ── Navbar: scroll efeito ────────────────────────────────────
    const navbar = document.getElementById('navbar');
    if (navbar) {
        window.addEventListener('scroll', () => {
            navbar.classList.toggle('scrolled', window.scrollY > 50);
        });
    }

    // ── Navbar: active link por seção ────────────────────────────
    const sections = document.querySelectorAll('section[id]');
    const navLinks = document.querySelectorAll('.nav-link');

    const observerNav = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                navLinks.forEach(link => {
                    link.classList.toggle(
                        'active',
                        link.getAttribute('href') === '#' + entry.target.id
                    );
                });
            }
        });
    }, { threshold: 0.4 });

    sections.forEach(s => observerNav.observe(s));

    // ── Mobile Menu ──────────────────────────────────────────────
    const hamburger = document.getElementById('hamburger');
    const navList   = document.querySelector('.nav-links');

    if (hamburger && navList) {
        hamburger.addEventListener('click', () => {
            hamburger.classList.toggle('active');
            navList.classList.toggle('open');
        });

        // Fechar ao clicar em um link
        navList.querySelectorAll('a').forEach(link => {
            link.addEventListener('click', () => {
                hamburger.classList.remove('active');
                navList.classList.remove('open');
            });
        });
    }

    // ── Reveal on scroll ────────────────────────────────────────
    const revealEls = document.querySelectorAll(
        '.projeto-card, .skill-pill, .sobre-texto, .sobre-avatar, .contato-info, .contato-form'
    );
    revealEls.forEach(el => el.classList.add('reveal'));

    const revealObserver = new IntersectionObserver((entries) => {
        entries.forEach((entry, i) => {
            if (entry.isIntersecting) {
                setTimeout(() => {
                    entry.target.classList.add('visible');
                }, i * 80);
                revealObserver.unobserve(entry.target);
            }
        });
    }, { threshold: 0.15 });

    revealEls.forEach(el => revealObserver.observe(el));

    // ── Formulário de contato (simulado) ────────────────────────
    const form    = document.getElementById('contato-form');
    const success = document.getElementById('form-success');

    if (form && success) {
        form.addEventListener('submit', (e) => {
            e.preventDefault();

            const btn = form.querySelector('button[type="submit"]');
            btn.disabled = true;
            btn.textContent = 'Enviando...';

            // Simula envio com delay
            setTimeout(() => {
                form.reset();
                success.classList.add('show');
                btn.textContent = '✅ Enviado!';

                setTimeout(() => {
                    success.classList.remove('show');
                    btn.disabled = false;
                    btn.textContent = 'Enviar Mensagem 🚀';
                }, 4000);
            }, 1200);
        });
    }

    // ── Tipagem dinâmica no hero (efeito typewriter) ─────────────
    const roleEl = document.querySelector('.hero-role');
    if (roleEl) {
        const roles = [
            roleEl.textContent.trim(),
            'Estudante de ADS',
            'Backend Developer',
            'Apaixonado por Código'
        ];
        let roleIdx = 0;
        let charIdx = 0;
        let deleting = false;

        function typeWriter() {
            const current = roles[roleIdx];
            if (deleting) {
                charIdx--;
                roleEl.textContent = current.substring(0, charIdx);
                if (charIdx === 0) {
                    deleting = false;
                    roleIdx = (roleIdx + 1) % roles.length;
                    setTimeout(typeWriter, 400);
                    return;
                }
            } else {
                charIdx++;
                roleEl.textContent = current.substring(0, charIdx);
                if (charIdx === current.length) {
                    deleting = true;
                    setTimeout(typeWriter, 2200);
                    return;
                }
            }
            setTimeout(typeWriter, deleting ? 50 : 90);
        }

        // Inicia após a animação de entrada
        setTimeout(typeWriter, 1200);
    }
});
