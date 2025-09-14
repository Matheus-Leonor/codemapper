import ReactFlow , { Background, Controls, MiniMap,  } from "reactflow";

type Node = { id: string; data: { label: string }; position: { x: number; y: number } };
type Edge = { id: string; source: string; target: string; animated: boolean };
const initialNodes: Node[] = [
     { id: "1", data: { label: "node 1" }, position: { x: 250, y: 5 } },
     { id: "2", data: { label: "node 2 " }, position: { x: 250, y: 5 } },
];

const initialEdges: Edge[] = [{ id: "e1-2", source: "1", target: "2", animated: true }];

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