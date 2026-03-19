public class Car {




        private String model;
        private String brand;
        private int year;
        private double price;
        private String color;
        private int quantity;


        public Car(String model, String brand, int year, double price, String color, int quantity) {
            this.model = model;
            this.brand = brand;
            this.year = year;
            this.price = price;
            this.color = color;
            this.quantity = quantity;
        }


        public String getModel() { return model; }
        public String getBrand() { return brand; }
        public int getYear() { return year; }
        public double getPrice() { return price; }
        public String getColor() { return color; }
        public int getQuantity() { return quantity; }


        public void setModel(String model) { this.model = model; }
        public void setBrand(String brand) { this.brand = brand; }
        public void setYear(int year) { this.year = year; }
        public void setPrice(double price) { this.price = price; }
        public void setColor(String color) { this.color = color; }
        public void setQuantity(int quantity) { this.quantity = quantity; }


        public void delivery() {
            quantity++;
            System.out.println("Delivery received. New quantity: " + quantity);
        }


        public void sell() {
            if (quantity > 0) {
                quantity--;
                System.out.println("Car sold! New quantity: " + quantity);
            } else {
                System.out.println("Out of stock!");
            }
        }


        @Override
        public String toString() {
            return "Car Info: [Brand=" + brand + ", Model=" + model + ", Year=" + year +
                    ", Price=" + price + ", Color=" + color + ", Quantity=" + quantity + "]";
        }
    }

