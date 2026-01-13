package q3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class c {
    private static final int a(int i5, int i6, int i7) {
        return c(c(i5, i7) - c(i6, i7), i7);
    }

    public static final int b(int i5, int i6, int i7) {
        if (i7 > 0) {
            if (i5 < i6) {
                return i6 - a(i6, i5, i7);
            }
        } else {
            if (i7 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i5 > i6) {
                return i6 + a(i5, i6, -i7);
            }
        }
        return i6;
    }

    private static final int c(int i5, int i6) {
        int i7 = i5 % i6;
        return i7 >= 0 ? i7 : i7 + i6;
    }
}
