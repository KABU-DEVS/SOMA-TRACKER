import React, { useState } from 'react';
import History from './components/History';
import Subjects from './components/Subjects';

function App() {
  const [activeTab, setActiveTab] = useState('history');

  return (
    <div className="min-h-screen bg-gray-50 text-gray-900 font-sans">
      <nav className="bg-white border-b sticky top-0 z-10">
        <div className="flex justify-around p-2">
          <button
            onClick={() => setActiveTab('history')}
            className={`px-4 py-2 rounded-lg text-sm font-medium ${activeTab === 'history' ? 'bg-blue-50 text-blue-600' : 'text-gray-500'}`}
          >
            History
          </button>
          <button
            onClick={() => setActiveTab('subjects')}
            className={`px-4 py-2 rounded-lg text-sm font-medium ${activeTab === 'subjects' ? 'bg-blue-50 text-blue-600' : 'text-gray-500'}`}
          >
            Subjects
          </button>
        </div>
      </nav>

      <main className="pb-20">
        {activeTab === 'history' ? <History /> : <Subjects />}
      </main>
    </div>
  );
}

export default App;
