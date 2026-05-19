function applyTheme(theme) {
    const body = document.body;
    const themeBtn = document.getElementById('theme-toggle');

    if (theme === 'dark') {
        document.body.classList.remove('light-mode');
        body.classList.add('dark-mode');
        body.style.backgroundColor = "#1a1a1a";
        body.style.color = "#f5f5f5";
        if (themeBtn) themeBtn.innerText = '🌙'; // тёмный режим активен

        document.querySelectorAll('.card, .info-card, .menu-card, .cabin-card, .staff-card, .admin-container, .add-form, .flip-front, .flip-back').forEach(el => {
            el.style.backgroundColor = '#2a2118';
            el.style.borderColor = '#c5a059';
            el.style.color = '#f5f5f5';
        });

        const logo1 = document.getElementById('logo1');
        const logo2 = document.getElementById('logo2');
        const circle = document.querySelector('.logo-circle');
        const rect = document.querySelector('.logo-rect');
        if (logo1) logo1.src = 'черн1.jpg';
        if (logo2) logo2.src = 'черн2.jpg';
        if (circle) circle.style.background = '#121212';
        if (rect) rect.style.background = '#121212';

    } else {
        body.classList.remove('dark-mode');
        body.style.backgroundColor = "";
        body.style.color = "";
        document.body.classList.add('light-mode');
        if (themeBtn) themeBtn.innerText = '☀️'; // светлый режим активен

        document.querySelectorAll('.card, .info-card, .menu-card, .cabin-card, .staff-card, .admin-container, .add-form, .flip-front, .flip-back').forEach(el => {
            el.style.backgroundColor = '';
            el.style.borderColor = '';
            el.style.color = '';
        });

        const logo1 = document.getElementById('logo1');
        const logo2 = document.getElementById('logo2');
        const circle = document.querySelector('.logo-circle');
        const rect = document.querySelector('.logo-rect');
        if (logo1) logo1.src = 'logo.png';
        if (logo2) logo2.src = 'logo2.png';
        if (circle) circle.style.background = 'white';
        if (rect) rect.style.background = 'white';
    }
}

function toggleTheme() {
    const currentTheme = localStorage.getItem('theme');
    const newTheme = (currentTheme === 'dark') ? 'light' : 'dark';
    localStorage.setItem('theme', newTheme);
    applyTheme(newTheme);
}

document.addEventListener('DOMContentLoaded', () => {
    const savedTheme = localStorage.getItem('theme') || 'light';
    applyTheme(savedTheme);
});