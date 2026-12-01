// Moon Phase Anniversary. Author: Amer Karim
public class Main {
static long[] fillj(long[] a, long v) { java.util.Arrays.fill(a, v); return a; }
static long dfc(long y, long m, long d) {
  if ((m <= 2L)) {
    y = (y - 1L);
  }
  long era = (y/400L);
  long yoe = (y - (era * 400L));
  long mp = 9L;
  if ((m > 2L)) {
    mp = (m - 3L);
  } else {
    mp = (m + 9L);
  }
  long doy = (((((153L * mp) + 2L)/5L) + d) - 1L);
  long doe = ((((yoe * 365L) + (yoe/4L)) - (yoe/100L)) + doy);
  return (((era * 146097L) + doe) - 719468L);
}
static long age(long y, long m, long d) {
  long n = (dfc(y, m, d) - dfc(2000L, 1L, 6L));
  return ((((n * 100000L)%2953059L) + 2953059L)%2953059L);
}
static String phase(long a) {
  long q = ((a * 8L)/2953059L);
  if ((q == 0L)) {
    return "New moon";
  }
  if ((q == 1L)) {
    return "Waxing crescent";
  }
  if ((q == 2L)) {
    return "First quarter";
  }
  if ((q == 3L)) {
    return "Waxing gibbous";
  }
  if ((q == 4L)) {
    return "Full moon";
  }
  if ((q == 5L)) {
    return "Waning gibbous";
  }
  if ((q == 6L)) {
    return "Last quarter";
  }
  return "Waning crescent";
}
static long lit(long a) {
  long h = 1476530L;
  long d = (a - h);
  if ((d < 0L)) {
    d = (0L - d);
  }
  return (100L - ((d * 100L)/h));
}
public static void main(String[] args) {
  long a = age(2024L, 2L, 14L);
  System.out.println((((((phase(a) + " ") + String.valueOf(lit(a))) + "% lit, age ") + String.valueOf((a/100000L))) + " days"));
  a = age(2023L, 6L, 21L);
  System.out.println((((((phase(a) + " ") + String.valueOf(lit(a))) + "% lit, age ") + String.valueOf((a/100000L))) + " days"));
}
}
