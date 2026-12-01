// Moon Phase Anniversary. Author: Amer Karim
function dfc(y, m, d) {
  if ((m <= 2)) {
    y = (y - 1);
  }
  let era = Math.floor(y/400);
  let yoe = (y - (era * 400));
  let mp = 9;
  if ((m > 2)) {
    mp = (m - 3);
  } else {
    mp = (m + 9);
  }
  let doy = ((Math.floor(((153 * mp) + 2)/5) + d) - 1);
  let doe = ((((yoe * 365) + Math.floor(yoe/4)) - Math.floor(yoe/100)) + doy);
  return (((era * 146097) + doe) - 719468);
}
function age(y, m, d) {
  let n = (dfc(y, m, d) - dfc(2000, 1, 6));
  return ((((n * 100000)%2953059) + 2953059)%2953059);
}
function phase(a) {
  let q = Math.floor((a * 8)/2953059);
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
function lit(a) {
  let h = 1476530;
  let d = (a - h);
  if ((d < 0)) {
    d = (0 - d);
  }
  return (100 - Math.floor((d * 100)/h));
}
function main() {
  let a = age(2024, 2, 14);
  console.log((((((phase(a) + " ") + String(lit(a))) + "% lit, age ") + String(Math.floor(a/100000))) + " days"));
  a = age(2023, 6, 21);
  console.log((((((phase(a) + " ") + String(lit(a))) + "% lit, age ") + String(Math.floor(a/100000))) + " days"));
}
main();
