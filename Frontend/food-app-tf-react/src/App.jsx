import './App.css'
import axios from 'axios'
import { useState,useEffect } from 'react'
import Navbar from './components/Navbar'
import FilterSection from './components/FilterSection'
import RestaurantList from './components/RestaurantList'
import Pagination from './components/Pagination'
function App() {
  const [restaurantList, setRestaurantList] = useState([])
  const [totalPages, setTotalPages] = useState(0)
  const [currPage, setCurrPage] = useState(0)
  const [apiParams, setApiParams] = useState({
    page: 0,
    size: 12,
    cuisine: "",
    country: "India",
    rating: 0,
    minCost: 0,
    maxCost: 0,
    lng: 77.2090,
    lat: 28.6139,
    radiusKm: 0,
  })
 
  // App.jsx
useEffect(() => {
  const fetchResData = async () => {
    try {
      const response = await axios.get("http://localhost:8082/api/restaurants", {
        params: { ...apiParams, page: currPage },
      });
      setRestaurantList(response.data.content);
      setTotalPages(response.data.totalPages);
    } catch (err) {
      console.error(err);
    }
  };

  fetchResData();
}, [apiParams, currPage]);   

  return (
    <>
      <Navbar />
      <FilterSection
        restaurantList={restaurantList}
        setRestaurantList={setRestaurantList}
        totalPages={totalPages}
        setTotalPages={setTotalPages}
        currPage={currPage}
        setCurrPage={setCurrPage}
        apiParams={apiParams}
        setApiParams={setApiParams}
      />

      <RestaurantList
        restaurantList={restaurantList}
        setRestaurantList={setRestaurantList}
        totalPages={totalPages}
        setTotalPages={setTotalPages}
        currPage={currPage}
        setCurrPage={setCurrPage}
      />
      <Pagination
        totalPages={totalPages}
        apiParams={apiParams}
        setApiParams={setApiParams}
        currPage={currPage}
        setCurrPage={setCurrPage}
      />

    </>
  )
}

export default App
