import ReactFlow , { Background, Controls, MiniMap,  } from "reactflow";
import "reactflow/dist/style.css";

type Node = { id: string; data: { label: string }; position: { x: number; y: number } };
type Edge = { id: string; source: string; target: string; animated: boolean };

const initialNodes: Node[] = [
     { id: "1", data: { label: "node 1" }, position: { x: 150, y: 10} },
     { id: "2", data: { label: "node 2 " }, position: { x: 300, y: 300} },
      { id: "3", data: { label: "node 2 " }, position: { x: 500, y: 600 } },
       { id: "4", data: { label: "node 2 " }, position: { x: 800, y: 900 } },
];

const initialEdges: Edge[] = [
     { id: "e1-2", source: "1", target: "2", animated: true },
     {id : "e2-3", source: "2", target: "3", animated: true },
     {id : "e3-4", source: "3", target: "4", animated: true },
];

function DiagramFlow() {
     return (
          <div className="h-screen w-full text-amber-50">
               <ReactFlow nodes={initialNodes} edges={initialEdges} fitView>
                    <MiniMap />
                    <Controls />
                    <Background />
               </ReactFlow>
          </div>
     );
}

export default DiagramFlow;

// ajwdndsdddddd