package v;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f5514a;

    /* renamed from: b, reason: collision with root package name */
    private static final Object f5515b = new b2("provider");

    /* renamed from: c, reason: collision with root package name */
    private static final Object f5516c = new b2("provider");

    /* renamed from: d, reason: collision with root package name */
    private static final Object f5517d = new b2("compositionLocalMap");

    /* renamed from: e, reason: collision with root package name */
    private static final Object f5518e = new b2("providerValues");

    /* renamed from: f, reason: collision with root package name */
    private static final Object f5519f = new b2("providers");

    /* renamed from: g, reason: collision with root package name */
    private static final Object f5520g = new b2("reference");

    /* renamed from: h, reason: collision with root package name */
    private static final Comparator f5521h = new Comparator() { // from class: v.t
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return v.d((f1) obj, (f1) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final f1 A(List list, int i5, int i6) {
        int iY = y(list, i5);
        if (iY >= list.size()) {
            return null;
        }
        f1 f1Var = (f1) list.get(iY);
        if (f1Var.b() < i6) {
            return f1Var;
        }
        return null;
    }

    public static final boolean B() {
        return f5514a;
    }

    public static final Object C() {
        return f5517d;
    }

    public static final Object D() {
        return f5515b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E(i1 i1Var) {
        return i1Var.d() != null ? new h1(Integer.valueOf(i1Var.a()), i1Var.d()) : Integer.valueOf(i1Var.a());
    }

    public static final Object F() {
        return f5516c;
    }

    public static final Object G() {
        return f5519f;
    }

    public static final Object H() {
        return f5520g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(List list, int i5, w2 w2Var, Object obj) {
        int iZ = z(list, i5);
        if (iZ < 0) {
            int i6 = -(iZ + 1);
            if (!(obj instanceof s0)) {
                obj = null;
            }
            list.add(i6, new f1(w2Var, i5, obj));
            return;
        }
        f1 f1Var = (f1) list.get(iZ);
        if (!(obj instanceof s0)) {
            f1Var.e(null);
            return;
        }
        Object objA = f1Var.a();
        if (objA == null) {
            f1Var.e(obj);
        } else if (objA instanceof i.n0) {
            ((i.n0) objA).h(obj);
        } else {
            f1Var.e(i.z0.c(objA, obj));
        }
    }

    public static final boolean J(t3 t3Var) {
        return t3Var.k() > t3Var.u() + 1;
    }

    public static final boolean K(x3 x3Var) {
        return x3Var.Z() > x3Var.a0() + 1;
    }

    public static final boolean L() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i.m0 M(int i5) {
        return x.b.d(new i.m0(i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N(t3 t3Var, int i5, int i6, int i7) {
        if (i5 != i6) {
            if (i5 == i7 || i6 == i7) {
                return i7;
            }
            if (t3Var.Q(i5) == i6) {
                return i6;
            }
            if (t3Var.Q(i6) != i5) {
                if (t3Var.Q(i5) == t3Var.Q(i6)) {
                    return t3Var.Q(i5);
                }
                int iX = x(t3Var, i5, i7);
                int iX2 = x(t3Var, i6, i7);
                int i8 = iX - iX2;
                for (int i9 = 0; i9 < i8; i9++) {
                    i5 = t3Var.Q(i5);
                }
                int i10 = iX2 - iX;
                for (int i11 = 0; i11 < i10; i11++) {
                    i6 = t3Var.Q(i6);
                }
                while (i5 != i6) {
                    i5 = t3Var.Q(i5);
                    i6 = t3Var.Q(i6);
                }
                return i5;
            }
        }
        return i5;
    }

    public static final void O(x3 x3Var, final l3 l3Var) {
        x3Var.W(x3Var.Z(), new u3.p() { // from class: v.u
            @Override // u3.p
            public final Object f(Object obj, Object obj2) {
                return v.P(l3Var, ((Integer) obj).intValue(), obj2);
            }
        });
        x3Var.J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x P(l3 l3Var, int i5, Object obj) {
        if (obj instanceof h) {
            l3Var.e((h) obj);
        }
        if (obj instanceof n3) {
            l3Var.f((n3) obj);
        }
        if (obj instanceof w2) {
            ((w2) obj).A();
        }
        return i3.x.f2830a;
    }

    private static final void Q(x3 x3Var, int i5, Object obj) {
        Object objH = x3Var.H(i5);
        if (obj == objH) {
            return;
        }
        t("Slot table is out of sync (expected " + obj + ", got " + objH + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f1 R(List list, int i5) {
        int iZ = z(list, i5);
        if (iZ >= 0) {
            return (f1) list.remove(iZ);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(List list, int i5, int i6) {
        int iY = y(list, i5);
        while (iY < list.size() && ((f1) list.get(iY)).b() < i6) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(f1 f1Var, f1 f1Var2) {
        return v3.n.f(f1Var.b(), f1Var2.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(int i5) {
        return i5 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(u3 u3Var, b bVar) {
        ArrayList arrayList = new ArrayList();
        t3 t3VarW = u3Var.w();
        try {
            s(t3VarW, arrayList, u3Var.c(bVar));
            i3.x xVar = i3.x.f2830a;
            return arrayList;
        } finally {
            t3VarW.d();
        }
    }

    private static final void s(t3 t3Var, List list, int i5) {
        if (t3Var.K(i5)) {
            list.add(t3Var.M(i5));
            return;
        }
        int iF = i5 + 1;
        int iF2 = i5 + t3Var.F(i5);
        while (iF < iF2) {
            s(t3Var, list, iF);
            iF += t3Var.F(iF);
        }
    }

    public static final void t(String str) {
        throw new j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void u(String str) {
        throw new j("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void v(final x3 x3Var, final l3 l3Var) {
        x3Var.W(x3Var.Z(), new u3.p() { // from class: v.s
            @Override // u3.p
            public final Object f(Object obj, Object obj2) {
                return v.w(l3Var, x3Var, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i3.x w(l3 l3Var, x3 x3Var, int i5, Object obj) {
        if (obj instanceof h) {
            l3Var.b((h) obj);
        } else if (obj instanceof n3) {
            n3 n3Var = (n3) obj;
            if (!(n3Var.b() instanceof p3)) {
                Q(x3Var, i5, obj);
                l3Var.f(n3Var);
            }
        } else if (obj instanceof w2) {
            Q(x3Var, i5, obj);
            ((w2) obj).A();
        }
        return i3.x.f2830a;
    }

    private static final int x(t3 t3Var, int i5, int i6) {
        int i7 = 0;
        while (i5 > 0 && i5 != i6) {
            i5 = t3Var.Q(i5);
            i7++;
        }
        return i7;
    }

    private static final int y(List list, int i5) {
        int iZ = z(list, i5);
        return iZ < 0 ? -(iZ + 1) : iZ;
    }

    private static final int z(List list, int i5) {
        int size = list.size() - 1;
        int i6 = 0;
        while (i6 <= size) {
            int i7 = (i6 + size) >>> 1;
            int iF = v3.n.f(((f1) list.get(i7)).b(), i5);
            if (iF < 0) {
                i6 = i7 + 1;
            } else {
                if (iF <= 0) {
                    return i7;
                }
                size = i7 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static final void T() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(boolean z4) {
        return z4 ? 1 : 0;
    }

    public static final void U(int i5, int i6, int i7, String str) {
    }
}
