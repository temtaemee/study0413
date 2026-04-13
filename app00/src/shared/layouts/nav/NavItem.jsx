import React from 'react';
import { Link } from 'react-router-dom';
import styled from 'styled-components';

const StyledLink = styled(Link)`
  text-decoration: none;
  color: black;
  font-size: 1.2em;
  font-weight: 600;
  background-color: white;

  display: flex;
  justify-content: center;
  align-items: center;

  width: 100%;
  height: 100%;
`;

function NavItem({ url, children }) {
  return <StyledLink to={url}>{children}</StyledLink>;
}

export default NavItem;
