function adminLogin(){

    let email =
        document.getElementById("email").value;

    let password =
        document.getElementById("password").value;


    fetch("/api/admin/login",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            email:email,
            password:password

        })

    })
    .then(res=>res.json())
    .then(data=>{


        if(data.success){

            localStorage.setItem(
                "token",
                data.token
            );


            window.location.href =
                "/admin-dashboard";

        }
        else{

            document.getElementById("message")
            .innerText=data.message;

        }


    });

}