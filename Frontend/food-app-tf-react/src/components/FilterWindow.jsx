import axios from "axios"
import { Card, CardContent } from "@/components/ui/card"
import { RadioGroup, RadioGroupItem } from "@/components/ui/radio-group"
import { Input } from "./ui/input"
import { MagnifyingGlassIcon } from "@heroicons/react/24/solid"
import { useState, useEffect } from "react"
import { Slider } from "./ui/slider"
import RestaurantList from "./RestaurantList"
import CrossIcon from "./ui/CrossIcon"

export default function FilterWindow({
  restaurantList,
  setRestaurantList,
  totalPages,
  setTotalPages,
  filterPopupOpen,
  setFilterPopupOpen,
  selectedFilterButtons,
  setSelectedFilterButtons,
  currPage,
  setCurrPage,
  apiParams,
  setApiParams
}) {


  const [activeFilter, setActiveFilter] = useState("Countries")
  const filterdivs = ["Countries", "Cuisines", "Rating", "Cost for two", "Radius"]
  const [selectedCuisine, setSelectedCuisine] = useState("")
  const [selectedCountry, setSelectedCountry] = useState("India")
  const [search, setSearch] = useState("")
  const [minRating, setMinRating] = useState(0)
  const [maxiCost, setMaxiCost] = useState(0)
  const [miniCost, setMiniCost] = useState(0)
  const [radius, setRadius] = useState(0)

  const [cuisines, setCuisines] = useState([])
  const [countries, setCountries] = useState([])
  const [filteredCuisines, setFilteredCuisines] = useState([])
  const [filteredCountries, setFilteredCountries] = useState([])

  useEffect(() => {
    if (filterPopupOpen) {
      setSelectedCountry(apiParams.country || "India");
      setSelectedCuisine(apiParams.cuisine || "");
      setMinRating(apiParams.rating || 0);
      setMiniCost(apiParams.minCost || 0);
      setMaxiCost(apiParams.maxCost || 0);
      setRadius(apiParams.radiusKm || 0);
    }
  }, [filterPopupOpen]);

  const HandleApplyClick = async () => {
    setCurrPage(0); // reset to page 0

    const newParams = {
      ...apiParams,
      page: 0,
      cuisine: selectedCuisine,
      country: selectedCountry,
      rating: minRating,
      minCost: miniCost,
      maxCost: maxiCost,
      radiusKm : radius
    };

    setApiParams(newParams);
    setFilterPopupOpen(false);
  };

  // useEffect(() => {
  //   axios.get("http://localhost:8082/api/cuisines")
  //     .then(response => {
  //       setCuisines(response.data)
  //       setFilteredCuisines(response.data)
  //       console.log(response.data)
  //     })
  //     .catch(error => {
  //       console.error("Error fetching cuisines:", error)
  //     })

  //   axios.get("http://localhost:8082/api/countries")
  //     .then(response => {
  //       setCountries(response.data)
  //       setFilteredCountries(response.data)
  //     })
  //     .catch(error => {
  //       console.error("Error fetching countries:", error)
  //     })
  // }, [])

  useEffect(() => {
    const fetchData = async () => {
      try {
        const [cuisinesResponse, countriesResponse] = await Promise.all([
          axios.get("http://localhost:8082/api/cuisines"),
          axios.get("http://localhost:8082/api/countries"),
        ])
        setCuisines(cuisinesResponse.data)
        setFilteredCuisines(cuisinesResponse.data)
        setCountries(countriesResponse.data)
        setFilteredCountries(countriesResponse.data)
      } catch (error) {
        console.error("Error fetching data:", error)
      }
    }

    fetchData()
  }, [])
  // on search
  useEffect(() => {
    if (activeFilter === "Cuisines") {
      setFilteredCuisines(
        cuisines.filter((cuisine) =>
          cuisine.toLowerCase().includes(search.toLowerCase())
        )
      )
    } else if (activeFilter === "Countries") {
      setFilteredCountries(
        countries.filter((country) =>
          country.toLowerCase().includes(search.toLowerCase())
        )
      )
    }
  }, [search, activeFilter, cuisines, countries])


  // useEffect(() => {
  //   .log("Updatedconsole restaurantList in FilterWindow:", restaurantList);
  // }, [restaurantList]);




  useEffect(() => {
    const buttons = [];

    if (selectedCountry) buttons.push(`Country: ${selectedCountry}`);
    if (selectedCuisine != "") buttons.push(`Cuisine: ${selectedCuisine}`);
    if (minRating > 0) buttons.push(`Rating: ${minRating}+`);
    if (miniCost || maxiCost) buttons.push(`Cost: ₹${miniCost} – ₹${maxiCost}`);
    if (radius) buttons.push(`Radius: ${radius}km`);

    setSelectedFilterButtons(buttons);
  }, [selectedCountry, selectedCuisine, minRating, maxiCost, miniCost, radius]);

  // const cuisines = [
  //   "North Indian", "Hyderabadi", "Bakery", "South Indian", "Chinese",
  //   "Italian", "Mexican", "Thai", "Japanese", "Mediterranean",
  //   "Lebanese", "French", "Spanish", "Greek", "American",
  //   "Korean", "Vietnamese", "Turkish", "German", "Caribbean",
  //   "Brazilian", "Ethiopian", "Moroccan", "Persian", "Cuban",
  //   "Russian", "Belgian", "Malaysian", "Indonesian", "Pakistani",
  //   "Afghan", "Nepalese", "Sri Lankan", "Bangladeshi", "Philippine",
  //   "Hawaiian", "Argentinian", "Peruvian", "Polish", "Czech",
  //   "Hungarian", "Swedish", "Norwegian", "Danish", "Irish",
  //   "Scottish", "Australian", "New Zealand", "African", "Middle Eastern"
  // ]

  // const countries = [
  //   "India", "USA", "UK", "Australia", "Canada",
  //   "France", "Italy", "Germany", "Japan", "Mexico",
  //   "Spain", "Brazil", "China", "South Korea", "Thailand",
  //   "Turkey", "Russia", "Indonesia", "Vietnam", "South Africa"
  // ]


  // useEffect(() => {
  //   if (activeFilter === "Cuisines") {
  //     setFilteredCuisines(
  //       cuisines.filter((cuisine) =>
  //         cuisine.toLowerCase().includes(search.toLowerCase())
  //       )
  //     )
  //   } else if (activeFilter === "Countries") {
  //     setFilteredCountries(
  //       countries.filter((country) =>
  //         country.toLowerCase().includes(search.toLowerCase())
  //       )
  //     )
  //   }
  // }, [search, activeFilter])

  return (
    <div className="fixed inset-0 bg-black/70 z-40 flex justify-center items-center" onClick={() => setFilterPopupOpen(false)}>
      {/* Popup Container */}
      <div className="w-[700px] h-[550px] bg-white rounded-2xl shadow-lg flex flex-col z-50" onClick={(e) => e.stopPropagation()}>

        {/* Header */}
        <div className="text-2xl flex justify-between  font-semibold px-6 py-4 border-b border-gray-200">
          <div className="hover: cursor-pointer">Filters</div>
          <div className="hover: cursor-pointer" onClick={() => setFilterPopupOpen(false)} ><CrossIcon /></div>
        </div>
        <div className="flex justify-start h-[476px] w-[700px] rounded-2xl mb-">
          {/* Left Filter Panel */}
          <Card className="w-1/3 rounded-none bg-gray-100 justify-center">
            <CardContent className="flex flex-col text-2xl gap-2 space-y-5">
              {filterdivs.map((filter) => (
                <button
                  key={filter}
                  onClick={() => {
                    setActiveFilter(filter)
                    setSearch("") // Clear search on tab switchro
                  }}
                  className={`text-left px-2 py-3 ${activeFilter === filter
                    ? "bg-white text-red-500 font-semibold border-l-4 border-red-500"
                    : "hover:bg-white"
                    }`}
                >
                  <div>{filter}</div>
                  {filter === "Countries" && (<div className="text-[15px] text-red-400">{selectedCountry}</div>)}
                </button>
              ))}
            </CardContent>
          </Card>

          {/* Right Filter Options Panel */}
          <Card className="w-2/3 bg-white p-4 rounded-none relative flex justify-center">
            <CardContent className="space-y-3 w-full">
              {/* Countries Filter */}
              {activeFilter === "Countries" && (
                <>
                  <div className="relative mb-2">
                    <Input
                      placeholder="Search for countries"
                      className="pl-10"
                      value={search}
                      onChange={(e) => setSearch(e.target.value)}
                    />
                    <div className="absolute inset-y-0 left-0 flex items-center pl-3 pointer-events-none">
                      <MagnifyingGlassIcon className="h-5 w-5 text-gray-400" />
                    </div>
                  </div>
                  <div className="max-h-48 overflow-y-auto">
                    <RadioGroup
                      value={selectedCountry}
                      onValueChange={setSelectedCountry}
                      className="grid grid-cols-2 gap-2"
                      defaultValue="India"
                    >
                      {filteredCountries.map((country) => (
                        <div key={country} className="flex items-center space-x-2">
                          <RadioGroupItem
                            value={country}
                            id={country}
                            className="hover:cursor-pointer"
                          />
                          <label htmlFor={country} className="text-base">
                            {country}
                          </label>
                        </div>
                      ))}
                    </RadioGroup>
                  </div>
                </>
              )}


              {/* Cuisines Filter */}
              {activeFilter === "Cuisines" && (
                <>
                  <div className="relative mb-2">
                    <Input
                      placeholder="Search for cuisines"
                      className="pl-10"
                      value={search}
                      onChange={(e) => setSearch(e.target.value)}
                    />
                    <div className="absolute inset-y-0 left-0 flex items-center pl-3 pointer-events-none">
                      <MagnifyingGlassIcon className="h-5 w-5 text-gray-400" />
                    </div>
                  </div>
                  <div className="max-h-48 overflow-y-auto">
                    <RadioGroup
                      value={selectedCuisine}
                      onValueChange={setSelectedCuisine}
                      className="grid grid-cols-2 gap-2"
                    >
                      {filteredCuisines.map((cuisine) => (
                        <div key={cuisine} className="flex items-center space-x-2">
                          <RadioGroupItem
                            value={cuisine}
                            id={cuisine}
                            className="hover:cursor-pointer"
                          />
                          <label htmlFor={cuisine} className="text-base">
                            {cuisine}
                          </label>
                        </div>
                      ))}
                    </RadioGroup>
                  </div>
                </>
              )}



              {/* Rating Filter */}
              {activeFilter === "Rating" && (
                <div className="w-full max-w-sm space-y-4">
                  <div className="text-xl font-semibold">
                    Select Minimum Rating
                  </div>
                  <Slider
                    className="direction-rtl"
                    min={0}
                    max={5}
                    step={0.5}
                    value={[minRating]}
                    onValueChange={(value) => setMinRating(value[0])}
                  />
                  <div>
                    Rating: {minRating === 0 ? "Any" : `${minRating}+`}
                  </div>
                </div>
              )}

              {/* Cost for Two Filter */}
              {activeFilter === "Cost for two" && (
                <div >
                  <p className="text-xl font-stretch-75%">{miniCost}-{maxiCost}</p>
                  <div className="w-full max-w-sm space-y-4 mt-20 mb-20">
                    <div className="text-xl font-semibold">
                      MaxCost
                    </div>
                    <Slider
                      min={0}
                      max={10000}
                      step={200}
                      onValueChange={(value) => (value[0] >= miniCost ? setMaxiCost(value[0]) : setMaxiCost(miniCost))}
                      value={[maxiCost]}

                    />
                    <div>₹ {maxiCost}</div>
                    <div className="text-xl font-semibold">
                      MinCost
                    </div>
                    <Slider
                      min={0}
                      max={10000}
                      step={200}
                      value={[miniCost]}
                      onValueChange={(value) => (value[0] <= maxiCost ? setMiniCost(value[0]) : setMiniCost(maxiCost))}
                    />
                    <div>₹ {miniCost}</div>
                  </div>
                </div>
              )}

              {/* Radius Filter */}
              {activeFilter === "Radius" && (
                <div className="w-full max-w-sm space-y-4">
                  <div className="text-xl font-semibold">Search Radius (km)</div>
                  <Slider
                    min={0}
                    max={300}
                    step={10}
                    value={[radius]}
                    onValueChange={(value) => setRadius(value[0])}
                  />
                  <div>{radius} km</div>
                </div>
              )}

              {/* Apply & Clear Buttons */}
              <div className="flex absolute bottom-5 gap-4 pt-4">
                <button
                  onClick={HandleApplyClick}
                  className="bg-red-500 text-white px-4 py-2 rounded-lg hover:bg-red-600"
                >
                  Apply
                </button>
                <button
                  onClick={() => {
                    // Reset local filter states
                    setSelectedCuisine("");
                    setSelectedCountry("India");
                    setMinRating(0);
                    setMaxiCost(0);
                    setMiniCost(0);
                    setRadius(0);

                    // Reset apiParams too
                    setApiParams((prev) => ({
                      ...prev,
                      cuisine: "",
                      country: "India",
                      rating: 0,
                      minCost: 0,
                      maxCost: 0,
                      radiusKm: 0,
                      page: 0, 
                    }));

                    setCurrPage(0); 
                  }}

                  className="bg-gray-300 text-black px-4 py-2 rounded-lg hover:bg-gray-400"
                >
                  Clear
                </button>
              </div>
            </CardContent>
          </Card>
        </div>
      </div>
    </div>
  )
}
