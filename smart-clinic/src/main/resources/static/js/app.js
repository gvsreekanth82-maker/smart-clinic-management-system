function adminLogin(){

    const data = {

        email: document.getElementById("email").value,

        password: document.getElementById("password").value

    };


    fetch("/api/admin/login", {

        method: "POST",

        headers: {

            "Content-Type": "application/json"

        },

        body: JSON.stringify(data)

    })

    .then(response => {

        if(!response.ok){

            throw new Error("Login failed");

        }

        return response.json();

    })

    .then(result => {


        localStorage.setItem(
            "token",
            result.token
        );


        window.location.href =
            "/admin-dashboard.html";


    })

    .catch(error => {


        document.getElementById("message")
        .innerHTML =
        "Invalid credentials";


    });

}