import React, { useState, useEffect } from 'react';
import { getSessions, saveSessions, getSubjects } from '../utils/storage';

const History = () => {
  const [sessions, setSessions] = useState([]);
  const [subjects, setSubjects] = useState([]);

  useEffect(() => {
    // Load data and sort newest first
    const loadedSessions = getSessions();
    setSessions(loadedSessions.sort((a, b) => new Date(b.date) - new Date(a.date)));
    setSubjects(getSubjects());
  }, []);

  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this session?')) {
      const updatedSessions = sessions.filter(s => s.id !== id);
      setSessions(updatedSessions);
      saveSessions(updatedSessions);
    }
  };

  const getSubjectColor = (subjectName) => {
    const subject = subjects.find(s => s.name === subjectName);
    return subject ? subject.color : '#CBD5E1'; // Default gray-300
  };

  return (
    <div className="p-4 max-w-md mx-auto">
      <h2 className="text-xl font-bold mb-4">Study History</h2>

      {sessions.length === 0 ? (
        <div className="flex flex-col items-center justify-center py-12 text-gray-400">
          <span className="text-5xl mb-2">📜</span>
          <p>No study sessions yet.</p>
        </div>
      ) : (
        <div className="space-y-3 overflow-y-auto max-h-[70vh]">
          {sessions.map((session) => (
            <div key={session.id} className="bg-white p-4 rounded-lg shadow-sm border border-gray-100 flex justify-between items-center">
              <div className="flex items-center space-x-3">
                <div
                  className="w-3 h-3 rounded-full"
                  style={{ backgroundColor: getSubjectColor(session.subject) }}
                ></div>
                <div>
                  <div className="font-medium">{session.subject}</div>
                  <div className="text-xs text-gray-500">
                    {new Date(session.date).toLocaleDateString()} • {session.duration} min
                  </div>
                </div>
              </div>
              <button
                onClick={() => handleDelete(session.id)}
                className="text-red-400 hover:text-red-600 p-2"
                aria-label="Delete session"
              >
                🗑️
              </button>
            </div>
          ))}
        </div>
      )}
    </div>
  );
};

export default History;
