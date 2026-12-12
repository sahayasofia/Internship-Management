import { UserPlus, Sparkles, Clock } from "lucide-react";

function RecentActivity({ dashboard }) {
    const activities = dashboard.recentApplications || [];

    return (
        <div className="bg-white border border-slate-200/80 rounded-xl p-5 shadow-[0_1px_3px_0_rgba(0,0,0,0.02)]">
            <h3 className="text-base font-semibold text-slate-900 tracking-tight mb-4">
                Recent Portal Activity
            </h3>

            {activities.length === 0 ? (
                <p className="text-xs text-slate-400 py-4 text-center">No recent activities logs recorded.</p>
            ) : (
                <div className="space-y-3.5">
                    {activities.slice(0, 4).map((app) => (
                        <div
                            key={app.id}
                            className="flex items-start gap-3 text-xs"
                        >
                            <div className="bg-slate-50 border border-slate-100 p-1.5 rounded-lg text-slate-500 shrink-0">
                                <UserPlus size={12} />
                            </div>
                            <div className="min-w-0">
                                <p className="text-slate-600 leading-normal">
                                    <span className="font-bold text-slate-900">{app.student.fullName}</span>
                                    {" applied for the "}
                                    <span className="font-semibold text-slate-950">{app.internship.title}</span>
                                    {" role."}
                                </p>
                                <span className="text-2xs text-slate-400 mt-1 block font-medium flex items-center gap-1">
                                    <Clock size={10} />
                                    {app.appliedAt ? app.appliedAt.substring(0, 10) : "Just now"}
                                </span>
                            </div>
                        </div>
                    ))}
                </div>
            )}
        </div>
    );
}

export default RecentActivity;