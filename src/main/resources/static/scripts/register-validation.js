document.addEventListener('DOMContentLoaded', () => {
    const passwordInput = document.getElementById('password');
    const requirementsList = document.getElementById('password-requirements');
    const hintBox = document.querySelector('.password-hint');


    if (!passwordInput || !requirementsList) {
        return;
    }

    // keep hint visible if password already has text
    if (passwordInput.value.trim() !== "") {
        hintBox.classList.add('active');
    }

    // Show hint when the field is focused
    passwordInput.addEventListener('focus', () => {
        hintBox.classList.add('active');
    });

    // Hide hint ONLY when field is empty AND no errors exist
    passwordInput.addEventListener('blur', () => {
        if (passwordInput.value.trim() === "") {
            hintBox.classList.remove('active');
        }
    });
        function evaluatePassword(value) {
            const rules = {
                length: value.length >= 8,
                upper: /[A-Z]/.test(value),
                lower: /[a-z]/.test(value),
                number: /[0-9]/.test(value),
                special: /[^A-Za-z0-9]/.test(value)
            };

            Object.entries(rules).forEach(([ruleName, ok]) => {
                const item = requirementsList.querySelector(
                    `li[data-rule="${ruleName}"]`
                );
                if (!item) return;

                item.classList.toggle('pw-valid', ok);
                item.classList.toggle('pw-invalid', !ok);
            });
        }

        passwordInput.addEventListener('input', () => {
            evaluatePassword(passwordInput.value || "");
        });

        evaluatePassword(passwordInput.value || "");
});
