import React from "react";


export default function RestaurantCard({ restaurant }) {

    return (
        <div className="bg-white rounded-2xl shadow-md overflow-hidden hover:shadow-xl">
            {/* Image */}
            <img
                src={restaurant.thumb || "https://via.placeholder.com/400x200"}
                alt={restaurant.name}
                className="w-full h-40 object-cover"
            />

            {/* Content */}
            <div className="p-4 space-y-2">
                {/* Name and Rating */}
                <div className="flex justify-between items-center">
                    <h3 className="text-lg font-semibold text-gray-800"><div>
                        {(restaurant.name.length > 30)
                            ? restaurant.name.slice(0, 30) + "..."
                            : restaurant.name}
                    </div>
                    </h3>
                    <span
                        style={{ backgroundColor: `#${restaurant.userRating.ratingColor}` }}
                        className="text-white text-xs font-bold px-2 py-1 rounded"
                    >



                        ⭐ {restaurant.userRating.aggregateRating || "N/A"}
                    </span>
                </div>

                {/* Cuisine */}
                <p className="text-sm text-gray-500">
                    {restaurant.cuisines?.map(c => c.name).join(", ") || "Cuisine"}
                </p>

                {/* Cost */}
                <p className="text-sm text-gray-600">
                    Cost for two: ₹{restaurant.averageCostForTwo || 1000}
                </p>

                {/* Location */}
                <p className="text-sm text-gray-400">{restaurant.location.address || "Location"}</p>
            </div>
        </div >
    );

}