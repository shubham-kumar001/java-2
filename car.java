class car {
    String name;
    int model;

    car(String name, int model) {
        this.name = name;
        this.model = model;
        System.out.println("name : "+ name);
        System.out.println("model no. : "+ model);
    }

    car(car obj) {
        this.name = obj.name;
        this.model = obj.model;
        System.out.println("Other name : " + name);
        System.out.println("Other model no. : " + model);
    }
    public static void main(String[] args) {
        car obj = new  car("BMW",2033444);
          car copied = new car(obj); 

    }
    
}