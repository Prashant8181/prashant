import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Database operations for garage service records. */
public class ServiceRecordDAO {
    public int add(ServiceRecord record) throws SQLException {
        String sql = "INSERT INTO ServiceRecords "
                + "(Name, Mob, VehicleNo, Model, RunningKM, NextDueKM, ServiceDate, NextServiceDate, InvoiceNo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, record.getName());
            ps.setString(2, record.getMob());
            ps.setString(3, record.getVehicleNo());
            ps.setString(4, record.getModel());
            setInteger(ps, 5, record.getRunningKM());
            setInteger(ps, 6, record.getNextDueKM());
            setDate(ps, 7, record.getServiceDate());
            setDate(ps, 8, record.getNextServiceDate());
            ps.setString(9, record.getInvoiceNo());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) return keys.getInt(1);
            }
            return -1;
        }
    }

    public List<ServiceRecord> getAll() throws SQLException {
        String sql = "SELECT * FROM ServiceRecords ORDER BY ServiceDate DESC, RowNo DESC";
        List<ServiceRecord> records = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) records.add(map(rs));
        }
        return records;
    }

    public ServiceRecord getById(int rowNo) throws SQLException {
        String sql = "SELECT * FROM ServiceRecords WHERE RowNo = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, rowNo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public boolean update(ServiceRecord record) throws SQLException {
        String sql = "UPDATE ServiceRecords SET Name=?, Mob=?, VehicleNo=?, Model=?, RunningKM=?, "
                + "NextDueKM=?, ServiceDate=?, NextServiceDate=?, InvoiceNo=? WHERE RowNo=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, record.getName()); ps.setString(2, record.getMob());
            ps.setString(3, record.getVehicleNo()); ps.setString(4, record.getModel());
            setInteger(ps, 5, record.getRunningKM()); setInteger(ps, 6, record.getNextDueKM());
            setDate(ps, 7, record.getServiceDate()); setDate(ps, 8, record.getNextServiceDate());
            ps.setString(9, record.getInvoiceNo()); ps.setInt(10, record.getRowNo());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int rowNo) throws SQLException {
        String sql = "DELETE FROM ServiceRecords WHERE RowNo = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, rowNo);
            return ps.executeUpdate() > 0;
        }
    }

    private static ServiceRecord map(ResultSet rs) throws SQLException {
        ServiceRecord r = new ServiceRecord();
        r.setRowNo(rs.getInt("RowNo")); r.setName(rs.getString("Name"));
        r.setMob(rs.getString("Mob")); r.setVehicleNo(rs.getString("VehicleNo"));
        r.setModel(rs.getString("Model"));
        int running = rs.getInt("RunningKM"); r.setRunningKM(rs.wasNull() ? null : running);
        int due = rs.getInt("NextDueKM"); r.setNextDueKM(rs.wasNull() ? null : due);
        Date service = rs.getDate("ServiceDate"); r.setServiceDate(service == null ? null : service.toLocalDate());
        Date next = rs.getDate("NextServiceDate"); r.setNextServiceDate(next == null ? null : next.toLocalDate());
        r.setInvoiceNo(rs.getString("InvoiceNo"));
        return r;
    }
    private static void setInteger(PreparedStatement ps, int index, Integer value) throws SQLException {
        if (value == null) ps.setNull(index, Types.INTEGER); else ps.setInt(index, value);
    }
    private static void setDate(PreparedStatement ps, int index, java.time.LocalDate value) throws SQLException {
        if (value == null) ps.setNull(index, Types.DATE); else ps.setDate(index, Date.valueOf(value));
    }
}
