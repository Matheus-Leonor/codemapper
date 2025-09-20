import { Link } from "react-router-dom";

const SeeDiagram = () => {
        return (
     <div>
          <Link to={"/diagrams"}>
               <button className="cursor-pointer bg-purple-800 rounded-4xl py-2 px-5">See Diagrams</button>
          </Link>
     </div>
        )
};

export default SeeDiagram;
