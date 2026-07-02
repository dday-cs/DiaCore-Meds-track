document.addEventListener("DOMContentLoaded", function() {
    const user = document.getElementById("userName"); 
    const today = new Date()

    document.getElementById("currentDate").textContent = today.toLocaleDateString("en-GB", {
        weekday: "long",
        day: "numeric",
        month: "long",
        year: "numeric"
    });



    const profile = JSON.parse(localStorage.getItem("userProfile"));

    if (profile) {
        document.getElementById("userName").textContent = profile.name;
    }
    console.log(profile);
});

