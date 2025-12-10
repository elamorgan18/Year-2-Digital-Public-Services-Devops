document.addEventListener('DOMContentLoaded', function() {

    // 1. Get all buttons
    const hcToggle = document.getElementById('hc-toggle');
    const themeToggle = document.getElementById('theme-toggle');
    const langEn = document.getElementById('lang-en'); // Added this
    const langCy = document.getElementById('lang-cy'); // Added this

    // --- HELPER FUNCTIONS ---

    function saveHighContrast(enabled) {
        fetch('/api/high-contrast', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ 'enabled': enabled })
        }).catch(err => console.error("Failed to save high contrast", err));
    }

    function saveTheme(theme) {
        fetch('/api/theme', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ 'theme': theme })
        }).catch(err => console.error("Failed to save theme", err));
    }

    // --- NEW FUNCTION: Save Language and Reload ---
    function setLanguage(lang) {
        fetch('/api/language', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ 'lang': lang })
        }).then(() => {
            // Force reload with the ?lang parameter so Spring updates the session locale
            const currentUrl = new URL(window.location.href);
            currentUrl.searchParams.set('lang', lang);
            window.location.href = currentUrl.toString();
        }).catch(err => console.error("Language save failed", err));
    }

    // --- EVENT LISTENERS ---

    // 1. High Contrast Logic
    if (hcToggle) {
        hcToggle.addEventListener('click', function(e) {
            e.preventDefault();
            const currentHC = document.documentElement.getAttribute('data-high-contrast');
            const isHCEnabled = (currentHC === 'true');
            const newHCState = !isHCEnabled;

            if (newHCState === true) {
                const currentTheme = document.documentElement.getAttribute('data-bs-theme');
                if (currentTheme === 'dark') {
                    document.documentElement.setAttribute('data-bs-theme', 'light');
                    saveTheme('light');
                }
            }

            document.documentElement.setAttribute('data-high-contrast', newHCState);
            saveHighContrast(newHCState);
        });
    }

    // 2. Dark Mode Logic
    if (themeToggle) {
        themeToggle.addEventListener('click', function(e) {
            e.preventDefault();
            const currentTheme = document.documentElement.getAttribute('data-bs-theme');
            const newTheme = (currentTheme === 'dark') ? 'light' : 'dark';

            if (newTheme === 'dark') {
                const currentHC = document.documentElement.getAttribute('data-high-contrast');
                if (currentHC === 'true') {
                    document.documentElement.setAttribute('data-high-contrast', 'false');
                    saveHighContrast(false);
                }
            }

            document.documentElement.setAttribute('data-bs-theme', newTheme);
            saveTheme(newTheme);
        });
    }

    // 3. Language Logic (English)
    if (langEn) {
        langEn.addEventListener('click', function(e) {
            e.preventDefault();
            setLanguage('en');
        });
    }

    // 4. Language Logic (Welsh)
    if (langCy) {
        langCy.addEventListener('click', function(e) {
            e.preventDefault();
            setLanguage('cy');
        });
    }
});