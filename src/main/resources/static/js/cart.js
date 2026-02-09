// Cart Management JavaScript

// Add item to cart
function addToCart(product) {
    const cart = getCart();
    const existingItem = cart.find(item => item.id === product.id);

    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({
            id: product.id,
            name: product.name,
            price: product.price,
            image: product.image,
            category: product.category,
            quantity: 1
        });
    }

    saveCart(cart);
    showToast(`${product.name} added to cart!`, 'success');
}

// Remove item from cart
function removeFromCart(productId) {
    let cart = getCart();
    cart = cart.filter(item => item.id !== productId);
    saveCart(cart);
    renderCart();
    showToast('Item removed from cart', 'info');
}

// Update item quantity
function updateQuantity(productId, change) {
    const cart = getCart();
    const item = cart.find(item => item.id === productId);

    if (item) {
        item.quantity += change;

        if (item.quantity <= 0) {
            removeFromCart(productId);
            return;
        }

        saveCart(cart);
        renderCart();
    }
}

// Calculate cart totals
function calculateTotals() {
    const cart = getCart();
    const subtotal = cart.reduce((sum, item) => sum + (item.price * item.quantity), 0);
    const tax = subtotal * 0.18; // 18% GST
    const shipping = subtotal > 0 ? 50 : 0; // ₹50 shipping
    const total = subtotal + tax + shipping;

    return { subtotal, tax, shipping, total };
}

// Render cart items
function renderCart() {
    const cart = getCart();
    const cartItemsContainer = document.getElementById('cartItems');
    const emptyCartMessage = document.getElementById('emptyCart');
    const cartSummary = document.getElementById('cartSummary');

    if (!cartItemsContainer) return;

    if (cart.length === 0) {
        cartItemsContainer.style.display = 'none';
        if (emptyCartMessage) emptyCartMessage.style.display = 'block';
        if (cartSummary) cartSummary.style.display = 'none';
        return;
    }

    cartItemsContainer.style.display = 'block';
    if (emptyCartMessage) emptyCartMessage.style.display = 'none';
    if (cartSummary) cartSummary.style.display = 'block';

    cartItemsContainer.innerHTML = cart.map(item => `
        <div class="cart-item fade-in">
            <div class="row align-items-center">
                <div class="col-md-2 col-3">
                    <img src="${item.image}" alt="${item.name}" class="cart-item-image">
                </div>
                <div class="col-md-4 col-9">
                    <h5 class="text-light mb-1">${item.name}</h5>
                    <p class="text-muted-custom mb-0">${item.category}</p>
                </div>
                <div class="col-md-2 col-4 text-center">
                    <p class="text-primary-custom mb-0 fw-bold">${formatPrice(item.price)}</p>
                </div>
                <div class="col-md-3 col-4">
                    <div class="quantity-controls">
                        <button class="quantity-btn" onclick="updateQuantity('${item.id}', -1)">-</button>
                        <span class="quantity-display">${item.quantity}</span>
                        <button class="quantity-btn" onclick="updateQuantity('${item.id}', 1)">+</button>
                    </div>
                </div>
                <div class="col-md-1 col-4 text-end">
                    <button class="btn btn-danger btn-sm" onclick="removeFromCart('${item.id}')">
                        <i class="fas fa-trash"></i>
                    </button>
                </div>
            </div>
        </div>
    `).join('');

    updateCartSummary();
}

// Update cart summary
function updateCartSummary() {
    const { subtotal, tax, shipping, total } = calculateTotals();
    const cart = getCart();
    const itemCount = cart.reduce((sum, item) => sum + item.quantity, 0);

    const summaryElement = document.getElementById('cartSummaryContent');
    if (summaryElement) {
        summaryElement.innerHTML = `
            <h4 class="text-primary-custom mb-4">Order Summary</h4>
            <div class="summary-row">
                <span>Items (${itemCount})</span>
                <span>${formatPrice(subtotal)}</span>
            </div>
            <div class="summary-row">
                <span>Shipping</span>
                <span>${formatPrice(shipping)}</span>
            </div>
            <div class="summary-row">
                <span>Tax (18% GST)</span>
                <span>${formatPrice(tax)}</span>
            </div>
            <div class="summary-row summary-total">
                <span>Total</span>
                <span>${formatPrice(total)}</span>
            </div>
            <a href="checkout" class="btn btn-primary-custom w-100 mt-3">
                Proceed to Checkout
            </a>
            <a href="/" class="btn btn-outline-light w-100 mt-2">
                Continue Shopping
            </a>
        `;
    }
}

// Clear cart
function clearCart() {
    localStorage.setItem('pixelCart', JSON.stringify([]));
    updateCartBadge();
    if (typeof renderCart === 'function') {
        renderCart();
    }
}

// Initialize cart page
if (document.getElementById('cartItems')) {
    document.addEventListener('DOMContentLoaded', renderCart);
}
