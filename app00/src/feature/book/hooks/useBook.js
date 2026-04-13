import { useState } from 'react';
import api from '../../../app/axios';

function useBook() {
  const [voList, setVoList] = useState([]);

  async function fetchBookVoList() {
    const resp = await api.get('/book');
    setVoList(resp.data);
  }

  async function insertBook(vo) {
    return await api.post('/book', vo);
  }

  return { voList, fetchBookVoList, insertBook };
}

export default useBook;
