import React from 'react'
import RestaurantCard from './RestaurantCard.jsx';



export default function RestaurantList({ restaurantList, setRestaurantList, totalPages, setTotalPages }){

   return (
    <>
  
      <div className="grid ml-44 mr-44 grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">

        {restaurantList && restaurantList.length > 0 ? (
          restaurantList.map((restaurant) => (
            <RestaurantCard key={restaurant.id} restaurant={restaurant} />
          ))
        ) : (
          <div className="col-span-full text-center text-gray-500">No restaurants found.</div>
        )}

      </div>
    
    
    </>
  )
}
