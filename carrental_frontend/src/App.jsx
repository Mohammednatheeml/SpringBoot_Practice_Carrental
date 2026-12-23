import AdminRegister from "./AdminComponent/AdminRegister";
import AdminLogin from "./AdminComponent/AdminLogin";
import Home from "./Home/Home";
import "./App.css";
import 'bootstrap/dist/css/bootstrap.min.css';
import {BrowserRouter , Routes , Route} from "react-router-dom";


function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/Registation" element={ <AdminRegister></AdminRegister>}></Route>
        <Route path="/" element={<AdminLogin></AdminLogin>}></Route>
        <Route path="/home" element={<Home></Home>}></Route>
      </Routes>
    </BrowserRouter>
  );
}

export default App;
