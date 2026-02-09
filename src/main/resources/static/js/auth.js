// Authentication JavaScript

// Toggle password visibility
function togglePassword(inputId, iconId) {
    const input = document.getElementById(inputId);
    const icon = document.getElementById(iconId);

    if (input.type === 'password') {
        input.type = 'text';
        icon.classList.remove('fa-eye');
        icon.classList.add('fa-eye-slash');
    } else {
        input.type = 'password';
        icon.classList.remove('fa-eye-slash');
        icon.classList.add('fa-eye');
    }
}

// Validate email
function validateEmail(email) {
    const re = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return re.test(email);
}

// Check password strength
function checkPasswordStrength(password) {
    let strength = 0;

    if (password.length >= 8) strength++;
    if (password.match(/[a-z]+/)) strength++;
    if (password.match(/[A-Z]+/)) strength++;
    if (password.match(/[0-9]+/)) strength++;
    if (password.match(/[$@#&!]+/)) strength++;

    return strength;
}

// Update password strength indicator
function updatePasswordStrength() {
    const password = document.getElementById('signupPassword');
    const strengthBar = document.getElementById('passwordStrength');

    if (!password || !strengthBar) return;

    const strength = checkPasswordStrength(password.value);

    strengthBar.className = 'password-strength';

    if (password.value.length === 0) {
        strengthBar.style.width = '0%';
    } else if (strength <= 2) {
        strengthBar.classList.add('strength-weak');
    } else if (strength <= 4) {
        strengthBar.classList.add('strength-medium');
    } else {
        strengthBar.classList.add('strength-strong');
    }
}

// Sign In Form Validation
function validateSignIn(event) {
    event.preventDefault();

    const email = document.getElementById('signinEmail').value;
    const password = document.getElementById('signinPassword').value;

    let isValid = true;

    // Email validation
    if (!validateEmail(email)) {
        showError('signinEmail', 'Please enter a valid email address');
        isValid = false;
    } else {
        clearError('signinEmail');
    }

    // Password validation
    if (password.length < 6) {
        showError('signinPassword', 'Password must be at least 6 characters');
        isValid = false;
    } else {
        clearError('signinPassword');
    }

    if (isValid) {
        // Simulate sign in
        const users = JSON.parse(localStorage.getItem('pixelCartUsers') || '[]');
        const user = users.find(u => u.email === email && u.password === password);

        if (user) {
            localStorage.setItem('pixelCartCurrentUser', JSON.stringify(user));
            showToast('Sign in successful!', 'success');
            setTimeout(() => {
                window.location.href = '/';
            }, 1000);
        } else {
            showToast('Invalid email or password', 'danger');
        }
    }

    return false;
}

// Sign Up Form Validation
function validateSignUp(event) {
    event.preventDefault();

    const name = document.getElementById('signupName').value;
    const email = document.getElementById('signupEmail').value;
    const password = document.getElementById('signupPassword').value;
    const confirmPassword = document.getElementById('confirmPassword').value;
    const terms = document.getElementById('termsCheckbox').checked;

    let isValid = true;

    // Name validation
    if (name.trim().length < 2) {
        showError('signupName', 'Please enter your full name');
        isValid = false;
    } else {
        clearError('signupName');
    }

    // Email validation
    if (!validateEmail(email)) {
        showError('signupEmail', 'Please enter a valid email address');
        isValid = false;
    } else {
        clearError('signupEmail');
    }

    // Password validation
    const strength = checkPasswordStrength(password);
    if (strength < 3) {
        showError('signupPassword', 'Password is too weak. Use uppercase, lowercase, numbers, and symbols');
        isValid = false;
    } else {
        clearError('signupPassword');
    }

    // Confirm password validation
    if (password !== confirmPassword) {
        showError('confirmPassword', 'Passwords do not match');
        isValid = false;
    } else {
        clearError('confirmPassword');
    }

    // Terms validation
    if (!terms) {
        showToast('Please accept the terms and conditions', 'warning');
        isValid = false;
    }

    if (isValid) {
        // Save user
        const users = JSON.parse(localStorage.getItem('pixelCartUsers') || '[]');

        // Check if email already exists
        if (users.find(u => u.email === email)) {
            showToast('Email already registered', 'danger');
            return false;
        }

        users.push({ name, email, password });
        localStorage.setItem('pixelCartUsers', JSON.stringify(users));

        showToast('Account created successfully!', 'success');
        setTimeout(() => {
            window.location.href = 'signin';
        }, 1000);
    }

    return false;
}

// Show error message
function showError(inputId, message) {
    const input = document.getElementById(inputId);
    const formGroup = input.closest('.mb-3');

    input.classList.add('is-invalid');

    let errorDiv = formGroup.querySelector('.invalid-feedback');
    if (!errorDiv) {
        errorDiv = document.createElement('div');
        errorDiv.className = 'invalid-feedback';
        formGroup.appendChild(errorDiv);
    }
    errorDiv.textContent = message;
    errorDiv.style.display = 'block';
}

// Clear error message
function clearError(inputId) {
    const input = document.getElementById(inputId);
    const formGroup = input.closest('.mb-3');

    input.classList.remove('is-invalid');

    const errorDiv = formGroup.querySelector('.invalid-feedback');
    if (errorDiv) {
        errorDiv.style.display = 'none';
    }
}

// Check if user is logged in
function checkAuth() {
    const user = localStorage.getItem('pixelCartCurrentUser');
    return user !== null;
}

// Get current user
function getCurrentUser() {
    return JSON.parse(localStorage.getItem('pixelCartCurrentUser') || 'null');
}

// Sign out
function signOut() {
    localStorage.removeItem('pixelCartCurrentUser');
    showToast('Signed out successfully', 'info');
    setTimeout(() => {
        window.location.href = '/';
    }, 1000);
}

// Initialize auth page
document.addEventListener('DOMContentLoaded', function () {
    // Add password strength listener
    const signupPassword = document.getElementById('signupPassword');
    if (signupPassword) {
        signupPassword.addEventListener('input', updatePasswordStrength);
    }
});
