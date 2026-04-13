import React from 'react';
import { styled } from 'styled-components';
import Header from '../../shared/layouts/header/Header';
import Nav from '../../shared/layouts/nav/Nav';
import Footer from '../../shared/layouts/footer/Footer';
import { Outlet } from 'react-router-dom';

const StyledDiv = styled.div`
  width: 100vw;
  height: 100vh;
  display: grid;
  grid-template-columns: 1fr;
  grid-template-rows: 1fr 0.5fr 7.5fr 1fr;
  place-items: center;

  & > main {
    width: 100%;
    height: 100%;
  }
`;

function DefaultLayout() {
  return (
    <StyledDiv>
      <Header />
      <Nav />
      <main>
        <Outlet />
      </main>
      <Footer />
    </StyledDiv>
  );
}

export default DefaultLayout;
