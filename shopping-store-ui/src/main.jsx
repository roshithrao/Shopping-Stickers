import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, createBrowserRouter, createRoutesFromElements, Route, RouterProvider } from 'react-router-dom'
import './index.css'
import App,{App1} from './App.jsx'
import About from './components/About.jsx'
import Contact, { contactAction } from './components/Contact.jsx'
import Cart from './components/Cart.jsx'
import Home, { productsLoader } from './components/Home.jsx'
import Login from './components/Login.jsx'
import ErrorPage from './components/ErrorPage.jsx'
import { Bounce, ToastContainer } from 'react-toastify'
import ProductDetail from './components/ProductDetail.jsx'
import { CartProvider } from './components/store/cart-context.jsx'

//pages will get reloded from server and not from react which results in performance issues

const routeDefinitions = createRoutesFromElements(
  <Route path="/" element={<App1 />} errorElement={<ErrorPage />}>
    <Route index element={<Home />} loader={productsLoader} />
    <Route path="/home" element={<Home />} loader={productsLoader} />
    <Route path="/about" element={<About />} />
    <Route path="/contact" element={<Contact />} action={contactAction} />
    <Route path="/login" element={<Login />} />
    <Route path="/cart" element={<Cart />} />
    <Route path="/products/:productId" element={<ProductDetail />} />
  </Route>,
);

const appRouter = createBrowserRouter(routeDefinitions);

// const appRouter = createBrowserRouter([
//   {
//     path: "/",
//     element: <App />,
//     errorElement: <ErrorPage />,
//     children: [
//       {
//         //index:true,
//         path: "/",
//         element: <Home />,
//         loader: { productsLoader },
//       },
//       {
//         path: "/home",
//         element: <Home />,
//         loader: { productsLoader }
//       },
//       {
//         path: "/about",
//         element: <About />,
//       },
//       {
//         path: "/contact",
//         element: <Contact />,
//       },
//       {
//         path: "/login",
//         element: <Login />,
//       },
//       {
//         path: "/cart",
//         element: <Cart />,
//       },
//     ],
//   },
// ]);

// const appRouter = createBrowserRouter(
//   [
//   {
//     path: "/",
//     element: <App />,
       //children: []
//   },
//       {
//         // index: true,
//         path:"/home",
//         element: <Home />,
//       },
//       {
//         path: "/about",
//         element: <About />,
//       },
//       {
//         path: "/contact",
//         element: <Contact />,
//       },
//       {
//         path: "/login",
//         element: <Login />,
//       },
//       {
//         path: "/cart",
//         element: <Cart />,
//       }
// ]);

createRoot(document.getElementById("root")).render(
  //Strict mode is always re-render/re-run the components in dev env 2 times to identify bugs in early stage

  <StrictMode>
    {/* <App/> */}

    <CartProvider>
      <RouterProvider router={appRouter} />
    </CartProvider>
    <ToastContainer
      position="top-center"
      autoClose={5000}
      hideProgressBar={false}
      newestOnTop={false}
      closeOnClick={false}
      rtl={false}
      pauseOnFocusLoss
      draggable
      pauseOnHover
      theme="dark"
      transition={Bounce}
    ></ToastContainer>
  </StrictMode>,
);
