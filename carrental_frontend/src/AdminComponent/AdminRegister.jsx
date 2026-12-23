import { useState } from "react";
import axios, { Axios } from "axios";

function AdminRegister() {
  const [adminid, setadminid] = useState("");
  const [role, setrole] = useState("");
  const [password, setpassword] = useState("");

  //Axios
  // const registerhandling = async (event)=>{
  //     event.preventDefault();
  //     const inputs = {
  //         adminid,
  //         role,
  //         password
  //     }
  //     try {
  //         const response = await axios.post("http://localhost:8080/admin/reg",inputs)
  //         console.log(response)
  //         const result = await response.data;
  //         alert(result)
  //     } catch (error) {
  //         alert("backend is not connected")
  //     }
  // }

  //Fetch API
  const registerhandling = async (event) => {
    event.preventDefault();
    const inputs = {
      adminid,
      role,
      password,
    };
    try {
      const response = await fetch("http://localhost:8080/admin/reg", {
        method: "post",
        headers: {
          "content-type": "application/json",
        },
        body: JSON.stringify(inputs),
      });
      const result = await response.text();
      alert(result);
    } catch (error) {
      alert("backend is not connected");
    }
  };
  return (
    <form
      onSubmit={registerhandling}
      className="container border rounded-3 border-primary mt-5 p-3"
      style={{ width: "300px" }}
    >
      <p className="text-center h4">Admin Registration</p>
      <input
        className="form-control mt-2"
        type="text"
        placeholder="Enter your id"
        onChange={(e) => setadminid(e.target.value)}
        required
      ></input>
      <input
        className="form-control mt-2"
        type="text"
        placeholder="Enter your role"
        onChange={(e) => setrole(e.target.value)}
        required
      ></input>
      <input
        className="form-control mt-2"
        type="text"
        placeholder="Enter your password"
        onChange={(e) => setpassword(e.target.value)}
        required
      ></input>
      <button className="btn btn-success mt-2 w-100">Register</button>
    </form>
  );
}

export default AdminRegister;
