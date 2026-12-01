// Moon Phase Anniversary. Author: Amer Karim
#include <iostream>
#include <string>
#include <vector>

long long dfc(long long y, long long m, long long d) {
  if ((m <= 2)) {
    y = (y - 1);
  }
  long long era = (y/400);
  long long yoe = (y - (era * 400));
  long long mp = 9;
  if ((m > 2)) {
    mp = (m - 3);
  } else {
    mp = (m + 9);
  }
  long long doy = (((((153 * mp) + 2)/5) + d) - 1);
  long long doe = ((((yoe * 365) + (yoe/4)) - (yoe/100)) + doy);
  return (((era * 146097) + doe) - 719468);
}
long long age(long long y, long long m, long long d) {
  long long n = (dfc(y, m, d) - dfc(2000, 1, 6));
  return ((((n * 100000)%2953059) + 2953059)%2953059);
}
std::string phase(long long a) {
  long long q = ((a * 8)/2953059);
  if ((q == 0)) {
    return "New moon";
  }
  if ((q == 1)) {
    return "Waxing crescent";
  }
  if ((q == 2)) {
    return "First quarter";
  }
  if ((q == 3)) {
    return "Waxing gibbous";
  }
  if ((q == 4)) {
    return "Full moon";
  }
  if ((q == 5)) {
    return "Waning gibbous";
  }
  if ((q == 6)) {
    return "Last quarter";
  }
  return "Waning crescent";
}
long long lit(long long a) {
  long long h = 1476530;
  long long d = (a - h);
  if ((d < 0)) {
    d = (0 - d);
  }
  return (100 - ((d * 100)/h));
}
int main() {
  long long a = age(2024, 2, 14);
  std::cout << (((((phase(a) + " ") + std::to_string(lit(a))) + "% lit, age ") + std::to_string((a/100000))) + " days") << "\n";
  a = age(2023, 6, 21);
  std::cout << (((((phase(a) + " ") + std::to_string(lit(a))) + "% lit, age ") + std::to_string((a/100000))) + " days") << "\n";
  return 0;
}
