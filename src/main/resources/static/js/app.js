(function () {
  const toggle = document.getElementById('menu-toggle');
  const nav = document.getElementById('main-nav');
  if (toggle && nav) {
    function closeMenu() {
      toggle.setAttribute('aria-expanded', 'false');
      toggle.setAttribute('aria-label', 'Abrir menú');
      nav.classList.remove('open');
      document.body.classList.remove('menu-open');
    }
    toggle.addEventListener('click', function () {
      const open = toggle.getAttribute('aria-expanded') === 'true';
      if (open) { closeMenu(); return; }
      toggle.setAttribute('aria-expanded', 'true');
      toggle.setAttribute('aria-label', 'Cerrar menú');
      nav.classList.add('open');
      document.body.classList.add('menu-open');
    });
    document.addEventListener('keydown', function (e) {
      if (toggle.getAttribute('aria-expanded') !== 'true') return;
      if (e.key === 'Escape') { closeMenu(); toggle.focus(); return; }
      if (e.key === 'Tab') {
        const items = Array.prototype.slice.call(nav.querySelectorAll('a[href], button:not([disabled])')).concat([toggle]);
        const first = items[0], last = items[items.length - 1];
        if (e.shiftKey && document.activeElement === first) { e.preventDefault(); last.focus(); }
        else if (!e.shiftKey && document.activeElement === last) { e.preventDefault(); first.focus(); }
      }
    });
    document.addEventListener('click', function (e) {
      if (toggle.getAttribute('aria-expanded') !== 'true') return;
      if (!nav.contains(e.target) && !toggle.contains(e.target)) closeMenu();
    });
    window.addEventListener('resize', function(){ if (window.innerWidth > 900) { document.body.classList.remove('menu-open'); } });
  }

  // Contador de caracteres del mensaje de contacto
  const mensaje = document.getElementById('mensaje');
  const count = document.getElementById('mensaje-count');
  if (mensaje && count) {
    const max = mensaje.getAttribute('maxlength') || '500';
    function updateCount() { count.textContent = mensaje.value.length + ' / ' + max; }
    mensaje.addEventListener('input', updateCount);
    updateCount();
  }

  // Enfocar alertas visibles (éxito/error) para accesibilidad
  const alert = document.querySelector('.alert[tabindex="-1"]');
  if (alert) { alert.focus({ preventScroll: false }); }

  // Recomendación diferida (para practicar esperas explícitas)
  const recBtn = document.getElementById('btn-recomendacion');
  const rec = document.getElementById('recomendacion');
  if (recBtn && rec) {
    recBtn.addEventListener('click', function () {
      recBtn.disabled = true;
      recBtn.textContent = 'Cargando recomendación...';
      setTimeout(function () {
        rec.hidden = false;
        recBtn.textContent = 'Recomendación lista';
        recBtn.setAttribute('aria-expanded', 'true');
      }, 1200);
    });
  }
})();
