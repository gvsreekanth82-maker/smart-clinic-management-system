function doctorLogin(){


    let email =
        document.getElementById("email").value;


    let password =
        document.getElementById("password").value;



    fetch("/api/doctor/login",{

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
            "doctorId",
            data.id
        );


        window.location.href =
            "/doctor-dashboard";


    })


    .catch(error=>{

        console.log(error);

    });


}