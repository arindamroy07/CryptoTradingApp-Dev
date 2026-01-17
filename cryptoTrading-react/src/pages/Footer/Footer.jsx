import React from 'react';

const Footer = () => {
  return (
    <div className="footer fixed bottom-0 w-[245px] text-gray-300 p-4 text-center">
      <div className="text-sm">
        © {new Date().getFullYear()} Void Trading. All rights reserved.
      </div>
    </div>
  );
};

export default Footer;
