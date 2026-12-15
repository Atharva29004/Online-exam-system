package exam.web;
import java.security.*; import java.util.HexFormat;
import javax.crypto.SecretKeyFactory; import javax.crypto.spec.PBEKeySpec;
public class Passwords {
  public static String hash(String pw){ byte[] salt=new byte[16]; new SecureRandom().nextBytes(salt);
    return HexFormat.of().formatHex(salt)+":"+derive(pw,salt); }
  public static boolean matches(String pw,String stored){ String[] p=stored.split(":");
    return MessageDigest.isEqual(derive(pw,HexFormat.of().parseHex(p[0])).getBytes(),p[1].getBytes()); }
  private static String derive(String pw,byte[] salt){
    try { var spec=new PBEKeySpec(pw.toCharArray(),salt,100000,256);
      return HexFormat.of().formatHex(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded());
    } catch (GeneralSecurityException e) { throw new IllegalStateException(e); }
  }
}
