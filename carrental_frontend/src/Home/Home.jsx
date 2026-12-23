import { useEffect, useState } from "react";
import axios from 'axios';
import { Link } from "react-router-dom";
function Home(){
    const [displaydata,setdisplay]=useState([]);
    useEffect(()=>{
async function Displaylogic(){
        try {
            const response=await axios.get("http://localhost:8080/Car/getcardata");
            const info=await response.data;
  console.log(info);
  setdisplay(info);
        } catch (error) {
            alert("backend is not connected")
        }
    }
    Displaylogic();
    },[])
    
    return(
        <div className="p-5">
            <div  className="d-flex justify-content-between gap-5 ">
                  <h1 className=" text-success">Car Rental Detials</h1>
            <Link to="/" className=" btn btn-danger " style={{height:"40px"}}>Logout</Link>
            </div>
          
            <div className="d-flex gap-2 flex-wrap justify-content-center">
            {displaydata.map((view,index)=>(
<div key={index} className="card  border border-success p-2 text-black ps-5" style={{width:"300px"}}>
            
                <p>Car rental id:<span className="text-primary">{view.carrentalid}</span></p>
                <p> ac or non ac:<span className="text-primary">{view.acornonac}</span></p>
                <p>car name:<span className="text-primary">{view.carname}</span></p>
                <p>Car rental price:<span className="text-primary">{view.carrentalprime}</span></p>
                <p>consumer name:<span className="text-primary">{view.consumername}</span></p>
                <p>Distance:<span className="text-primary">{view.distance}</span></p>
                <p>Location:<span className="text-primary">{view.location}</span></p>
                <p>personal Id:<span className="text-primary">{view.perssonalid}</span></p>
                <p>Phone no:<span className="text-primary">{view.phoneno}</span></p>
                <p>seat size:<span className="text-primary">{view.seatsize}</span></p>
          
            
        </div>
            ))
          
        
}
         </div>
        </div>
    )
}
export default Home;
// carrentalid int AI PK 
// acornonac varchar(255) 
// carname varchar(255) 
// car rental price double 
// consumername varchar(255) 
// distance varchar(255) 
// location varchar(255) 
// perssonalid varchar(255) 
// phoneno bigint 
// seatsize varchar(255)