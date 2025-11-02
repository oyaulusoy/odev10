package derss14;

public class Ders14Tekrar {
    public static class GenericValue<T> {
        private final T value;

        public GenericValue(T value) {
            this.value = value;
        }

        public void printValue() {
            if (value instanceof String) {
                System.out.println("String değer: " + value);
            } else if (value instanceof Integer) {
                System.out.println("Integer değer: " + value);
            } else {
                System.out.println("Genel değer: " + value);
            }
        }

        public static void main(String[] args) {
            GenericValue<String> stringValue = new GenericValue<>("Merhaba");
            GenericValue<Integer> intValue = new GenericValue<>(42);
            GenericValue<Double> doubleValue = new GenericValue<>(3.14);

            stringValue.printValue();
            intValue.printValue();
            doubleValue.printValue();
        }
    }


}
