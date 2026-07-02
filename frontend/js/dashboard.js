document.addEventListener("DOMContentLoaded", function() {
    const user = document.getElementById("NameOfUser"); 
    const today = new Date()

    document.getElementById("currentDate").textContent = today.toLocaleDateString("en-GB", {
        weekday: "long",
        day: "numeric",
        month: "long",
        year: "numeric"
    });

    

});