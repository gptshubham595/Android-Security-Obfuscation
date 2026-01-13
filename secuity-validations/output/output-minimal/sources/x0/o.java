package x0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class o {
    public static final boolean a(w wVar) {
        return !wVar.j() && wVar.g();
    }

    public static final boolean b(w wVar) {
        return wVar.j() && !wVar.g();
    }

    public static final boolean c(w wVar, long j5) {
        long jF = wVar.f();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jF & 4294967295L));
        int i5 = (int) (j5 >> 32);
        int i6 = (int) (j5 & 4294967295L);
        return (fIntBitsToFloat > ((float) i5)) | (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat2 > ((float) i6));
    }

    private static final long d(w wVar, boolean z4) {
        return (z4 || !wVar.m()) ? o0.f.l(wVar.f(), wVar.i()) : o0.f.f3816b.c();
    }

    public static final boolean e(w wVar) {
        return !o0.f.i(d(wVar, true), o0.f.f3816b.c());
    }
}
