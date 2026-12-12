import { useEffect, useState } from "react";
import api from "../../services/api";

function Statistics() {
    const [stats, setStats] = useState({
        students: 0,
        companies: 0,
        internships: 0,
        successRate: 0
    });
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        async function loadRealStatistics() {
            try {
                setLoading(true);
                // Public endpoint that returns only totals (no student or application details)
                const { data } = await api.get("/public/stats");

                setStats({
                    students: data.students ?? 0,
                    companies: data.companies ?? 0,
                    internships: data.internships ?? 0,
                    successRate: data.successRate ?? 0
                });
            } catch (error) {
                console.error("Failed to load statistics", error);
                setStats({ students: 0, companies: 0, internships: 0, successRate: 0 });
            } finally {
                setLoading(false);
            }
        }

        loadRealStatistics();
    }, []);

    return (
        <section className="py-10 md:py-12 bg-slate-50 border-b border-slate-200">
            <div className="max-w-6xl mx-auto px-4 sm:px-6">
                <div className="grid grid-cols-2 md:grid-cols-4 gap-6 md:gap-8 text-center">
                    {/* Stat Item - Students */}
                    <div className="space-y-1 bg-white border border-slate-200/80 rounded-xl p-4 sm:p-5 shadow-sm">
                        <h2 className="text-2xl sm:text-3xl md:text-4xl font-extrabold tracking-tight text-blue-600">
                            {loading ? "..." : `${stats.students}+`}
                        </h2>
                        <p className="text-xs sm:text-sm text-slate-500 font-semibold uppercase tracking-wider">
                            Students
                        </p>
                    </div>

                    {/* Stat Item - Companies */}
                    <div className="space-y-1 bg-white border border-slate-200/80 rounded-xl p-4 sm:p-5 shadow-sm">
                        <h2 className="text-2xl sm:text-3xl md:text-4xl font-extrabold tracking-tight text-blue-600">
                            {loading ? "..." : `${stats.companies}+`}
                        </h2>
                        <p className="text-xs sm:text-sm text-slate-500 font-semibold uppercase tracking-wider">
                            Companies
                        </p>
                    </div>

                    {/* Stat Item - Internships */}
                    <div className="space-y-1 bg-white border border-slate-200/80 rounded-xl p-4 sm:p-5 shadow-sm">
                        <h2 className="text-2xl sm:text-3xl md:text-4xl font-extrabold tracking-tight text-blue-600">
                            {loading ? "..." : `${stats.internships}+`}
                        </h2>
                        <p className="text-xs sm:text-sm text-slate-500 font-semibold uppercase tracking-wider">
                            Internships
                        </p>
                    </div>

                    {/* Stat Item - Success */}
                    <div className="space-y-1 bg-white border border-slate-200/80 rounded-xl p-4 sm:p-5 shadow-sm">
                        <h2 className="text-2xl sm:text-3xl md:text-4xl font-extrabold tracking-tight text-blue-600">
                            {loading ? "..." : `${stats.successRate}%`}
                        </h2>
                        <p className="text-xs sm:text-sm text-slate-500 font-semibold uppercase tracking-wider">
                            Success
                        </p>
                    </div>
                </div>
            </div>
        </section>
    );
}

export default Statistics;