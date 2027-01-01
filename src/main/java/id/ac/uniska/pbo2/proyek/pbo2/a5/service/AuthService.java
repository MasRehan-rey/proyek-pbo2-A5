package id.ac.uniska.pbo2.proyek.pbo2.a5.service;
import id.ac.uniska.pbo2.proyek.pbo2.a5.config.Database; import java.sql.*; import java.nio.charset.StandardCharsets; import java.security.MessageDigest;
public class AuthService {
 public boolean login(String username,char[] password){String sql="SELECT password_hash FROM admin WHERE username=?";try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,username);try(ResultSet r=p.executeQuery()){if(!r.next())return false;String stored=r.getString(1);String entered=sha256(new String(password));return MessageDigest.isEqual(stored.toLowerCase().getBytes(StandardCharsets.UTF_8),entered.getBytes(StandardCharsets.UTF_8));}}catch(SQLException e){throw new IllegalStateException("Tidak dapat mengakses database untuk login: "+e.getMessage(),e);}}
 private String sha256(String value){try{byte[] b=MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));StringBuilder s=new StringBuilder();for(byte x:b)s.append(String.format("%02x",x));return s.toString();}catch(Exception e){throw new IllegalStateException(e);}}
}
