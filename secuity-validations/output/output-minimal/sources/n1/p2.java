package n1;

import x1.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class p2 {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3686a;

        static {
            int[] iArr = new int[y1.s.values().length];
            try {
                iArr[y1.s.f6144m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y1.s.f6145n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3686a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 b(d0 d0Var, c0 c0Var) {
        if (c0Var == null) {
            return null;
        }
        return c.a(d0Var, c0Var);
    }

    public static final o2 c(o2 o2Var, y1.s sVar) {
        return new o2(h2.d(o2Var.y()), a0.c(o2Var.v(), sVar), o2Var.w());
    }

    public static final int d(y1.s sVar, int i5) {
        k.a aVar = x1.k.f6062b;
        if (x1.k.j(i5, aVar.a())) {
            int i6 = a.f3686a[sVar.ordinal()];
            if (i6 == 1) {
                return aVar.b();
            }
            if (i6 == 2) {
                return aVar.c();
            }
            throw new i3.l();
        }
        if (!x1.k.j(i5, aVar.f())) {
            return i5;
        }
        int i7 = a.f3686a[sVar.ordinal()];
        if (i7 == 1) {
            return aVar.d();
        }
        if (i7 == 2) {
            return aVar.e();
        }
        throw new i3.l();
    }
}
