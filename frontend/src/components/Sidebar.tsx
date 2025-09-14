import { Link } from "react-router-dom";

const SideBar = () => {
     return (
          <div className="flex flex-col items-center justify-center h-screen w-64 border-r-1">
               <aside>
                    <nav>
                         <ul className="flex flex-col gap-8  ">
                              <li>
                                   <Link className="block border-1  py-2 px-14  text-center" to={"/imports"}>Imports</Link>
                              </li>
                              <li >
                                   <Link className="block border-1 py-2 px-14  text-center" to={"/diagrams"}>Diagrams</Link>
                              </li>
                         </ul>
                    </nav>
               </aside>
          </div>
     );
};

export default SideBar;
