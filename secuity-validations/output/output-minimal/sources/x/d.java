package x;

import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final void a(List list, int i5) {
        int size = list.size();
        if (i5 < 0 || i5 >= size) {
            c(i5, size);
        }
    }

    public static final void b(List list, int i5, int i6) {
        if (i5 > i6) {
            f(i5, i6);
        }
        if (i5 < 0) {
            d(i5);
        }
        if (i6 > list.size()) {
            e(i6, list.size());
        }
    }

    private static final void c(int i5, int i6) {
        throw new IndexOutOfBoundsException("Index " + i5 + " is out of bounds. The list has " + i6 + " elements.");
    }

    private static final void d(int i5) {
        throw new IndexOutOfBoundsException("fromIndex (" + i5 + ") is less than 0.");
    }

    private static final void e(int i5, int i6) {
        throw new IndexOutOfBoundsException("toIndex (" + i5 + ") is more than than the list size (" + i6 + ')');
    }

    private static final void f(int i5, int i6) {
        throw new IllegalArgumentException("Indices are out of order. fromIndex (" + i5 + ") is greater than toIndex (" + i6 + ").");
    }
}
