package bitmanupulation;
public class bitmanupulation {
    public static void bitwiseOperators(int a, int b) {
        System.out.println(a & b); // AND
        System.out.println(a | b); // OR
        System.out.println(a ^ b); // XOR
        System.out.println(~a); // One's compliment
        System.out.println(a << b); // left shift
        System.out.println(a >> b); // right shift
    }

    public static void OddOrEven(int n) {
        int bitmas = 1; // this is the number with we perform & operation
        if ((n & bitmas) == 0) {
            System.out.println("EVEN");
        } else {
            System.out.println("ODD");
        }
    }

    public static int Get_ith_Bit(int n, int i) {
        int bitmask = 1 << i;

        if ((n & bitmask) == 0) {
            return 0;
        }
        return 1;
    }

    public static int Set_ith_bit(int n, int i) {
        int bitmask = 1 << i;
        return n | bitmask;
    }

    public static int clear_ith_bit(int n, int i) {
        int bitmask = ~(1 << i);
        return n & bitmask;
    }

    public static int Update_ith_bit(int n, int i, int newBit) {
        if (newBit == 0) {
            return clear_ith_bit(n, newBit);
        } else {
            return Set_ith_bit(n, newBit);
        }
    }

    public static int replaceBit(int n, int k) {
        int bitmask = (1 << k);
        return n | bitmask;

    }

    public static int clear_LastBits(int n, int i) {
        int bitmask = -1 << i; // we can also do (~0<<i)
        return n & bitmask;
    }

    public static int ClearIbits(int n, int i, int j) {
        int a = ((~0) << (j + 1));
        int b = (1 << i) - 1;
        return n & (a | b);
    }

    public static int CountSetBits(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) {
                count++;
                n = n >> 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        bitwiseOperators(5, 2);
        OddOrEven(5);
        int n = 10;
        int i = 3;
        System.out.println(Get_ith_Bit(n, i));
        System.out.println(Set_ith_bit(n, i));
        System.out.println(clear_ith_bit(n, i));
        System.out.println(Update_ith_bit(n, i, 1));
        System.out.println("leetocde " + replaceBit(10, 2));
        System.out.println(clear_LastBits(15, 2));
        System.out.println(ClearIbits(10, 2, 4));
        System.out.println(CountSetBits(15));

    }
}