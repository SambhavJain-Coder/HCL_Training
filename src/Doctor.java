public record Doctor(int id, String name, String specialization, double fee) {
    @Override
    public String toString() {
        return "ID: " + id + " | " + name + " | " + specialization
                + " | Fee: Rs." + String.format("%.2f", fee);
    }
}
