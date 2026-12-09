public record Patient(int id, String name, int age, String phone) {
    @Override
    public String toString() {
        return "Patient ID: " + id + " | " + name + " | Age: " + age
                + " | Phone: " + phone;
    }
}
