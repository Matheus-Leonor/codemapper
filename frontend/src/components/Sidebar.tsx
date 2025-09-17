import { NavLink } from "react-router-dom";


const SideBar = () => {
     return (
          <div className="flex flex-col items-center justify-center h-screen w-64 border-r-1 border-purple-500  text-amber-50 p-4">
               <aside>
                    <nav>
                         <ul className="flex flex-col gap-8  ">
                              <li>
                                   <NavLink className=" block bg-purple-800 py-2  text-center rounded-3xl w-[200px] " to={"/imports"}>Imports</NavLink>
                              </li>
                              <li >
                                   <NavLink className="  block  bg-purple-800 py-2  text-center rounded-3xl w-[200px]" to={"/diagrams"}>Diagrams</NavLink>
                              </li>
                         </ul>
                    </nav>
               </aside>
          </div>
     );
};

export default SideBar;
