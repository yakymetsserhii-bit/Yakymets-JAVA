class Recipe {
    public String name;
    public String ingredients;
    public int servingSize;
    public double cost;

    public double costPerPerson() {
        return cost / servingSize;
    }

    public String toString() {
        return "Recipe for " + name + " will require these ingredients:\n" +
                ingredients + "\n" +
                "This dish will serve " + servingSize + " people and cost a total of $ " + cost + " to make";
    }
}