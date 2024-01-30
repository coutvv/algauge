package main

import "fmt"

func main() {
//  fmt.Println(romanToInt("VII"))
//  fmt.Println(romanToInt("IV"))
//  fmt.Println(romanToInt("LVIII"))
  fmt.Println(romanToInt("MCMXCIV"))
}

func romanToInt(s string) int {
  var result = 0
  var prevChar = charToInt([]rune(s)[0])
  for pos, char := range s {
	  value := charToInt(char)
	  if pos != 0 && value > prevChar  {
		  result -= 2 * prevChar 
	  }	  
	  result +=value
	  println(result)
	  prevChar = value
  }
  return result
}

func charToInt(char rune) int {
	switch char {
	case 'I':
		return 1
	case 'V':
		return 5
	case 'X':
		return 10
	case 'L':
		return 50
	case 'C':
		return 100
	case 'D':
		return 500
	case 'M':
		return 1000
	default:
		panic("no value for rune" + string(char))
	}
}
