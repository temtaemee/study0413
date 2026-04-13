import api from '../../../app/axios';

async function apiBookVoList() {
  const resp = await api.get('/book');

  return {
    voList: resp.data,
  };
}

async function apiBookSave(vo) {
  const resp = await api.post('/book', vo);
  console.log(resp);
}

export { apiBookVoList, apiBookSave };
