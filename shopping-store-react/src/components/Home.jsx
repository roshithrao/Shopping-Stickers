import React from "react";
import PageHeading from "./PageHeading";
import ProductListings from "./ProductListings";
import products from "../data/products";


function Home() {
 return (
   <div className="home-container">
     <PageHeading title="Explore and Buy your FAV. STICKERS">
       Add a touch of fun to your day with our amazing collection of fav
       stickers!
     </PageHeading>
     <ProductListings products={products}/>
   </div>
 );
}


export default Home;