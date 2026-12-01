package main

import "fmt"

type Book struct {
	Title  string
	Price  float64
	Copies int
}

func (b Book) TotalValue() float64 {
	return b.Price * float64(b.Copies)
}

func (b *Book) ApplyDiscount(percent float64) {
	b.Price -= b.Price * percent / 100
}

func main() {
	b1 := Book{"Go Programming", 500, 3}
	b2 := Book{"Kotlin Basics", 400, 2}

	fmt.Println("Book 1 Total:", b1.TotalValue())
	fmt.Println("Book 2 Total:", b2.TotalValue())

	b1.ApplyDiscount(10)

	fmt.Println("Discounted Price:", b1.Price)
	fmt.Println("New Total Value:", b1.TotalValue())

	// Pointer receiver modifies the original Book.
}
