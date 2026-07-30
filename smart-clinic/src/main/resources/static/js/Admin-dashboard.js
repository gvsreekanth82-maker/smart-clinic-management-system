document.addEventListener("DOMContentLoaded",()=>{


    let token =
        localStorage.getItem("token");


    fetch("/api/admin/dashboard",{

        headers:{
            "Authorization":"Bearer "+token
        }

    })
    .then(res=>res.json())
    .then(data=>{


        document.getElementById("totalDoctors")
        .innerText=data.totalDoctors;


        document.getElementById("totalPatients")
        .innerText=data.totalPatients;


        document.getElementById("totalAppointments")
        .innerText=data.totalAppointments;


    });


});


function logout(){

    localStorage.clear();

    window.location.href="/login";

}