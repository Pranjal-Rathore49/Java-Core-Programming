interface Searchable {
    boolean search(String keyword);
}

class Product implements Searchable {
    String name;
    Product(String name) { this.name = name; }
    
    @Override
    public boolean search(String keyword) {
        return name.contains(keyword);
    }
}