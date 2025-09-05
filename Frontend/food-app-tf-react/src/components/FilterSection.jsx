import React from 'react'
import { useState } from 'react'
import FilterWindow from './FilterWindow.jsx'

import { MixerHorizontalIcon } from '@radix-ui/react-icons'
import { Button } from './ui/button'
const FilterSection = ({
    restaurantList,
    setRestaurantList,
    totalPages,
    setTotalPages,
    currPage,
    setCurrPage,
    apiParams,
    setApiParams
}) => {
    const [filterPopupOpen, setFilterPopupOpen] = useState(false)
    const [selectedFilterButtons, setSelectedFilterButtons] = useState([])
   

    return (
        <>
            <div className="sticky top-0 bg-white z-20 pt-8 pb-8 pl-30 flex justify-start gap-5">
                <Button size={'lg'} onClick={() => setFilterPopupOpen(true)}>
                    Filter <MixerHorizontalIcon />
                </Button>
                {selectedFilterButtons.map((item, index) => <Button key={index} size={'lg'} onClick={() => setFilterPopupOpen(true)} > {item}</Button>)}
            </div>
            {filterPopupOpen && (
                <FilterWindow
                    restaurantList={restaurantList}
                    setRestaurantList={setRestaurantList}
                    totalPages={totalPages}
                    setTotalPages={setTotalPages}
                    filterPopupOpen={filterPopupOpen}
                    setFilterPopupOpen={setFilterPopupOpen}
                    selectedFilterButtons={selectedFilterButtons}
                    setSelectedFilterButtons={setSelectedFilterButtons}
                    currPage={currPage}
                    setCurrPage={setCurrPage}
                    apiParams={apiParams}
                    setApiParams={setApiParams}   // ✅ This line is essential!
                />



            )}
        </>
    )
}

export default FilterSection
