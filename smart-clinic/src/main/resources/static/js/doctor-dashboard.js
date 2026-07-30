document.addEventListener("DOMContentLoaded", function(){

    loadDoctorDashboard();

});



function loadDoctorDashboard(){


    let doctorId = localStorage.getItem("doctorId");

    let token = localStorage.getItem("token");



    fetch(`/api/doctor/dashboard/${doctorId}`, {


        method:"GET",


        headers:{


            "Authorization":"Bearer " + token


        }


    })



    .then(response => {


        if(!response.ok){

            throw new Error("Dashboard loading failed");

        }


        return response.json();


    })



    .then(data => {



        document.getElementById("doctorName").innerHTML =
            data.doctorName || "Doctor";



        document.getElementById("todayAppointments").innerHTML =
            data.todayAppointments || 0;



        document.getElementById("totalPatients").innerHTML =
            data.totalPatients || 0;



        document.getElementById("pendingReports").innerHTML =
            data.pendingReports || 0;





        let table =
            document.getElementById("appointmentTable");



        table.innerHTML="";



        if(data.appointments){



            data.appointments.forEach(app => {



                table.innerHTML += `


                <tr>

                    <td>
                        ${app.patientName}
                    </td>


                    <td>
                        ${app.date}
                    </td>


                    <td>
                        ${app.status}
                    </td>


                    <td>

                        <button class="view-btn">
                            View
                        </button>

                    </td>


                </tr>


                `;



            });



        }





    })



    .catch(error => {


        console.log(error);


    });



}