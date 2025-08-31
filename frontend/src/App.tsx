
import Sidebar from "./components/Sidebar";
import { FaHome, FaUser, FaCog } from "react-icons/fa";

function App() {
  const sidebarItems = [
    { label: "Home", icon: <FaHome /> },
    { label: "Perfil", icon: <FaUser /> },
    { label: "Configurações", icon: <FaCog /> },
  ];

  return (
    <div className="flex">
      <Sidebar items={sidebarItems} />
    </div>
  );
}

export default App;

