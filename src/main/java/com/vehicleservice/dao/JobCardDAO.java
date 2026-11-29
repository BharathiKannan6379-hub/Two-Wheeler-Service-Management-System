package com.vehicleservice.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;


import com.vehicleservice.model.JobCard;
import com.vehicleservice.util.DBConnection;


public class JobCardDAO{
	
	
	public String generateNextJobNo() {
		
		String sql ="select job_no from job_cards order by "
				+ "cast(substring(job_no,4) as unsigned) desc limit 1";
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()){
			
			if(rs.next()) {
				String lastJobNo = rs.getString("job_no");
				int currentNum = Integer.parseInt(lastJobNo.substring(3));
				return String.format("JC-%04d", currentNum + 1);
			}
			
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return "JC-0001";
	}
	
	
	
	public boolean isAnActiveJob(String vehicleNo) {
		
		String sql = "select 1 from job_cards "
				+ "where vehicle_no = ? and status !='Delivered' limit 1";
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);){
			
			ps.setString(1, vehicleNo);
			
			try(ResultSet rs = ps.executeQuery()){
				return rs.next();
			}
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
		
	
	public boolean addJobCard(JobCard JC){
		
		String sql = "insert into job_cards (job_no,vehicle_no,in_date,complaint,status,amount) "
				+ "values (?,?,?,?,?,?)";
		
		try(Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement(sql)){
			
			
			ps.setString(1,JC.getJobNo() );
			ps.setString(2,JC.getVehicleNo());
			ps.setDate(3,(Date)(JC.getInDate()));
			ps.setString(4,JC.getComplaint());
			ps.setString(5,JC.getStatus());
			ps.setBigDecimal(6,JC.getAmount());
			
			int result = ps.executeUpdate();
			
			return result > 0;
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return false;
	}
	
	
	public List<JobCard> getAllJobCards(){
		
		List<JobCard> jobCards = new ArrayList<>();
		
		String sql = "select * from job_cards order by in_date desc,job_no desc";
		
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery();){
			
			while(rs.next()) {
				
				JobCard JC = new JobCard();
				
				JC.setJobNo(rs.getString("job_no"));
				JC.setVehicleNo(rs.getString("vehicle_no"));
				JC.setInDate(rs.getDate("in_date"));
				JC.setComplaint(rs.getString("complaint"));
				JC.setStatus(rs.getString("status"));
				JC.setAmount(rs.getBigDecimal("amount"));
				
				jobCards.add(JC);
				
			}	
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return jobCards;
		
	}
	
	
	public boolean updateJobCardStatus(String jobNo, String newStatus) {
	    String sql = "update job_cards set status = ? where job_no = ? and status != 'Delivered'";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, newStatus);
	        ps.setString(2, jobNo);
	        return ps.executeUpdate() > 0;
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}
	
	
	public Map<String, Integer> getStatusCounts() {
	    Map<String, Integer> counts = new HashMap<>();
	    counts.put("Total", 0);
	    counts.put("Received", 0);
	    counts.put("In_Progress", 0);
	    counts.put("Ready", 0);
	    counts.put("Delivered", 0);

	    String sql = "select status, count(*) as count from job_cards group by status";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {

	        int total = 0;
	        while (rs.next()) {
	            String status = rs.getString("status");
	            int count = rs.getInt("count");
	            counts.put(status, count);
	            total += count; 
	        }
	        counts.put("Total", total);

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return counts;
	}
	
	
    public List<JobCard> searchJobCards(String vehicleNo) {
        List<JobCard> jobCards = new ArrayList<>();
        String sql = "SELECT * FROM job_cards WHERE vehicle_no LIKE ? ORDER BY in_date DESC, job_no DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + vehicleNo + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    JobCard jc = new JobCard();
                    jc.setJobNo(rs.getString("job_no"));
                    jc.setVehicleNo(rs.getString("vehicle_no"));
                    jc.setInDate(rs.getDate("in_date"));
                    jc.setComplaint(rs.getString("complaint"));
                    jc.setStatus(rs.getString("status"));
                    jc.setAmount(rs.getBigDecimal("amount"));
                    jobCards.add(jc);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobCards;
    }
	
    
    public Map<String, Object> getBillDetails(String jobNo) {
        Map<String, Object> bill = new HashMap<>();
        String sql = "SELECT j.job_no, j.vehicle_no, j.in_date, j.complaint, j.status, j.amount, "
                   + "v.owner_name, v.mobile, v.model "
                   + "FROM job_cards j "
                   + "JOIN vehicles v ON j.vehicle_no = v.vehicle_no "
                   + "WHERE j.job_no = ? AND j.status = 'Delivered'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, jobNo);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    bill.put("jobNo", rs.getString("job_no"));
                    bill.put("vehicleNo", rs.getString("vehicle_no"));
                    bill.put("inDate", rs.getDate("in_date"));
                    bill.put("complaint", rs.getString("complaint"));
                    bill.put("status", rs.getString("status"));
                    bill.put("amount", rs.getBigDecimal("amount"));
                    bill.put("ownerName", rs.getString("owner_name"));
                    bill.put("mobile", rs.getString("mobile"));
                    bill.put("model", rs.getString("model"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bill;
    }
	
}