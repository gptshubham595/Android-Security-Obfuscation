package e4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class j {
    public static final g a(int i5, a aVar, u3.l lVar) {
        if (i5 == -2) {
            return aVar == a.f1940m ? new e(g.f1985f.a(), lVar) : new r(1, aVar, lVar);
        }
        if (i5 != -1) {
            return i5 != 0 ? i5 != Integer.MAX_VALUE ? aVar == a.f1940m ? new e(i5, lVar) : new r(i5, aVar, lVar) : new e(Integer.MAX_VALUE, lVar) : aVar == a.f1940m ? new e(0, lVar) : new r(1, aVar, lVar);
        }
        if (aVar == a.f1940m) {
            return new r(1, a.f1941n, lVar);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static /* synthetic */ g b(int i5, a aVar, u3.l lVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = 0;
        }
        if ((i6 & 2) != 0) {
            aVar = a.f1940m;
        }
        if ((i6 & 4) != 0) {
            lVar = null;
        }
        return a(i5, aVar, lVar);
    }
}
