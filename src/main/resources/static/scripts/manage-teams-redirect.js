
// 1. When the page loads, check if we have a saved scroll position
document.addEventListener("DOMContentLoaded", function() {
    var savedScroll = sessionStorage.getItem("scrollPosition");
    if (savedScroll) {
        window.scrollTo(0, savedScroll);
        sessionStorage.removeItem("scrollPosition"); // Clear it so it doesn't stick forever
    }
});

// 2. Function to save the current scroll position
function saveScrollPosition() {
    sessionStorage.setItem("scrollPosition", window.scrollY);
}