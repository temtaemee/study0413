import React, { useEffect, useState } from 'react';
import api from '../../../app/axios';
import { useNavigate, useParams } from 'react-router-dom';
import AwesomeButton from '../../../shared/components/AwesomeButton';

function BookDetailPage() {
  const [vo, setVo] = useState({});
  const navigate = useNavigate();
  const { id } = useParams();

  useEffect(() => {
    fetchBookById();
  }, []);

  async function fetchBookById() {
    const resp = await api.get(`/book/${id}`);
    setVo(resp.data);
  }

  async function handleDelete() {
    confirm('really?');
    const resp = await api.delete(`/book/${id}`);
    if (resp.status == 200) {
      alert('complete');
      navigate('/book/list');
    }
  }
  return (
    <>
      <h1>BookDetailPage</h1>
      <div>
        <h3>id : {vo.id}</h3>
        <h3>title : {vo.title}</h3>
        <h3>price : {vo.price}</h3>
        <h3>createAt : {vo.createdAt}</h3>
        <h3>modifiedAt : {vo.modifiedAt}</h3>
        <h3>delYn : {vo.delYn}</h3>
      </div>
      <button onClick={handleDelete}>delete</button>
    </>
  );
}

export default BookDetailPage;
