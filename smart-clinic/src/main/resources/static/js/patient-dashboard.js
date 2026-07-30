document.addEventListener("DOMContentLoaded", function () {

    const token = localStorage.getItem("token");
    const patientId = localStorage.getItem("patientId");

    // If logged in, load patient details
    if (token && patientId) {

        fetch(`/api/patient/${patientId}`, {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        })
        .then(response => {

            if (!response.ok) {
                throw new Error("Failed to load patient");
            }

            return response.json();

        })
        .then(patient => {

            const nameElement = document.getElementById("patientName");

            if (nameElement) {
                nameElement.innerText = "Welcome, " + patient.name;
            }

        })
        .catch(error => {

            console.log(error);

        });

    }


    // Logout button
    const logoutButton = document.querySelector(".logout");

    if (logoutButton) {

        logoutButton.addEventListener("click", function () {

            localStorage.removeItem("token");
            localStorage.removeItem("patientId");

            window.location.href = "/patient-login";

        });

    }

});