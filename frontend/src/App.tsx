import { BrowserRouter, Route, Routes } from "react-router-dom";
import SideBar from "./components/Sidebar";
import Diagrams from "./pages/diagrams";
import Imports from "./pages/imports";

function App() {
     return (
          <BrowserRouter>
               <div className="flex min-h-screen bg-neutral-950 text-white">
                    <div>
                         <SideBar />
                    </div>
                    <Routes>
                         <Route path="/imports" element={<Imports/>}></Route>
                         <Route path="/diagrams" element={<Diagrams/>}></Route>
                    </Routes>
               </div>
          </BrowserRouter>
     );
}

export default App;
