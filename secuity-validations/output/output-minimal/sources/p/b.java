package p;

import x1.s;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    public static final long a(long j5, boolean z4, int i5, float f5) {
        return y1.b.f6116b.b(0, c(j5, z4, i5, f5), 0, y1.b.k(j5));
    }

    public static final int b(boolean z4, int i5, int i6) {
        if (z4 || !s.g(i5, s.f6093a.b())) {
            return y3.g.e(i6, 1);
        }
        return 1;
    }

    public static final int c(long j5, boolean z4, int i5, float f5) {
        int iL = ((z4 || s.g(i5, s.f6093a.b())) && y1.b.h(j5)) ? y1.b.l(j5) : Integer.MAX_VALUE;
        return y1.b.n(j5) == iL ? iL : y3.g.l(o.d.a(f5), y1.b.n(j5), iL);
    }
}
