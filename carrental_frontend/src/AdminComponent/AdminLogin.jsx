import axios from "axios";
import { useState } from "react";
import { Form, Link, useNavigate } from "react-router-dom";

function AdminLogin(){
const[adminid,setadminid]=useState("");
const[password,setpassword]=useState(""); 
const navigate= useNavigate();
const adminloginlogic=async(event)=>{
    event.preventDefault();
    const datas={
        adminid,
        password
    }
    try {
        const response =await axios.post("http://localhost:8080/admin/login",datas);
        const result= await response.data;
        if(result=="login successfully"){
 alert(result);
 navigate("/home")
        }else{
            alert(result);
        }
       
    } catch (error) {
        alert("backend is not connected");
    }

}
    return(
        <form onSubmit={adminloginlogic}  className="container border border-primary mt-5 p-3" style={{width:"300px"}}>
            <p className="text-center h4">Admin Login</p>
            <label className=" mt-2">Admin Id</label>
            <input className="form-control mt-2" type="text" placeholder="Enter your Adminid" onChange={(e)=>setadminid(e.target.value)}></input>
            <label className="mt-2">Admin password</label>
            <input className="form-control mt-2" type="text" placeholder="Enter your password" onChange={(e)=>setpassword(e.target.value)}></input>
            <button className="btn btn-success w-100 mt-2">Login</button>
            <p className="text-center mt-2">Do not have an Acount?<Link to="/Registation" className="btn btn-warning">Sign up</Link></p>

        </form>
    )
}
export default AdminLogin;