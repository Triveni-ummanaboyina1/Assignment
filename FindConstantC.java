import java.io.*;
import java.math.BigInteger;
import java.util.*;
import org.json.simple.*;
import org.json.simple.parser.*;

public class FindConstantC {

    public static void main(String[] args) throws Exception {
        // Compute c for first test case
        BigInteger c1 = computeC("testcase1.json");
        
        // Compute c for second test case
        BigInteger c2 = computeC("testcase2.json");
        
        // Print both constants
        System.out.println(c1);
        System.out.println(c2);
    }

    public static BigInteger computeC(String filename) throws Exception {
        JSONParser parser = new JSONParser();
        JSONObject obj = (JSONObject) parser.parse(new FileReader(filename));

        JSONObject keysObj = (JSONObject) obj.get("keys");
        int n = ((Long) keysObj.get("n")).intValue();
        int k = ((Long) keysObj.get("k")).intValue();

        List<Integer> xs = new ArrayList<>();
        List<BigInteger> ys = new ArrayList<>();

        int count = 0;
        for (Object key : obj.keySet()) {
            if ("keys".equals(key)) continue;
            if (count >= k) break;

            int xi = Integer.parseInt((String) key);
            JSONObject root = (JSONObject) obj.get(key);

            int base = Integer.parseInt((String) root.get("base"));
            String valueStr = (String) root.get("value");

            BigInteger yi = new BigInteger(valueStr, base);

            xs.add(xi);
            ys.add(yi);
            count++;
        }

        BigInteger result = BigInteger.ZERO;

        for (int i = 0; i < k; i++) {
            BigInteger num = ys.get(i);
            BigInteger den = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;

                BigInteger A = BigInteger.valueOf(-xs.get(j));
                BigInteger B = BigInteger.valueOf(xs.get(i) - xs.get(j));

                BigInteger g1 = A.gcd(den);
                if (!g1.equals(BigInteger.ONE)) {
                    A = A.divide(g1);
                    den = den.divide(g1);
                }

                BigInteger g2 = num.gcd(B);
                if (!g2.equals(BigInteger.ONE)) {
                    num = num.divide(g2);
                    B = B.divide(g2);
                }

                num = num.multiply(A);
                den = den.multiply(B);
            }

            BigInteger gFinal = num.gcd(den);
            if (!gFinal.equals(BigInteger.ONE)) {
                num = num.divide(gFinal);
                den = den.divide(gFinal);
            }

            BigInteger term = num.divide(den);
            result = result.add(term);
        }

        return result;
    }
}
