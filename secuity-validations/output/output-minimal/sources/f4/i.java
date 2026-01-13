package f4;

import g4.m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class i {
    public static final c a(c cVar, int i5, e4.a aVar) {
        if (i5 < 0 && i5 != -2 && i5 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i5).toString());
        }
        if (i5 == -1 && aVar != e4.a.f1940m) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i5 == -1) {
            aVar = e4.a.f1941n;
            i5 = 0;
        }
        int i6 = i5;
        e4.a aVar2 = aVar;
        return cVar instanceof g4.m ? m.a.a((g4.m) cVar, null, i6, aVar2, 1, null) : new g4.h(cVar, null, i6, aVar2, 2, null);
    }

    public static /* synthetic */ c b(c cVar, int i5, e4.a aVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = -2;
        }
        if ((i6 & 2) != 0) {
            aVar = e4.a.f1940m;
        }
        return e.b(cVar, i5, aVar);
    }
}
