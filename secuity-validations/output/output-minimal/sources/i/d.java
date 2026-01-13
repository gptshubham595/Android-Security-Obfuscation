package i;

import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final void a(b bVar, int i5) {
        v3.n.e(bVar, "<this>");
        bVar.l(new int[i5]);
        bVar.k(new Object[i5]);
    }

    public static final int b(b bVar, int i5) {
        v3.n.e(bVar, "<this>");
        try {
            return j.a.a(bVar.d(), bVar.i(), i5);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int c(b bVar, Object obj, int i5) {
        v3.n.e(bVar, "<this>");
        int i6 = bVar.i();
        if (i6 == 0) {
            return -1;
        }
        int iB = b(bVar, i5);
        if (iB < 0 || v3.n.a(obj, bVar.c()[iB])) {
            return iB;
        }
        int i7 = iB + 1;
        while (i7 < i6 && bVar.d()[i7] == i5) {
            if (v3.n.a(obj, bVar.c()[i7])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iB - 1; i8 >= 0 && bVar.d()[i8] == i5; i8--) {
            if (v3.n.a(obj, bVar.c()[i8])) {
                return i8;
            }
        }
        return ~i7;
    }

    public static final int d(b bVar) {
        v3.n.e(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
