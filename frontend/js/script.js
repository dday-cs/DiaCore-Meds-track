window.addEventListener("load", () => {
  const logoPhase = document.getElementById("logo-phase");
  const welcomePhase = document.getElementById("welcome-phase");

  // Logo shows for 3 seconds, then fades out
  setTimeout(() => {
    logoPhase.style.opacity = "0";

    // After fade out (1s), show welcome text
    setTimeout(() => {
      logoPhase.style.display = "none";
      welcomePhase.style.opacity = "1";

      // Welcome text shows for 3 seconds, then you can redirect or load main app
      setTimeout(() => {
        welcomePhase.style.opacity = "0";

        // After fade, redirect to main page (update this path when ready)
        setTimeout(() => {
          // window.location.href = "pages/home.html";
        }, 1000);

      }, 3000);

    }, 1000);

  }, 3000);
});