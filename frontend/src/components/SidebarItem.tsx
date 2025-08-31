import React from "react";

interface SidebarItemProps {
  label: string;
 
  active?: boolean;
  onClick?: () => void;
}

const SidebarItem: React.FC<SidebarItemProps> = ({ label, active, onClick }) => {
  return (
    <div
      className={`flex items-center gap-2 p-2 rounded cursor-pointer transition-colors
        ${active ? "bg-blue-500 text-white" : "text-gray-300 hover:bg-gray-700"}`}
      onClick={onClick}
    >
      {<span className="text-lg"></span>}
      <span>{label}</span>
    </div>
  );
};

export default SidebarItem;

