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

// ========== СОВРЕМЕННОЕ МЕНЮ И КОРЗИНА ==========

// Пример данных меню
const menuData = {
    'Супы': [
        { id: 1, name: 'Традиционный лагман', description: 'Классический узбекский суп с лапшой', price: 250 },
        { id: 2, name: 'Шурпа', description: 'Густой мясной суп с овощами', price: 280 },
        { id: 3, name: 'Кульджа мачи', description: 'Рыбный суп с пряностями', price: 300 }
    ],
    'Основные блюда': [
        { id: 4, name: 'Плов узбекский', description: 'Ароматный плов с мясом и морковью', price: 320 },
        { id: 5, name: 'Шашлык', description: 'Мясо маринованное и приготовленное на углях', price: 350 },
        { id: 6, name: 'Манты', description: 'Паровые пельмени с мясом', price: 280 }
    ]
};

// Корзина
let cart = [];

// Отобразить меню
function renderMenu() {
    const container = document.getElementById('menuContainer');
    if (!container) return;

    container.innerHTML = '';

    for (const [category, items] of Object.entries(menuData)) {
        const categoryHeading = document.createElement('div');
        categoryHeading.style.cssText = 'grid-column: 1/-1; font-family: Montserrat; font-size: 1.8rem; color: var(--dark-text); margin-top: 2rem; margin-bottom: 1rem; border-bottom: 2px solid var(--accent-orange); padding-bottom: 1rem;';
        categoryHeading.textContent = category;
        container.appendChild(categoryHeading);

        items.forEach(item => {
            const card = document.createElement('div');
            card.className = 'menu-card';
            card.innerHTML = `
                <div style="width: 100%; height: 200px; background: linear-gradient(135deg, #f0f0f0, #e8e8e8); display: flex; align-items: center; justify-content: center;">
                    <div style="text-align: center; color: #999;">
                        <div style="font-size: 3rem; margin-bottom: 0.5rem;">🍽️</div>
                        <p style="margin: 0;">Фото блюда</p>
                    </div>
                </div>
                <div class="card-info">
                    <div>
                        <h3>${item.name}</h3>
                        <p>${item.description}</p>
                    </div>
                    <div class="card-footer">
                        <span class="price-tag">${item.price}₽</span>
                        <button class="btn-add-cart" onclick="addToCart(${item.id}, '${item.name}', ${item.price}, event)">
                            + Добавить
                        </button>
                    </div>
                </div>
            `;
            container.appendChild(card);
        });
    }

    const loading = document.getElementById('loading');
    if (loading) loading.style.display = 'none';
}

// Добавить в корзину
function addToCart(id, name, price, event) {
    const existingItem = cart.find(item => item.id === id);
    
    if (existingItem) {
        existingItem.quantity++;
    } else {
        cart.push({ id, name, price, quantity: 1 });
    }

    updateCartUI();
    showCartBar();
    
    // Feedback
    const btn = event.target;
    btn.textContent = '✓ Добавлено';
    btn.style.backgroundColor = 'var(--accent-warm)';
    setTimeout(() => {
        btn.textContent = '+ Добавить';
        btn.style.backgroundColor = 'var(--accent-orange)';
    }, 1500);
}

// Обновить отображение корзины
function updateCartUI() {
    const cartCount = document.getElementById('cartCount');
    const cartTotal = document.getElementById('cartTotal');
    
    if (!cartCount || !cartTotal) return;

    const count = cart.reduce((sum, item) => sum + item.quantity, 0);
    const total = cart.reduce((sum, item) => sum + (item.price * item.quantity), 0);

    cartCount.textContent = count;
    cartTotal.textContent = total + '₽';
}

// Показать панель корзины
function showCartBar() {
    const cartBar = document.getElementById('cartBar');
    if (cartBar) cartBar.classList.add('visible');
}

// Очистить корзину
function clearCart() {
    if (!confirm('Вы уверены? Это очистит корзину.')) return;
    cart = [];
    updateCartUI();
    const cartBar = document.getElementById('cartBar');
    if (cartBar) cartBar.classList.remove('visible');
}

// Оформить заказ
function placeOrder() {
    if (cart.length === 0) {
        alert('Корзина пуста!');
        return;
    }
    
    const cartSummary = cart.map(item => `${item.name} x${item.quantity}`).join(', ');
    const total = cart.reduce((sum, item) => sum + (item.price * item.quantity), 0);
    
    alert(`Заказ:\n${cartSummary}\n\nСумма: ${total}₽\n\nСпасибо за заказ!`);
    window.location.href = '/booking.html';
}

// Инициализация
document.addEventListener('DOMContentLoaded', () => {
    renderMenu();
});

// Navbar scroll effect
window.addEventListener('scroll', () => {
    const nav = document.querySelector('nav');
    if (nav) {
        nav.classList.toggle('scrolled', window.scrollY > 50);
    }
});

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