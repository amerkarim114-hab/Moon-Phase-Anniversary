// Moon Phase Anniversary. Author: Amer Karim
package main

import (
	"fmt"
	"strconv"
)

func fill(a []int, v int) []int {
	for i := range a {
		a[i] = v
	}
	return a
}

func dfc(y int, m int, d int) int {
  if (m <= 2) {
    y = (y - 1)
  }
  era := (y/400)
  yoe := (y - (era * 400))
  mp := 9
  if (m > 2) {
    mp = (m - 3)
  } else {
    mp = (m + 9)
  }
  doy := (((((153 * mp) + 2)/5) + d) - 1)
  doe := ((((yoe * 365) + (yoe/4)) - (yoe/100)) + doy)
  return (((era * 146097) + doe) - 719468)
}
func age(y int, m int, d int) int {
  n := (dfc(y, m, d) - dfc(2000, 1, 6))
  return ((((n * 100000)%2953059) + 2953059)%2953059)
}
func phase(a int) string {
  q := ((a * 8)/2953059)
  if (q == 0) {
    return "New moon"
  }
  if (q == 1) {
    return "Waxing crescent"
  }
  if (q == 2) {
    return "First quarter"
  }
  if (q == 3) {
    return "Waxing gibbous"
  }
  if (q == 4) {
    return "Full moon"
  }
  if (q == 5) {
    return "Waning gibbous"
  }
  if (q == 6) {
    return "Last quarter"
  }
  return "Waning crescent"
}
func lit(a int) int {
  h := 1476530
  d := (a - h)
  if (d < 0) {
    d = (0 - d)
  }
  return (100 - ((d * 100)/h))
}
func main() {
  a := age(2024, 2, 14)
  fmt.Println((((((phase(a) + " ") + strconv.Itoa(lit(a))) + "% lit, age ") + strconv.Itoa((a/100000))) + " days"))
  a = age(2023, 6, 21)
  fmt.Println((((((phase(a) + " ") + strconv.Itoa(lit(a))) + "% lit, age ") + strconv.Itoa((a/100000))) + " days"))
}

var _ = strconv.Itoa
