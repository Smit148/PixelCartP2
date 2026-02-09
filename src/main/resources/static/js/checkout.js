// Checkout JavaScript

// Load checkout data
function loadCheckoutData() {
    const cart = getCart();

    if (cart.length === 0) {
        window.location.href = 'cart';
        return;
    }

    renderOrderSummary();
}

// Render order summary
function renderOrderSummary() {
    const cart = getCart();
    const { subtotal, tax, shipping, total } = calculateTotals();

    const orderItemsContainer = document.getElementById('orderItems');
    const orderSubtotal = document.getElementById('orderSubtotal');
    const orderShipping = document.getElementById('orderShipping');
    const orderTax = document.getElementById('orderTax');
    const orderTotal = document.getElementById('orderTotal');

    if (orderItemsContainer) {
        orderItemsContainer.innerHTML = cart.map(item => `
            <div class="order-item">
                <div>
                    <strong>${item.name}</strong>
                    <span class="text-muted-custom"> x${item.quantity}</span>
                </div>
                <div>${formatPrice(item.price * item.quantity)}</div>
            </div>
        `).join('');
    }

    if (orderSubtotal) orderSubtotal.textContent = formatPrice(subtotal);
    if (orderShipping) orderShipping.textContent = formatPrice(shipping);
    if (orderTax) orderTax.textContent = formatPrice(tax);
    if (orderTotal) orderTotal.textContent = formatPrice(total);
}

// Validate checkout form
function validateCheckoutForm(event) {
    event.preventDefault();

    let isValid = true;

    // Shipping information
    const fullName = document.getElementById('fullName').value;
    const email = document.getElementById('email').value;
    const phone = document.getElementById('phone').value;
    const address = document.getElementById('address').value;
    const city = document.getElementById('city').value;
    const state = document.getElementById('state').value;
    const zipCode = document.getElementById('zipCode').value;

    // Payment information
    const cardNumber = document.getElementById('cardNumber').value;
    const cardName = document.getElementById('cardName').value;
    const expiryDate = document.getElementById('expiryDate').value;
    const cvv = document.getElementById('cvv').value;

    // Validate shipping info
    if (fullName.trim().length < 2) {
        showCheckoutError('fullName', 'Please enter your full name');
        isValid = false;
    }

    if (!validateEmail(email)) {
        showCheckoutError('email', 'Please enter a valid email');
        isValid = false;
    }

    if (phone.length < 10) {
        showCheckoutError('phone', 'Please enter a valid phone number');
        isValid = false;
    }

    if (address.trim().length < 5) {
        showCheckoutError('address', 'Please enter your complete address');
        isValid = false;
    }

    if (city.trim().length < 2) {
        showCheckoutError('city', 'Please enter your city');
        isValid = false;
    }

    if (state.trim().length < 2) {
        showCheckoutError('state', 'Please enter your state');
        isValid = false;
    }

    if (zipCode.length < 5) {
        showCheckoutError('zipCode', 'Please enter a valid ZIP code');
        isValid = false;
    }

    // Validate payment info
    if (cardNumber.replace(/\s/g, '').length !== 16) {
        showCheckoutError('cardNumber', 'Please enter a valid 16-digit card number');
        isValid = false;
    }

    if (cardName.trim().length < 2) {
        showCheckoutError('cardName', 'Please enter the name on card');
        isValid = false;
    }

    if (!expiryDate.match(/^\d{2}\/\d{2}$/)) {
        showCheckoutError('expiryDate', 'Please enter expiry date in MM/YY format');
        isValid = false;
    }

    if (cvv.length !== 3) {
        showCheckoutError('cvv', 'Please enter a valid 3-digit CVV');
        isValid = false;
    }

    if (isValid) {
        processOrder();
    }

    return false;
}

// Process order
function processOrder() {
    const { subtotal, tax, shipping, total } = calculateTotals();
    const cart = getCart();

    // Get form data
    const fullName = document.getElementById('fullName').value;
    const email = document.getElementById('email').value;
    const phone = document.getElementById('phone').value;
    const address = document.getElementById('address').value;
    const city = document.getElementById('city').value;
    const state = document.getElementById('state').value;
    const zipCode = document.getElementById('zipCode').value;

    // Generate order number
    const orderNumber = 'ORD-' + Date.now();

    // Get current date
    const orderDate = new Date().toLocaleDateString('en-IN', {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });

    // Create order object
    const order = {
        orderNumber: orderNumber,
        orderDate: orderDate,
        items: cart,
        total: total,
        billing: {
            fullName: fullName,
            email: email,
            phone: phone,
            address: address,
            city: city,
            state: state,
            zip: zipCode
        }
    };

    // Save order to sessionStorage for order summary page
    sessionStorage.setItem('lastOrder', JSON.stringify(order));

    // Save order to localStorage for order history
    const orders = JSON.parse(localStorage.getItem('pixelCartOrders') || '[]');
    orders.push(order);
    localStorage.setItem('pixelCartOrders', JSON.stringify(orders));

    // Clear cart
    clearCart();

    // Redirect to order summary page
    window.location.href = '/order_summary';
}

// Show checkout error
function showCheckoutError(inputId, message) {
    const input = document.getElementById(inputId);
    input.classList.add('is-invalid');

    const formGroup = input.closest('.mb-3');
    let errorDiv = formGroup.querySelector('.invalid-feedback');

    if (!errorDiv) {
        errorDiv = document.createElement('div');
        errorDiv.className = 'invalid-feedback';
        formGroup.appendChild(errorDiv);
    }

    errorDiv.textContent = message;
    errorDiv.style.display = 'block';
}

// Format card number input
function formatCardNumber(input) {
    let value = input.value.replace(/\s/g, '');
    let formattedValue = value.match(/.{1,4}/g)?.join(' ') || value;
    input.value = formattedValue;
}

// Format expiry date input
function formatExpiryDate(input) {
    let value = input.value.replace(/\D/g, '');
    if (value.length >= 2) {
        value = value.slice(0, 2) + '/' + value.slice(2, 4);
    }
    input.value = value;
}

// Toggle billing address
function toggleBillingAddress() {
    const sameAsShipping = document.getElementById('sameAsShipping').checked;
    const billingSection = document.getElementById('billingAddressSection');

    if (billingSection) {
        billingSection.style.display = sameAsShipping ? 'none' : 'block';
    }
}

// Initialize checkout page
document.addEventListener('DOMContentLoaded', function () {
    if (document.getElementById('checkoutForm')) {
        loadCheckoutData();

        // Add input formatters
        const cardNumberInput = document.getElementById('cardNumber');
        if (cardNumberInput) {
            cardNumberInput.addEventListener('input', function () {
                formatCardNumber(this);
            });
        }

        const expiryDateInput = document.getElementById('expiryDate');
        if (expiryDateInput) {
            expiryDateInput.addEventListener('input', function () {
                formatExpiryDate(this);
            });
        }

        // Clear errors on input
        const inputs = document.querySelectorAll('#checkoutForm input');
        inputs.forEach(input => {
            input.addEventListener('input', function () {
                this.classList.remove('is-invalid');
                const errorDiv = this.closest('.mb-3').querySelector('.invalid-feedback');
                if (errorDiv) {
                    errorDiv.style.display = 'none';
                }
            });
        });
    }
});
