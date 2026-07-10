const backButton = document.getElementById("backToDashboard");
const dashboardModal = document.getElementById("dashboardModal");
const cancelDashboard = document.getElementById("cancelDashboard");
const confirmDashboard = document.getElementById("confirmDashboard");

backButton.addEventListener("click", function (event) {
    event.preventDefault();

    dashboardModal.classList.add("show");
});

cancelDashboard.addEventListener("click", function () {
    dashboardModal.classList.remove("show");
});

confirmDashboard.addEventListener("click", function () {
    window.location.href = "dashboard.html";
});