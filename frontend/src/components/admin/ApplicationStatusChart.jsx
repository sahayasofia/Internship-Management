import { PieChart, Pie, Cell, Tooltip, ResponsiveContainer, Legend } from "recharts";

// Colour by status name (the API returns statuses in no fixed order)
const STATUS_COLORS = {
    PENDING: "#F59E0B",     // amber
    SHORTLISTED: "#3B82F6", // blue
    ACCEPTED: "#16A34A",    // green
    REJECTED: "#E11D48"     // rose
};

function ApplicationStatusChart({ data }) {
    const chartData = Object.entries(data).map(([name, value]) => ({
        name: name.toUpperCase(),
        value
    }));

    return (
        <div className="bg-white border border-slate-200 rounded-xl p-4 shadow-sm h-[320px]">
            <h3 className="text-base font-semibold text-slate-900 mb-3 tracking-tight">
                Application Status Distribution
            </h3>
            <div className="h-[230px]">
                <ResponsiveContainer width="100%" height="100%">
                    <PieChart>
                        <Pie
                            data={chartData}
                            dataKey="value"
                            nameKey="name"
                            innerRadius={45}
                            outerRadius={70}
                            paddingAngle={3}
                            labelLine={false}
                            isAnimationActive={false}
                        >
                            {chartData.map((entry, index) => (
                                <Cell
                                    key={index}
                                    fill={STATUS_COLORS[entry.name] || "#94A3B8"}
                                />
                            ))}
                        </Pie>
                        <Tooltip
                            contentStyle={{
                                backgroundColor: "#ffffff",
                                borderRadius: "8px",
                                border: "1px solid #E2E8F0",
                                fontSize: "12px",
                                fontWeight: "600",
                                color: "#0F172A"
                            }}
                        />
                        <Legend
                            verticalAlign="bottom"
                            height={32}
                            iconType="circle"
                            iconSize={8}
                            wrapperStyle={{
                                fontSize: "12px",
                                fontWeight: "700",
                                color: "#64748B",
                                textTransform: "uppercase"
                            }}
                        />
                    </PieChart>
                </ResponsiveContainer>
            </div>
        </div>
    );
}

export default ApplicationStatusChart;