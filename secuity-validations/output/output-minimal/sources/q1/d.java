package q1;

import q1.r;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d {
    public static final r a(r.a aVar) {
        return aVar.d();
    }

    public static final int b(boolean z4, boolean z5) {
        if (z5 && z4) {
            return 3;
        }
        if (z4) {
            return 1;
        }
        return z5 ? 2 : 0;
    }

    public static final int c(r rVar, int i5) {
        return b(rVar.compareTo(a(r.f4314n)) >= 0, p.f(i5, p.f4304b.a()));
    }
}
