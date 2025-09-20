import { HashRouter, Route, Routes } from "react-router-dom";
import SideBar from "./components/Sidebar";
import Diagrams from "./pages/diagrams";
import Imports from "./pages/imports";

function App() {
     return (
          <HashRouter>
               <div className="flex min-h-screen bg-neutral-950 text-white overflow-hidden">
                    <div>
                         <SideBar />
                    </div>
                    <Routes>
                         <Route path="/" element={<Imports />} />
                         <Route path="/imports" element={<Imports />} />
                         <Route path="/diagrams" element={<Diagrams />} />
                    </Routes>
               </div>
          </HashRouter>
     );
}

export default App;

