import { createSlice } from '@reduxjs/toolkit';

const bookSlice = createSlice({
  name: 'book',
  initialState: {
    bookVoList: [],
  },
  reducers: {
    setBookVoList: (state, action) => {
      state.bookVoList = action.payload;
    },
    saveBookVo: (state, action) => {
      state.todoVoList.push(action.payload);
    },
  },
});

export const { setBookVoList, saveBookVo } = bookSlice.actions;

export default bookSlice.reducer;
