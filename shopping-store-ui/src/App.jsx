import { useState } from 'react'
import { BrowserRouter, Routes, Route, Outlet, useNavigation } from "react-router-dom";
import './App.css'
import Header from './components/Header'
import ClasHeader from './components/ClassHeader'
import Footer from './components/footer/Footer'
import React from 'react';
import Home from './components/home'
import PageTitle from './components/PageTitle'

export function App1() {
  const navigation = useNavigation();
  return (
    <>
      <Header />
      {navigation.state === "loading" ? (
        <div className="flex items-center justify-center min-h-[852px]">
          <span className="text-4xl font-semibold text-primary dark:text-light">
            Loading...
          </span>
        </div>
      ) : (
         <Outlet />
      )
    }

      <Footer />
    </>
  );
}

function App() {
  return (
    <React.Fragment>
      <Header />
      {/* <Home /> */}
      {/* <PageTitle title="Welcome to Fav-Stickers!" /> */}
      <Outlet/>
      <Footer />
    </React.Fragment>

    //  <BrowserRouter>
    //   <Header />

    //   <Routes>
    //     <Route path="/" element={<Home />} />
    //     <Route path="/about" element={<About />} />
    //     <Route path="/contact" element={<Contact />} />
    //     <Route path="/login" element={<Login />} />
    //     <Route path="/cart" element={<Cart />} />
    //   </Routes>
    // </BrowserRouter>
  );
}

export default App
