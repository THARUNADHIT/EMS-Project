import {useState} from 'react';
import { createEmployee, updateEmployee } from '../Services/Services';
import { useParams, useNavigate } from 'react-router-dom';

function Login(){
    const [data, setData] = useState({
        name:'',
        email:'',
        password:'',
    })

    const {id} = useParams();
    const navigate = useNavigate();



    const handleSubmit = (e)=>{
       e.preventDefault()
       if(id){
        updateEmployee(id,data).then(res=>
            console.log("Updated: "+res.data))
            .catch(err => console.log("Error: "+err))
        
       }
       else{
         createEmployee(data).then(res =>{
            console.log("Respone"+res.data);
       })
        .catch(error =>{
        console.log("Error: "+error);
       })
       }

       navigate("/page");



       }

    return(
       <div className='container'>
        <form className='form' onSubmit={handleSubmit}>
        <h2>Create New Employee</h2>
        <input className='input' type='text' value={data.name} placeholder='Enter Name: ' onChange={e => setData({...data, name:e.target.value})}></input>
        <input className='input' type='email' value={data.email} placeholder='Enter Email: ' onChange={e => setData({...data, email:e.target.value})}></input>
        <input className='input' type='Password' value={data.password} placeholder='Enter Password' onChange={e => setData({...data, password:e.target.value})}></input>
        <div>
            <button className='button' type='submit'>Submit</button>

        </div>
        </form>
       </div>
    );

}

export default Login;