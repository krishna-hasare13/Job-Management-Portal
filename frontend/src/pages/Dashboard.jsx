import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';
import { 
  LogOut, Briefcase, User, Search, MapPin, 
  Building2, TrendingUp, Clock, CheckCircle, XCircle 
} from 'lucide-react';

const Dashboard = () => {
  const navigate = useNavigate();
  const [jobs, setJobs] = useState([]);
  const [userEmail, setUserEmail] = useState('');
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const token = localStorage.getItem('token');
    if (!token) {
      navigate('/');
      return;
    }
    setUserEmail(localStorage.getItem('userEmail'));

    const fetchJobs = async () => {
      try {
        const response = await api.get('/jobs');
        setJobs(response.data);
      } catch (error) {
        if (error.response?.status === 403) {
          handleLogout();
        }
      } finally {
        setLoading(false);
      }
    };

    fetchJobs();
  }, [navigate]);

  const handleLogout = () => {
    localStorage.removeItem('token');
    navigate('/');
  };

  return (
    <div className="min-h-screen bg-gray-50 flex">
      
      {/* Sidebar Navigation */}
      <aside className="w-64 bg-white border-r border-gray-200 hidden md:block fixed h-full z-10">
        <div className="h-16 flex items-center px-6 border-b border-gray-200">
          <Briefcase className="h-7 w-7 text-indigo-600" />
          <span className="ml-3 text-lg font-bold text-gray-900 tracking-tight">Placement Cell</span>
        </div>
        <nav className="p-4 space-y-1">
          <a href="#" className="flex items-center px-4 py-3 bg-indigo-50 text-indigo-700 rounded-lg group transition-colors font-medium">
            <Briefcase className="mr-3 h-5 w-5" />
            Active Jobs
          </a>
          <a href="#" className="flex items-center px-4 py-3 text-gray-600 hover:bg-gray-50 hover:text-gray-900 rounded-lg group transition-colors font-medium">
            <CheckCircle className="mr-3 h-5 w-5 text-gray-400 group-hover:text-gray-500" />
            Applied
          </a>
          <a href="#" className="flex items-center px-4 py-3 text-gray-600 hover:bg-gray-50 hover:text-gray-900 rounded-lg group transition-colors font-medium">
            <User className="mr-3 h-5 w-5 text-gray-400 group-hover:text-gray-500" />
            My Profile
          </a>
        </nav>
        
        <div className="absolute bottom-0 w-full p-4 border-t border-gray-200">
          <div className="flex items-center mb-3">
            <div className="h-8 w-8 rounded-full bg-indigo-100 flex items-center justify-center text-indigo-600 font-bold">
              {userEmail.charAt(0).toUpperCase()}
            </div>
            <div className="ml-3 overflow-hidden">
              <p className="text-sm font-medium text-gray-700 truncate">{userEmail}</p>
              <p className="text-xs text-gray-500">Student</p>
            </div>
          </div>
          <button 
            onClick={handleLogout}
            className="flex items-center w-full px-2 py-2 text-sm text-red-600 hover:bg-red-50 rounded-md transition-colors"
          >
            <LogOut className="mr-2 h-4 w-4" />
            Sign Out
          </button>
        </div>
      </aside>

      {/* Main Content */}
      <main className="flex-1 md:ml-64 p-8">
        {/* Header Section */}
        <div className="flex flex-col md:flex-row md:items-center justify-between mb-8">
          <div>
            <h1 className="text-2xl font-bold text-gray-900">Dashboard</h1>
            <p className="text-gray-500 mt-1">Explore and apply to the latest opportunities.</p>
          </div>
          <div className="mt-4 md:mt-0 relative">
            <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
              <Search className="h-5 w-5 text-gray-400" />
            </div>
            <input
              type="text"
              className="block w-full md:w-64 pl-10 pr-3 py-2 border border-gray-300 rounded-md leading-5 bg-white placeholder-gray-500 focus:outline-none focus:placeholder-gray-400 focus:ring-1 focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm transition-all"
              placeholder="Search companies..."
            />
          </div>
        </div>

        {/* Quick Stats Row */}
        <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
          <div className="bg-white p-6 rounded-xl shadow-sm border border-gray-100 flex items-center">
            <div className="p-3 rounded-full bg-blue-50 text-blue-600 mr-4">
              <Briefcase className="h-6 w-6" />
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500">Active Jobs</p>
              <p className="text-2xl font-bold text-gray-900">{jobs.length}</p>
            </div>
          </div>
          <div className="bg-white p-6 rounded-xl shadow-sm border border-gray-100 flex items-center">
            <div className="p-3 rounded-full bg-green-50 text-green-600 mr-4">
              <CheckCircle className="h-6 w-6" />
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500">Applied</p>
              <p className="text-2xl font-bold text-gray-900">0</p>
            </div>
          </div>
          <div className="bg-white p-6 rounded-xl shadow-sm border border-gray-100 flex items-center">
            <div className="p-3 rounded-full bg-purple-50 text-purple-600 mr-4">
              <TrendingUp className="h-6 w-6" />
            </div>
            <div>
              <p className="text-sm font-medium text-gray-500">Success Rate</p>
              <p className="text-2xl font-bold text-gray-900">N/A</p>
            </div>
          </div>
        </div>

        {/* Job Listings Grid */}
        <h2 className="text-lg font-semibold text-gray-900 mb-4">Latest Openings</h2>
        
        {loading ? (
          <div className="text-center py-20 text-gray-500">Loading opportunities...</div>
        ) : jobs.length === 0 ? (
          <div className="bg-white p-12 text-center rounded-xl border border-dashed border-gray-300">
            <Briefcase className="h-12 w-12 text-gray-300 mx-auto mb-4" />
            <h3 className="text-lg font-medium text-gray-900">No jobs active right now</h3>
            <p className="text-gray-500">Check back later for new opportunities.</p>
          </div>
        ) : (
          <div className="grid gap-6 md:grid-cols-2 xl:grid-cols-3">
            {jobs.map((job) => (
              <div key={job.id} className="bg-white rounded-xl shadow-sm border border-gray-100 hover:shadow-md transition-shadow duration-200 overflow-hidden flex flex-col">
                <div className="p-6 flex-1">
                  <div className="flex justify-between items-start mb-4">
                    <div className="h-12 w-12 bg-gray-100 rounded-lg flex items-center justify-center text-gray-500">
                      <Building2 className="h-6 w-6" />
                    </div>
                    <span className="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-green-100 text-green-800">
                      Active
                    </span>
                  </div>
                  <h3 className="text-lg font-bold text-gray-900 mb-1">{job.role}</h3>
                  <p className="text-sm font-medium text-indigo-600 mb-4">{job.companyName}</p>
                  
                  <p className="text-gray-500 text-sm line-clamp-3 mb-4">{job.description}</p>
                  
                  <div className="flex flex-wrap gap-2 text-xs text-gray-500">
                    <div className="flex items-center bg-gray-50 px-2 py-1 rounded">
                      <MapPin className="h-3 w-3 mr-1" />
                      {job.location || "Remote"}
                    </div>
                    <div className="flex items-center bg-gray-50 px-2 py-1 rounded">
                      <Clock className="h-3 w-3 mr-1" />
                      Full Time
                    </div>
                  </div>
                </div>
                
                <div className="bg-gray-50 px-6 py-4 border-t border-gray-100 flex items-center justify-between">
                  <div>
                    <span className="text-xs text-gray-500 block">Package</span>
                    <span className="font-bold text-gray-900">₹{job.packageLpa} LPA</span>
                  </div>
                  <button className="px-4 py-2 bg-indigo-600 text-white text-sm font-medium rounded-lg hover:bg-indigo-700 transition-colors">
                    Apply Now
                  </button>
                </div>
              </div>
            ))}
          </div>
        )}
      </main>
    </div>
  );
};

export default Dashboard;