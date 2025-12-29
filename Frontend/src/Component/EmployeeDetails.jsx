import { useEffect, useState } from "react";
import { getEmployeeDetail, updateEmployee } from "../Services/Services";
import { useNavigate } from "react-router-dom";

import { useParams } from "react-router-dom";

function EmployeeDetails(){

    const [item, setItem] = useState({
        name:'',
        email:'',
        password:''
    });

    const navigate  =  useNavigate();

    const  {id} = useParams();


    useEffect(()=>{
        getEmployeeDetail(id).then((res)=> {setItem(res.data)})
        .catch(err => console.log("Error: "+err));

    },[])

    useEffect(()=>{
          console.log(item);
    },[item])

    const handleBack = ()=>{
        navigate("/page")
    }

    const handleSave = (e)=>{
        e.preventDefault();
        updateEmployee(id,item).then(()=> console.log("Updated user details")).catch(()=> console.log("Error in update"));
        navigate("/page");

    }

    return(

        <div className="Details-container">
            {
                item !== null && 
                <div className="Details">
                    <div>
                        <span>Edit your name: </span><input value={item.name} onChange={e => setItem({...item, name:e.target.value})}/>
                    </div>
                    <div>
                        <span>Edit your Email: </span><input value={item.email} onChange={e => setItem({...item, email:e.target.value})}/>
                    </div>
                    <div>
                        <button style={{margin:'10px'}} onClick={handleBack}>Back</button>
                        <button style={{margin:'10px'}} onClick={handleSave}>Save Change</button>
                    </div>
                    
                    
                    
                </div>
                
                
            }
            
        </div>

    );
}

export default  EmployeeDetails;