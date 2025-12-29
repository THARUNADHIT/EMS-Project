import { useState, useEffect } from "react";
import { deleteEmployee, getAllData } from "../Services/Services";
import { useNavigate } from "react-router-dom";


function EmployeeList(){
    const [list, setList] = useState([]);

    const navigate = useNavigate();
    

    useEffect(()=>{
        getAllData().then((res)=>{
            setList(res.data);

        })
    },[])

    const handleDelete = (id)=>{

        deleteEmployee(id).then(res=>{
            console.log("Employee id: "+id+" Deleted");
        })
        .catch(err => console.log("Error: "+ err));

        setList(prev=> prev.filter(item=>{
            return item.id !== id;
        }))
    }

    const handleEdit = (id)=>{
        navigate("/employeeDetails/"+id);

    }


    return(
        <div>  
            <table className="table">
                <thead>
                    <tr>
                    <th>Employee Id</th>
                    <th>Employee Name</th>
                    <th>Employee Email</th>
                    <th>Action</th>
                </tr>

            </thead>
            <tbody>
                {
                list.length >0 && list.map((item)=>(
                <tr key={item.id}>
                    <td>{item.id}</td>
                    <td>{item.name}</td>
                    <td>{item.email}</td>
                    <td>
                        <div className="buttons-edit">
                        <button className="button" onClick={()=>handleEdit(item.id)}>Edit</button>
                        <button className="button" onClick={()=> handleDelete(item.id)}>Delete</button>

                        </div>
                       
                    </td>
                </tr>
                ))}
            </tbody>
            </table>
        </div>
                
        
    )
}

export default EmployeeList;