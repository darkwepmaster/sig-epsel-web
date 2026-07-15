document.addEventListener('DOMContentLoaded', () => {
    // Añadir efecto de fade-in a las tarjetas
    const cards = document.querySelectorAll('.card');
    cards.forEach((card, index) => {
        card.style.opacity = '0';
        card.style.transform = 'translateY(20px)';
        card.style.transition = 'all 0.5s ease-out';
        
        setTimeout(() => {
            card.style.opacity = '1';
            card.style.transform = 'translateY(0)';
        }, 100 * index);
    });

    // Validación y animación del botón de submit en el formulario
    const form = document.querySelector('form');
    if (form) {
        form.addEventListener('submit', function(e) {
            const btn = this.querySelector('button[type="submit"]');
            if(btn) {
                const originalText = btn.innerHTML;
                btn.innerHTML = '<span class="spinner"></span> Procesando...';
                btn.style.opacity = '0.8';
                btn.disabled = true;
                
                // Si queremos simular una carga antes de que el form se envíe realmente:
                // e.preventDefault();
                // setTimeout(() => { this.submit(); }, 800);
            }
        });
    }

    // Alertas interactivas
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(alert => {
        alert.style.cursor = 'pointer';
        alert.title = 'Haz clic para cerrar';
        alert.addEventListener('click', function() {
            this.style.opacity = '0';
            setTimeout(() => this.style.display = 'none', 300);
        });
    });
});
