document.addEventListener('DOMContentLoaded', () => {
    const form = document.querySelector('form');
    const submitBtn = document.getElementById('registerBtn');
    const passwordInput = document.getElementById('password');
    const requirementsList = document.getElementById('password-requirements');
    const hintBox = document.querySelector('.password-hint');


// password rules and visual updates
    function evaluatePassword(value) {
        const rules = {
            length: value.length >= 8,
            upper: /[A-Z]/.test(value),
            lower: /[a-z]/.test(value),
            number: /[0-9]/.test(value),
            special: /[^A-Za-z0-9]/.test(value)
        };

        if (requirementsList) {
            Object.entries(rules).forEach(([ruleName, ok]) => {
                const item = requirementsList.querySelector(
                    `li[data-rule="${ruleName}"]`
                );
                if (!item) return;
                item.classList.toggle('pw-valid', ok);
                item.classList.toggle('pw-invalid', !ok);
            });
        }

        // field is valid only if all rules pass
        return Object.values(rules).every(Boolean);
    }

    if (passwordInput && hintBox) {
        // show hint on focus
        passwordInput.addEventListener('focus', () => {
            hintBox.classList.add('active');
        });

        // hide hint whenever user leaves the field
        passwordInput.addEventListener('blur', () => {
            hintBox.classList.remove('active');
        });

        // keep updating rules while typing
        passwordInput.addEventListener('input', () => {
            hintBox.classList.add('active');
            evaluatePassword(passwordInput.value || '');
        });

        // initial pass in case of browser autofill
        evaluatePassword(passwordInput.value || '');
    }

    /* field definitions */

    const fields = {
        username: {
            input: document.getElementById('username'),
            feedback: document.getElementById('usernameFeedback'),
            validate: v => v.trim().length >= 8,
            message: 'Username must be at least 8 characters long.',
            touched: false
        },
        fullName: {
            input: document.getElementById('fullName'),
            feedback: document.getElementById('fullNameFeedback'),
            validate: v => v.trim().length > 0,
            message: 'Full name is required.',
            touched: false
        },
        email: {
            input: document.getElementById('email'),
            feedback: document.getElementById('emailFeedback'),
            validate: v => /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(v.trim()),
            message: 'Enter a valid email address.',
            touched: false
        },
        telephone: {
            input: document.getElementById('telephone'),
            feedback: document.getElementById('telephoneFeedback'),
            validate: v => /^(\+44\s?7\d{3}\s?\d{6}|0\s?7\d{3}\s?\d{6})$/.test(v.trim()),
            message: 'Enter a valid UK mobile number starting with +44 or 07.',
            touched: false
        },
        password: {
            input: passwordInput,
            feedback: document.getElementById('passwordFeedback'),
            validate: v => evaluatePassword(v || ''),
            message: 'Password does not meet the required criteria.',
            touched: false
        },
        confirmPassword: {
            input: document.getElementById('confirmPassword'),
            feedback: document.getElementById('confirmPwFeedback'),
            validate: v => {
                const pw = passwordInput ? passwordInput.value : '';
                return v.trim().length > 0 && v === pw;
            },
            message: 'Passwords do not match.',
            touched: false
        }
    };

    /* validation helpers */

    function setFieldState(fieldName, isValid) {
        const field = fields[fieldName];
        if (!field || !field.input) return;

        if (isValid) {
            field.input.classList.remove('is-invalid');
            field.input.classList.add('is-valid');
            if (field.feedback) field.feedback.textContent = '';
        } else {
            field.input.classList.remove('is-valid');
            field.input.classList.add('is-invalid');
            if (field.feedback) field.feedback.textContent = field.message;
        }
    }

    function validateField(fieldName) {
        const field = fields[fieldName];
        if (!field || !field.input) return false;

        const value = field.input.value || '';
        const trimmed = value.trim();
        const isValid = field.validate(value);

        // If not touched and empty, keep it neutral visually
        if (!field.touched && trimmed === '') {
            field.input.classList.remove('is-valid', 'is-invalid');
            if (field.feedback) field.feedback.textContent = '';
            return false; // still counts as "not valid" for the submit button
        }

        setFieldState(fieldName, isValid);
        return isValid;
    }

    function validateForm() {
        const results = Object.keys(fields).map(validateField);
        const allValid = results.every(Boolean);

        if (submitBtn) {
            submitBtn.disabled = !allValid;
        }
        return allValid;
    }

    /* events */

    Object.keys(fields).forEach(name => {
        const field = fields[name];
        if (!field || !field.input) return;

        // typing
        field.input.addEventListener('input', () => {
            if (name === 'password' || name === 'confirmPassword') {
                validateField('password');
                validateField('confirmPassword');
            } else {
                validateField(name);
            }
            validateForm();
        });

        // leaving the field marks it as touched
        field.input.addEventListener('blur', () => {
            field.touched = true;
            if (name === 'password' || name === 'confirmPassword') {
                validateField('password');
                validateField('confirmPassword');
            } else {
                validateField(name);
            }
            validateForm();
        });
    });

    // final check on submit
    if (form) {
        form.addEventListener('submit', (e) => {
            if (!validateForm()) {
                e.preventDefault();
                const firstInvalid = form.querySelector('.is-invalid');
                if (firstInvalid) {
                    firstInvalid.focus();
                }
            }
        });
    }

    // Initial state on page load
    validateForm();

    /* synced password fields eye visibility */

    const confirmInput = document.getElementById('confirmPassword');
    const togglePasswordBtn = document.getElementById('togglePassword');
    const toggleConfirmBtn = document.getElementById('toggleConfirmPassword');
    const passwordEye = document.getElementById('passwordEye');
    const confirmPasswordEye = document.getElementById('confirmPasswordEye');

    // start with passwords hidden
    let passwordsVisible = false;

    function updatePasswordVisibility() {
        const type = passwordsVisible ? 'text' : 'password';
        const showIcon = passwordsVisible ? 'bi-eye' : 'bi-eye-slash';
        const hideIcon = passwordsVisible ? 'bi-eye-slash' : 'bi-eye';

        if (passwordInput) {
            passwordInput.type = type;
        }
        if (confirmInput) {
            confirmInput.type = type;
        }

        [passwordEye, confirmPasswordEye].forEach(icon => {
            if (!icon) return;
            icon.classList.remove('bi-eye', 'bi-eye-slash');
            icon.classList.add(showIcon);
        });

        [togglePasswordBtn, toggleConfirmBtn].forEach(btn => {
            if (!btn) return;
            btn.setAttribute('aria-pressed', String(passwordsVisible));
            btn.setAttribute(
                'aria-label',
                passwordsVisible ? 'Hide passwords' : 'Show passwords'
            );
        });
    }

// set both buttons to the same behaviour
    [togglePasswordBtn, toggleConfirmBtn].forEach(btn => {
        if (!btn) return;
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            passwordsVisible = !passwordsVisible;
            updatePasswordVisibility();
        });
    });

// ensure initial state is hidden
    updatePasswordVisibility();
});