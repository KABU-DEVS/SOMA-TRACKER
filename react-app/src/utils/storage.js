// LocalStorage helper functions for Pomodoro Tracker

export const getSubjects = () => {
  const subjects = localStorage.getItem('subjects');
  return subjects ? JSON.parse(subjects) : [];
};

export const saveSubjects = (subjects) => {
  localStorage.setItem('subjects', JSON.stringify(subjects));
};

export const getSessions = () => {
  const sessions = localStorage.getItem('sessions');
  return sessions ? JSON.parse(sessions) : [];
};

export const saveSessions = (sessions) => {
  localStorage.setItem('sessions', JSON.stringify(sessions));
};
