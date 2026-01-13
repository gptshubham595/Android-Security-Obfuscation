package androidx.compose.ui.platform;

import android.graphics.Rect;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class e extends b {

    /* renamed from: h, reason: collision with root package name */
    private static e f612h;

    /* renamed from: c, reason: collision with root package name */
    private n1.k2 f615c;

    /* renamed from: d, reason: collision with root package name */
    private k1.r f616d;

    /* renamed from: e, reason: collision with root package name */
    private Rect f617e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f610f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    public static final int f611g = 8;

    /* renamed from: i, reason: collision with root package name */
    private static final x1.h f613i = x1.h.f6045n;

    /* renamed from: j, reason: collision with root package name */
    private static final x1.h f614j = x1.h.f6044m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final e a() {
            if (e.f612h == null) {
                e.f612h = new e(null);
            }
            e eVar = e.f612h;
            v3.n.c(eVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
            return eVar;
        }

        private a() {
        }
    }

    public /* synthetic */ e(v3.h hVar) {
        this();
    }

    private final int i(int i5, x1.h hVar) {
        n1.k2 k2Var = this.f615c;
        n1.k2 k2Var2 = null;
        if (k2Var == null) {
            v3.n.o("layoutResult");
            k2Var = null;
        }
        int iT = k2Var.t(i5);
        n1.k2 k2Var3 = this.f615c;
        if (k2Var3 == null) {
            v3.n.o("layoutResult");
            k2Var3 = null;
        }
        if (hVar != k2Var3.w(iT)) {
            n1.k2 k2Var4 = this.f615c;
            if (k2Var4 == null) {
                v3.n.o("layoutResult");
            } else {
                k2Var2 = k2Var4;
            }
            return k2Var2.t(i5);
        }
        n1.k2 k2Var5 = this.f615c;
        if (k2Var5 == null) {
            v3.n.o("layoutResult");
            k2Var5 = null;
        }
        return n1.k2.o(k2Var5, i5, false, 2, null) - 1;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i5) {
        int iQ;
        n1.k2 k2Var = null;
        if (d().length() <= 0 || i5 <= 0) {
            return null;
        }
        try {
            k1.r rVar = this.f616d;
            if (rVar == null) {
                v3.n.o("node");
                rVar = null;
            }
            o0.g gVarK = rVar.k();
            int iRound = Math.round(gVarK.c() - gVarK.h());
            int iH = y3.g.h(d().length(), i5);
            n1.k2 k2Var2 = this.f615c;
            if (k2Var2 == null) {
                v3.n.o("layoutResult");
                k2Var2 = null;
            }
            int iP = k2Var2.p(iH);
            n1.k2 k2Var3 = this.f615c;
            if (k2Var3 == null) {
                v3.n.o("layoutResult");
                k2Var3 = null;
            }
            float fU = k2Var3.u(iP) - iRound;
            if (fU > 0.0f) {
                n1.k2 k2Var4 = this.f615c;
                if (k2Var4 == null) {
                    v3.n.o("layoutResult");
                } else {
                    k2Var = k2Var4;
                }
                iQ = k2Var.q(fU);
            } else {
                iQ = 0;
            }
            if (iH == d().length() && iQ < iP) {
                iQ++;
            }
            return c(i(iQ, f613i), iH);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i5) {
        int iM;
        n1.k2 k2Var = null;
        if (d().length() <= 0 || i5 >= d().length()) {
            return null;
        }
        try {
            k1.r rVar = this.f616d;
            if (rVar == null) {
                v3.n.o("node");
                rVar = null;
            }
            o0.g gVarK = rVar.k();
            int iRound = Math.round(gVarK.c() - gVarK.h());
            int iE = y3.g.e(0, i5);
            n1.k2 k2Var2 = this.f615c;
            if (k2Var2 == null) {
                v3.n.o("layoutResult");
                k2Var2 = null;
            }
            int iP = k2Var2.p(iE);
            n1.k2 k2Var3 = this.f615c;
            if (k2Var3 == null) {
                v3.n.o("layoutResult");
                k2Var3 = null;
            }
            float fU = k2Var3.u(iP) + iRound;
            n1.k2 k2Var4 = this.f615c;
            if (k2Var4 == null) {
                v3.n.o("layoutResult");
                k2Var4 = null;
            }
            n1.k2 k2Var5 = this.f615c;
            if (k2Var5 == null) {
                v3.n.o("layoutResult");
                k2Var5 = null;
            }
            if (fU < k2Var4.u(k2Var5.m() - 1)) {
                n1.k2 k2Var6 = this.f615c;
                if (k2Var6 == null) {
                    v3.n.o("layoutResult");
                } else {
                    k2Var = k2Var6;
                }
                iM = k2Var.q(fU);
            } else {
                n1.k2 k2Var7 = this.f615c;
                if (k2Var7 == null) {
                    v3.n.o("layoutResult");
                } else {
                    k2Var = k2Var7;
                }
                iM = k2Var.m();
            }
            return c(iE, i(iM - 1, f614j) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final void j(String str, n1.k2 k2Var, k1.r rVar) {
        f(str);
        this.f615c = k2Var;
        this.f616d = rVar;
    }

    private e() {
        this.f617e = new Rect();
    }
}
