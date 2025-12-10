document.addEventListener("DOMContentLoaded", function() {

    // --- Elements ---
    const displaySection = document.getElementById("info-display-section");

    const editForm = document.getElementById("edit-info-form");
    const passForm = document.getElementById("change-pass-form");
    const settingsSection = document.getElementById("settings-section");

    const editBtn = document.getElementById("edit-info-btn");
    const changePassBtn = document.getElementById("change-pass-btn");
    const settingsBtn = document.getElementById("settings-btn");

    const cancelEditBtn = document.getElementById("cancel-edit-btn");
    const cancelPassBtn = document.getElementById("cancel-pass-btn");
    const closeSettingsBtn = document.getElementById("close-settings-btn");

    const saveBtn = document.getElementById("save-btn");
    const savePassBtn = document.getElementById("save-pass-btn");

    const newPassInput = document.getElementById("newPassword");
    const confirmPassInput = document.getElementById("confirmNewPassword");
    const passFeedback = document.getElementById("password-match-feedback");
    const requirementsList = document.getElementById("password-requirements");
    const hintBox = document.querySelector(".password-hint");

    // --- Helper: Hide All Sections ---
    function hideAllSections() {
        displaySection.classList.add("d-none");
        editForm.classList.add("d-none");
        passForm.classList.add("d-none");
        if(settingsSection) settingsSection.classList.add("d-none");
    }

    // --- Buttons ---
    if (editBtn) {
        editBtn.addEventListener("click", () => {
            hideAllSections();
            document.getElementById("edit-name").value = document.getElementById("user-name").textContent.trim();
            document.getElementById("edit-email").value = document.getElementById("user-email").textContent.trim();
            document.getElementById("edit-phone").value = document.getElementById("user-phone").textContent.trim();
            editForm.classList.remove("d-none");
        });
    }

    if (cancelEditBtn) {
        cancelEditBtn.addEventListener("click", () => {
            hideAllSections();
            displaySection.classList.remove("d-none");
        });
    }

    if (changePassBtn) {
        changePassBtn.addEventListener("click", () => {
            hideAllSections();
            passForm.classList.remove("d-none");
        });
    }

    if (cancelPassBtn) {
        cancelPassBtn.addEventListener("click", () => {
            hideAllSections();
            displaySection.classList.remove("d-none");
            if(newPassInput) newPassInput.value = "";
            if(confirmPassInput) confirmPassInput.value = "";
            document.getElementById("currentPassword").value = "";
            passFeedback.textContent = "";
            if (requirementsList) {
                requirementsList.querySelectorAll("li").forEach(li => {
                    li.classList.remove("pw-valid");
                    li.classList.add("pw-invalid");
                });
            }
        });
    }

    if (settingsBtn) {
        settingsBtn.addEventListener("click", () => {
            hideAllSections();
            settingsSection.classList.remove("d-none");
        });
    }

    if (closeSettingsBtn) {
        closeSettingsBtn.addEventListener("click", () => {
            hideAllSections();
            displaySection.classList.remove("d-none");
        });
    }

    // --- Dark Mode Logic ---
    const darkModeSwitch = document.getElementById("darkModeSwitch");
    if (darkModeSwitch) {
        darkModeSwitch.addEventListener("change", function() {
            if (this.checked) {
                document.documentElement.setAttribute('data-bs-theme', 'dark');
            } else {
                document.documentElement.setAttribute('data-bs-theme', 'light');
            }
        });
    }

    // --- Validation Logic ---
    function isEmailValid(value) { return value && value.includes('@'); }
    function normalisePhone(value) { return value ? value.replace(/[\s\-()]+/g, '') : ''; }

    function validateInfoInputs() {
        const name = document.getElementById('edit-name').value.trim();
        const email = document.getElementById('edit-email').value.trim();
        const phone = normalisePhone(document.getElementById('edit-phone').value.trim());

        if (!name) return false;
        if (!email || !isEmailValid(email)) return false;
        if (!phone) return false;
        return true;
    }

    function updateSaveButtonState() {
        if (saveBtn) saveBtn.disabled = !validateInfoInputs();
    }

    ['edit-name', 'edit-email', 'edit-phone'].forEach(id => {
        const el = document.getElementById(id);
        if (el) el.addEventListener('input', updateSaveButtonState);
    });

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
                const item = requirementsList.querySelector(`li[data-rule="${ruleName}"]`);
                if (item) {
                    item.classList.toggle('pw-valid', ok);
                    item.classList.toggle('pw-invalid', !ok);
                }
            });
        }
        return Object.values(rules).every(Boolean);
    }

    function checkFullPasswordValidity() {
        const password = newPassInput.value || "";
        const confirm = confirmPassInput.value || "";

        const isComplex = evaluatePassword(password);
        let isMatch = false;

        if (confirm.length > 0) {
            if (password === confirm) {
                passFeedback.textContent = "Passwords match";
                passFeedback.className = "mt-1 fw-bold text-success";
                isMatch = true;
            } else {
                passFeedback.textContent = "Passwords do not match";
                passFeedback.className = "mt-1 fw-bold text-danger";
                isMatch = false;
            }
        } else {
            passFeedback.textContent = "";
        }

        if (savePassBtn) {
            savePassBtn.disabled = !(isComplex && isMatch);
        }
    }

    if (newPassInput) newPassInput.addEventListener("input", checkFullPasswordValidity);
    if (confirmPassInput) confirmPassInput.addEventListener("input", checkFullPasswordValidity);

    // --- Password Visibility ---
    function toggleVisibility(input, icon) {
        const type = input.type === "password" ? "text" : "password";
        input.type = type;
        icon.classList.toggle("bi-eye");
        icon.classList.toggle("bi-eye-slash");
    }

    const toggleNewBtn = document.getElementById("toggleNewPassword");
    const toggleConfBtn = document.getElementById("toggleConfirmPassword");
    const newEye = document.getElementById("newPasswordEye");
    const confEye = document.getElementById("confirmPasswordEye");

    if (toggleNewBtn) toggleNewBtn.addEventListener("click", () => toggleVisibility(newPassInput, newEye));
    if (toggleConfBtn) toggleConfBtn.addEventListener("click", () => toggleVisibility(confirmPassInput, confEye));

    // --- Error Handling ---
    const errorAlert = document.getElementById("password-error-alert");
    if (errorAlert) {
        hideAllSections();
        passForm.classList.remove("d-none");
        const currentPassField = document.getElementById("currentPassword");
        if(currentPassField) currentPassField.classList.add("is-invalid");
    }
});