import React, { useState } from "react";
import SidebarItem from "./SidebarItem";


interface SidebarProps {
  items: { label: string; icon?: React.ReactNode }[];
}

const Sidebar: React.FC<SidebarProps> = ({ items }) => {
  const [activeIndex, setActiveIndex] = useState<number | null>(null);

  return (
    <div className="w-64 bg-gray-900 min-h-screen p-4 flex flex-col gap-2">
      {items.map((item, index) => (
        <SidebarItem
          key={index}
          label={item.label}
          active={activeIndex === index}
          onClick={() => setActiveIndex(index)}
        />
      ))}
    </div>
  );
};

export default Sidebar;
