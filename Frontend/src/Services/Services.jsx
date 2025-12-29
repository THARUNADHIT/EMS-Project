import axios from 'axios';


const url = "http://localhost:8080/api/employee";

export const createEmployee =  async (employee)=>{
        const postData = await axios.post(url, employee);
        return postData;
}


export const updateEmployee = async (id, employee)=>{
        const data = await axios.put(url+"/"+id, employee);
        return data;
}

export const deleteEmployee = async (id)=>{
        const data = axios.delete(url+"/"+id, id);
        return data;
}

export const getAllData = async ()=>{
        const data = axios.get(url+"/users");
        return data;
}

export const getEmployeeDetail = async (id)=>{
        const data = axios.get(url+"/"+"employee/"+id, id);
        return data;
}