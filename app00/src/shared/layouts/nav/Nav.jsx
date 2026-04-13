import React from 'react';
import NavItem from './NavItem';
import styled from 'styled-components';

const StyledNav = styled.nav`
  width: 100%;
  height: 100%;
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  grid-template-rows: 1fr;
  place-items: center;
`;

function Nav() {
  return (
    <StyledNav>
      <NavItem url={'/book/insert'}>insert</NavItem>
      <NavItem url={'/book/list'}>list</NavItem>
      <NavItem url={'/book/detail'}>detail</NavItem>
    </StyledNav>
  );
}

export default Nav;
