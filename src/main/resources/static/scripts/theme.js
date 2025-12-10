document.addEventListener('DOMContentLoaded', function() {

    const hcToggle = document.getElementById('hc-toggle');
    const themeToggle = document.getElementById('theme-toggle');

    // Helper Function: Save High Contrast to Database
    function saveHighContrast(enabled) {
        fetch('/api/high-contrast', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ 'enabled': enabled })
        }).catch(err => console.error("Failed to save high contrast", err));
    }

    // Helper Function: Save Theme to Database
    function saveTheme(theme) {
        fetch('/api/theme', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: new URLSearchParams({ 'theme': theme })
        }).catch(err => console.error("Failed to save theme", err));
    }

    // --- 1. HANDLE HIGH CONTRAST CLICK ---
    if (hcToggle) {
        hcToggle.addEventListener('click', function(e) {
            e.preventDefault(); // Prevent default button behavior

            // A. Calculate the New State for High Contrast
            const currentHC = document.documentElement.getAttribute('data-high-contrast');
            const isHCEnabled = (currentHC === 'true'); // Current state
            const newHCState = !isHCEnabled;            // Toggle it

            // B. MUTUAL EXCLUSIVITY LOGIC
            // If we are turning High Contrast ON, force Dark Mode OFF
            if (newHCState === true) {
                const currentTheme = document.documentElement.getAttribute('data-bs-theme');
                if (currentTheme === 'dark') {
                    // 1. Visually turn off Dark Mode
                    document.documentElement.setAttribute('data-bs-theme', 'light');
                    // 2. Save 'light' to the database so it remembers
                    saveTheme('light');
                }
            }

            // C. Apply and Save High Contrast Change
            document.documentElement.setAttribute('data-high-contrast', newHCState);
            saveHighContrast(newHCState);
        });
    }

    // --- 2. HANDLE DARK MODE CLICK ---
    if (themeToggle) {
        themeToggle.addEventListener('click', function(e) {
            e.preventDefault();

            // A. Calculate the New Theme
            const currentTheme = document.documentElement.getAttribute('data-bs-theme');
            const newTheme = (currentTheme === 'dark') ? 'light' : 'dark';

            // B. MUTUAL EXCLUSIVITY LOGIC
            // If we are turning Dark Mode ON, force High Contrast OFF
            if (newTheme === 'dark') {
                const currentHC = document.documentElement.getAttribute('data-high-contrast');
                if (currentHC === 'true') {
                    // 1. Visually turn off High Contrast
                    document.documentElement.setAttribute('data-high-contrast', 'false');
                    // 2. Save 'false' to the database so it remembers
                    saveHighContrast(false);
                }
            }

            // C. Apply and Save Theme Change
            document.documentElement.setAttribute('data-bs-theme', newTheme);
            saveTheme(newTheme);
        });
    }
});