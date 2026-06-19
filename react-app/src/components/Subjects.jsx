import React, { useState, useEffect } from 'react';
import { getSubjects, saveSubjects } from '../utils/storage';

const COLORS = [
  "#3B82F6", "#10B981", "#F59E0B", "#EF4444",
  "#8B5CF6", "#EC4899", "#06B6D4", "#84CC16"
];

const Subjects = () => {
  const [subjects, setSubjects] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingSubject, setEditingSubject] = useState(null);
  const [name, setName] = useState('');
  const [color, setColor] = useState(COLORS[0]);
  const [error, setError] = useState('');

  useEffect(() => {
    setSubjects(getSubjects());
  }, []);

  const openModal = (subject = null) => {
    if (subject) {
      setEditingSubject(subject);
      setName(subject.name);
      setColor(subject.color);
    } else {
      setEditingSubject(null);
      setName('');
      setColor(COLORS[0]);
    }
    setError('');
    setIsModalOpen(true);
  };

  const handleSave = () => {
    const trimmedName = name.trim();
    if (!trimmedName) {
      setError('Name cannot be empty.');
      return;
    }

    const duplicate = subjects.find(s =>
      s.name.toLowerCase() === trimmedName.toLowerCase() &&
      (!editingSubject || s.id !== editingSubject.id)
    );

    if (duplicate) {
      setError('Subject name already exists.');
      return;
    }

    let updatedSubjects;
    if (editingSubject) {
      updatedSubjects = subjects.map(s =>
        s.id === editingSubject.id ? { ...s, name: trimmedName, color } : s
      );
    } else {
      const newSubject = { id: Date.now().toString(), name: trimmedName, color };
      updatedSubjects = [...subjects, newSubject];
    }

    setSubjects(updatedSubjects);
    saveSubjects(updatedSubjects);
    setIsModalOpen(false);
  };

  const handleDelete = (id) => {
    if (window.confirm('Are you sure you want to delete this subject? History will be kept.')) {
      const updatedSubjects = subjects.filter(s => s.id !== id);
      setSubjects(updatedSubjects);
      saveSubjects(updatedSubjects);
    }
  };

  return (
    <div className="p-4 max-w-md mx-auto">
      <div className="flex justify-between items-center mb-6">
        <h2 className="text-xl font-bold">Manage Subjects</h2>
        <button
          onClick={() => openModal()}
          className="bg-blue-600 text-white px-3 py-1.5 rounded-md text-sm font-medium"
        >
          + Add Subject
        </button>
      </div>

      <div className="space-y-2">
        {subjects.map(subject => (
          <div key={subject.id} className="flex justify-between items-center p-3 bg-white rounded-lg border border-gray-100">
            <div className="flex items-center space-x-3">
              <div className="w-4 h-4 rounded-full" style={{ backgroundColor: subject.color }}></div>
              <span className="font-medium text-gray-700">{subject.name}</span>
            </div>
            <div className="flex space-x-2">
              <button onClick={() => openModal(subject)} className="text-blue-500 text-sm">Edit</button>
              <button onClick={() => handleDelete(subject.id)} className="text-red-500 text-sm">Delete</button>
            </div>
          </div>
        ))}
      </div>

      {isModalOpen && (
        <div className="fixed inset-0 bg-black bg-opacity-50 flex items-center justify-center p-4">
          <div className="bg-white rounded-xl p-6 w-full max-w-xs">
            <h3 className="text-lg font-bold mb-4">{editingSubject ? 'Edit Subject' : 'Add Subject'}</h3>
            <div className="mb-4">
              <label className="block text-xs font-bold text-gray-500 uppercase mb-1">Subject Name</label>
              <input
                type="text"
                value={name}
                onChange={(e) => setName(e.target.value)}
                className="w-full border rounded-md p-2"
                placeholder="e.g. Mathematics"
              />
              {error && <p className="text-red-500 text-xs mt-1">{error}</p>}
            </div>

            <div className="mb-6">
              <label className="block text-xs font-bold text-gray-500 uppercase mb-2">Color</label>
              <div className="flex flex-wrap gap-2">
                {COLORS.map(c => (
                  <button
                    key={c}
                    onClick={() => setColor(c)}
                    className={`w-8 h-8 rounded-full border-2 ${color === c ? 'border-gray-800 scale-110' : 'border-transparent'}`}
                    style={{ backgroundColor: c }}
                  ></button>
                ))}
              </div>
            </div>

            <div className="flex space-x-3">
              <button
                onClick={() => setIsModalOpen(false)}
                className="flex-1 border rounded-md py-2 text-sm font-medium"
              >
                Cancel
              </button>
              <button
                onClick={handleSave}
                className="flex-1 bg-blue-600 text-white rounded-md py-2 text-sm font-medium"
              >
                Save
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
};

export default Subjects;
