import React, { useState } from 'react';
import { FileText, Download, Upload, Search, Filter, Calendar, Stethoscope } from 'lucide-react';

const MedicalRecords: React.FC = () => {
  const [selectedPatient, setSelectedPatient] = useState('');
  const [searchTerm, setSearchTerm] = useState('');

  const medicalRecords = [
    {
      id: 1,
      patient: 'John Smith',
      recordType: 'Lab Results',
      date: '2024-01-20',
      doctor: 'Dr. Sarah Wilson',
      diagnosis: 'Hypertension Follow-up',
      status: 'Complete',
      fileSize: '2.4 MB'
    },
    {
      id: 2,
      patient: 'Emma Johnson',
      recordType: 'X-Ray',
      date: '2024-01-18',
      doctor: 'Dr. Michael Chen',
      diagnosis: 'Chest X-Ray - Clear',
      status: 'Complete',
      fileSize: '5.2 MB'
    },
    {
      id: 3,
      patient: 'Michael Brown',
      recordType: 'ECG',
      date: '2024-01-15',
      doctor: 'Dr. Sarah Wilson',
      diagnosis: 'Cardiac Evaluation',
      status: 'Pending Review',
      fileSize: '1.8 MB'
    },
    {
      id: 4,
      patient: 'Sarah Davis',
      recordType: 'Ultrasound',
      date: '2024-01-22',
      doctor: 'Dr. Emily Rodriguez',
      diagnosis: '20-week Prenatal Scan',
      status: 'Complete',
      fileSize: '8.1 MB'
    },
    {
      id: 5,
      patient: 'David Wilson',
      recordType: 'Blood Test',
      date: '2024-01-19',
      doctor: 'Dr. Michael Chen',
      diagnosis: 'Annual Physical',
      status: 'In Progress',
      fileSize: '0.9 MB'
    },
  ];

  const patients = ['All Patients', 'John Smith', 'Emma Johnson', 'Michael Brown', 'Sarah Davis', 'David Wilson'];

  const filteredRecords = medicalRecords.filter(record => {
    const matchesPatient = selectedPatient === '' || selectedPatient === 'All Patients' || record.patient === selectedPatient;
    const matchesSearch = record.patient.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         record.recordType.toLowerCase().includes(searchTerm.toLowerCase()) ||
                         record.diagnosis.toLowerCase().includes(searchTerm.toLowerCase());
    return matchesPatient && matchesSearch;
  });

  const getStatusColor = (status: string) => {
    switch (status) {
      case 'Complete':
        return 'bg-green-100 text-green-800';
      case 'Pending Review':
        return 'bg-yellow-100 text-yellow-800';
      case 'In Progress':
        return 'bg-blue-100 text-blue-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  };

  const getRecordIcon = (recordType: string) => {
    switch (recordType) {
      case 'Lab Results':
      case 'Blood Test':
        return <Stethoscope className="w-5 h-5 text-blue-600" />;
      case 'X-Ray':
      case 'Ultrasound':
        return <FileText className="w-5 h-5 text-green-600" />;
      case 'ECG':
        return <Calendar className="w-5 h-5 text-red-600" />;
      default:
        return <FileText className="w-5 h-5 text-gray-600" />;
    }
  };

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-3xl font-bold text-gray-900">Medical Records</h1>
          <p className="text-gray-600 mt-2">Access and manage patient medical records and documents</p>
        </div>
        <button className="bg-blue-600 text-white px-4 py-2 rounded-lg hover:bg-blue-700 transition-colors duration-200 flex items-center space-x-2">
          <Upload className="w-4 h-4" />
          <span>Upload Record</span>
        </button>
      </div>

      {/* Filters and Search */}
      <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">Patient</label>
            <select
              value={selectedPatient}
              onChange={(e) => setSelectedPatient(e.target.value)}
              className="w-full px-3 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
            >
              {patients.map(patient => (
                <option key={patient} value={patient}>{patient}</option>
              ))}
            </select>
          </div>
          <div>
            <label className="block text-sm font-medium text-gray-700 mb-1">Search Records</label>
            <div className="relative">
              <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 text-gray-400 w-4 h-4" />
              <input
                type="text"
                placeholder="Search by patient, type, or diagnosis..."
                className="w-full pl-10 pr-4 py-2 border border-gray-300 rounded-lg focus:ring-2 focus:ring-blue-500 focus:border-transparent"
                value={searchTerm}
                onChange={(e) => setSearchTerm(e.target.value)}
              />
            </div>
          </div>
          <div className="flex items-end">
            <button className="w-full flex items-center justify-center space-x-2 px-4 py-2 border border-gray-300 rounded-lg hover:bg-gray-50 transition-colors duration-200">
              <Filter className="w-4 h-4" />
              <span>Advanced Filter</span>
            </button>
          </div>
        </div>
      </div>

      {/* Records Grid */}
      <div className="grid grid-cols-1 lg:grid-cols-2 xl:grid-cols-3 gap-6">
        {filteredRecords.map((record) => (
          <div key={record.id} className="bg-white rounded-xl shadow-sm border border-gray-200 hover:shadow-md transition-shadow duration-200">
            <div className="p-6">
              <div className="flex items-center justify-between mb-4">
                <div className="flex items-center space-x-3">
                  <div className="p-2 bg-gray-50 rounded-lg">
                    {getRecordIcon(record.recordType)}
                  </div>
                  <div>
                    <h3 className="font-semibold text-gray-900">{record.recordType}</h3>
                    <p className="text-sm text-gray-500">{record.patient}</p>
                  </div>
                </div>
                <span className={`inline-flex px-2 py-1 text-xs font-semibold rounded-full ${getStatusColor(record.status)}`}>
                  {record.status}
                </span>
              </div>
              
              <div className="space-y-3">
                <div className="flex items-center justify-between text-sm">
                  <span className="text-gray-500">Date:</span>
                  <span className="text-gray-900">{new Date(record.date).toLocaleDateString()}</span>
                </div>
                <div className="flex items-center justify-between text-sm">
                  <span className="text-gray-500">Doctor:</span>
                  <span className="text-gray-900">{record.doctor}</span>
                </div>
                <div className="flex items-center justify-between text-sm">
                  <span className="text-gray-500">File Size:</span>
                  <span className="text-gray-900">{record.fileSize}</span>
                </div>
              </div>
              
              <div className="mt-4 pt-4 border-t border-gray-200">
                <p className="text-sm text-gray-700 mb-3">{record.diagnosis}</p>
                <div className="flex items-center space-x-2">
                  <button className="flex-1 flex items-center justify-center space-x-1 px-3 py-2 bg-blue-600 text-white rounded-lg hover:bg-blue-700 transition-colors duration-200">
                    <FileText className="w-4 h-4" />
                    <span className="text-sm">View</span>
                  </button>
                  <button className="flex items-center justify-center space-x-1 px-3 py-2 border border-gray-300 rounded-lg hover:bg-gray-50 transition-colors duration-200">
                    <Download className="w-4 h-4" />
                    <span className="text-sm">Download</span>
                  </button>
                </div>
              </div>
            </div>
          </div>
        ))}
      </div>

      {filteredRecords.length === 0 && (
        <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-12 text-center">
          <FileText className="w-12 h-12 text-gray-300 mx-auto mb-4" />
          <h3 className="text-lg font-medium text-gray-900 mb-2">No records found</h3>
          <p className="text-gray-500">Try adjusting your search criteria or filters.</p>
        </div>
      )}

      {/* Summary Statistics */}
      <div className="grid grid-cols-1 md:grid-cols-4 gap-6">
        <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6 text-center">
          <div className="text-2xl font-bold text-blue-600 mb-2">{medicalRecords.length}</div>
          <div className="text-sm text-gray-600">Total Records</div>
        </div>
        <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6 text-center">
          <div className="text-2xl font-bold text-green-600 mb-2">
            {medicalRecords.filter(r => r.status === 'Complete').length}
          </div>
          <div className="text-sm text-gray-600">Complete</div>
        </div>
        <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6 text-center">
          <div className="text-2xl font-bold text-yellow-600 mb-2">
            {medicalRecords.filter(r => r.status === 'Pending Review').length}
          </div>
          <div className="text-sm text-gray-600">Pending Review</div>
        </div>
        <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6 text-center">
          <div className="text-2xl font-bold text-blue-600 mb-2">
            {medicalRecords.filter(r => r.status === 'In Progress').length}
          </div>
          <div className="text-sm text-gray-600">In Progress</div>
        </div>
      </div>
    </div>
  );
};

export default MedicalRecords;