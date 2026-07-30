function patientLogin(){


    let email =
        document.getElementById("email").value;


    let password =
        document.getElementById("password").value;



    fetch("/api/patient/login",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },


        body:JSON.stringify({

            email:email,
            password:password

        })


    })


    .then(response=>response.json())


    .then(data=>{


        localStorage.setItem(
            "token",
            data.token
        );


        localStorage.setItem(
            "patientId",
            data.id
        );


        window.location.href =
            "/patient-dashboard";


    })


    .catch(error=>{

        console.log(error);

    });


}