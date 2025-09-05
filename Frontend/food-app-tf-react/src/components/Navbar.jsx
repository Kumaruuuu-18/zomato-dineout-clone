import React, { useState } from 'react'
import { ImageIcon, MagnifyingGlassIcon } from '@radix-ui/react-icons'
import '../index.css'

const Navbar = () => {
    const [image, setImage] = useState(null)

    const handleImageChange = (e) => {
        const file = e.target.files[0]
        if (file) {
            setImage(URL.createObjectURL(file))
        }
    }

    return (
       <div className="top-0 left-0 right-0 z-40 w-5/12 text-[14px] font-sans flex justify-between items-center ml-auto mr-auto mt-3 h-[57.4px] rounded-[5px] p-2 bg-[#f6f6f6] shadow-md hover:shadow-xl transition-shadow duration-300">


            <span className=' pl-3 text-[19px]'>Your location</span>
            <div className="border-l-2  border-gray-300 h-[23px] w-1"></div>

            <span className='w-1/2 h-full flex justify-start items-center relative'>
                <input
                    type="text"
                    placeholder="Search for restaurants,cuisines"
                    className="px-2 py-1 pl-8  h-full w-full  border-gray-300"
                />
                <div>
                    <MagnifyingGlassIcon className="h-[24px] w-[20px] text-gray-400 absolute left-1 top-2 " />
                </div>
                
            </span>

            <span className="flex items-center gap-2">
                {/* Image preview */}
                {image && (
                    <img
                        src={image}
                        alt="User"
                        className="w-10 h-10 rounded-full object-cover"
                    />
                )}

                {/* Upload button using SVG */}
                <label className="cursor-pointer p-2 rounded-full hover:bg-gray-200 transition">
                    <svg
                        xmlns="http://www.w3.org/2000/svg"
                        className="h-6 w-6 text-gray-600"
                        fill="none"
                        viewBox="0 0 24 24"
                        stroke="currentColor"
                    >
                        <path
                            strokeLinecap="round"
                            strokeLinejoin="round"
                            strokeWidth={2}
                            d="M4 16l4.586-4.586a2 2 0 012.828 0L16 16m-2-2l1.586-1.586a2 2 0 012.828 0L20 14m-6-6h.01M6 20h12a2 2 0 002-2V6a2 2 0 00-2-2H6a2 2 0 00-2 2v12a2 2 0 002 2z"
                        />
                    </svg>
                    <input
                        type="file"
                        accept="image/*"
                        className="hidden"
                        onChange={handleImageChange}
                    />
                </label>
            </span>
        </div>
    )
}

export default Navbar
