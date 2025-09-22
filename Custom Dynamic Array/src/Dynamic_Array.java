public class Dynamic_Array {
    private int[] array;
    private int capacity;
    private int size;

    public Dynamic_Array() {
        capacity = 2;
        array = new int[capacity];
        size = 0;
    }

    public void add(int value) {
        if (size == capacity) {
            capacity = capacity * 2;
            int[] new_array = new int[capacity];

            for (int i = 0; i < size; i++) {
                new_array[i] = array[i];
            }
            array = new_array;
        }
        array[size] = value;
        size++;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("INDEX OUT OF RANGE");
        }
        return array[index];
    }

    @Override
    public String toString() {
        String result = "[";
        for (int i = 0; i < size; i++) {
            result += array[i]; 
            if (i < size - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }

}
