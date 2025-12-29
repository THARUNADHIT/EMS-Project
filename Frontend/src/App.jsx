import {Routes, Route, Navigate, BrowserRouter} from 'react-router-dom';
import Login from './Component/Login';
import EmployeeList from './Component/EmployeeList';
import Header from './Component/Header';
import Footer from './Component/Footer';
import EmployeeDetails from './Component/EmployeeDetails';


function App(){
    return(
    <BrowserRouter>
    <Header />
    <Routes>
        <Route path='/login' element={<Login />} />
        <Route path='/' element={<Navigate to='/login' />} />
        <Route path='/page' element={<EmployeeList />} />
        <Route path='/employeeDetails/:id' element={<EmployeeDetails />} />
    </Routes>
    <Footer />
    </BrowserRouter>

    );
}

export default App;