package d1;

import android.view.View;
import androidx.compose.ui.layout.l;
import androidx.compose.ui.platform.b3;
import androidx.compose.ui.platform.k2;
import d1.k1;
import i0.k;
import java.util.Comparator;
import java.util.List;
import y1.m;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class g0 implements v.h, l1, b1.k, k1.m, d1.g, k1.b {

    /* renamed from: c0, reason: collision with root package name */
    public static final d f1644c0 = new d(null);

    /* renamed from: d0, reason: collision with root package name */
    public static final int f1645d0 = 8;

    /* renamed from: e0, reason: collision with root package name */
    private static final f f1646e0 = new c();

    /* renamed from: f0, reason: collision with root package name */
    private static final u3.a f1647f0 = a.f1666n;

    /* renamed from: g0, reason: collision with root package name */
    private static final b3 f1648g0 = new b();

    /* renamed from: h0, reason: collision with root package name */
    private static final Comparator f1649h0 = new Comparator() { // from class: d1.f0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return g0.p((g0) obj, (g0) obj2);
        }
    };
    private k1 A;
    private int B;
    private boolean C;
    private boolean D;
    private k1.k E;
    private boolean F;
    private final x.c G;
    private boolean H;
    private b1.p I;
    private y1.d J;
    private y1.s K;
    private b3 L;
    private v.i0 M;
    private g N;
    private g O;
    private boolean P;
    private final y0 Q;
    private final l0 R;
    private androidx.compose.ui.layout.g S;
    private a1 T;
    private boolean U;
    private i0.k V;
    private i0.k W;
    private u3.l X;
    private u3.l Y;
    private boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    private int f1650a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f1651b0;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f1652m;

    /* renamed from: n, reason: collision with root package name */
    private int f1653n;

    /* renamed from: o, reason: collision with root package name */
    private long f1654o;

    /* renamed from: p, reason: collision with root package name */
    private long f1655p;

    /* renamed from: q, reason: collision with root package name */
    private long f1656q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1657r;

    /* renamed from: s, reason: collision with root package name */
    private int f1658s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1659t;

    /* renamed from: u, reason: collision with root package name */
    private g0 f1660u;

    /* renamed from: v, reason: collision with root package name */
    private int f1661v;

    /* renamed from: w, reason: collision with root package name */
    private final w0 f1662w;

    /* renamed from: x, reason: collision with root package name */
    private x.c f1663x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1664y;

    /* renamed from: z, reason: collision with root package name */
    private g0 f1665z;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f1666n = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final g0 a() {
            return new g0(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements b3 {
        b() {
        }

        @Override // androidx.compose.ui.platform.b3
        public long a() {
            return y1.j.f6128a.a();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c extends f {
        c() {
            super("Undefined intrinsics block and it is required");
        }

        @Override // b1.p
        public /* bridge */ /* synthetic */ b1.q a(androidx.compose.ui.layout.i iVar, List list, long j5) {
            return (b1.q) b(iVar, list, j5);
        }

        public Void b(androidx.compose.ui.layout.i iVar, List list, long j5) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d {
        public /* synthetic */ d(v3.h hVar) {
            this();
        }

        public final u3.a a() {
            return g0.f1647f0;
        }

        public final Comparator b() {
            return g0.f1649h0;
        }

        private d() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class e {

        /* renamed from: m, reason: collision with root package name */
        public static final e f1667m = new e("Measuring", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final e f1668n = new e("LookaheadMeasuring", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final e f1669o = new e("LayingOut", 2);

        /* renamed from: p, reason: collision with root package name */
        public static final e f1670p = new e("LookaheadLayingOut", 3);

        /* renamed from: q, reason: collision with root package name */
        public static final e f1671q = new e("Idle", 4);

        /* renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ e[] f1672r;

        /* renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ p3.a f1673s;

        static {
            e[] eVarArrA = a();
            f1672r = eVarArrA;
            f1673s = p3.b.a(eVarArrA);
        }

        private e(String str, int i5) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{f1667m, f1668n, f1669o, f1670p, f1671q};
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) f1672r.clone();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class f implements b1.p {

        /* renamed from: a, reason: collision with root package name */
        private final String f1674a;

        public f(String str) {
            this.f1674a = str;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class g {

        /* renamed from: m, reason: collision with root package name */
        public static final g f1675m = new g("InMeasureBlock", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final g f1676n = new g("InLayoutBlock", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final g f1677o = new g("NotUsed", 2);

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ g[] f1678p;

        /* renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ p3.a f1679q;

        static {
            g[] gVarArrA = a();
            f1678p = gVarArrA;
            f1679q = p3.b.a(gVarArrA);
        }

        private g(String str, int i5) {
        }

        private static final /* synthetic */ g[] a() {
            return new g[]{f1675m, f1676n, f1677o};
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) f1678p.clone();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class h {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1680a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.f1671q.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f1680a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class i extends v3.o implements u3.a {
        i() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            g0.this.c0().C();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class j extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ v3.z f1683o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(v3.z zVar) {
            super(0);
            this.f1683o = zVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [i0.k$c] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4, types: [i0.k$c] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3, types: [x.c] */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6, types: [x.c] */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v9 */
        public final void c() {
            y0 y0VarR0 = g0.this.r0();
            int iA = c1.a(8);
            v3.z zVar = this.f1683o;
            if ((y0VarR0.i() & iA) != 0) {
                for (k.c cVarO = y0VarR0.o(); cVarO != null; cVarO = cVarO.Z0()) {
                    if ((cVarO.X0() & iA) != 0) {
                        l lVarH = cVarO;
                        ?? cVar = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof u1) {
                                u1 u1Var = (u1) lVarH;
                                if (u1Var.C0()) {
                                    k1.k kVar = new k1.k();
                                    zVar.f5627m = kVar;
                                    kVar.r(true);
                                }
                                if (u1Var.E0()) {
                                    ((k1.k) zVar.f5627m).s(true);
                                }
                                u1Var.q0((k1.b0) zVar.f5627m);
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar = cVar;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar = cVar;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar == 0) {
                                                cVar = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar = cVar;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = k.h(cVar);
                        }
                    }
                }
            }
        }
    }

    public g0(boolean z4, int i5) {
        this.f1652m = z4;
        this.f1653n = i5;
        m.a aVar = y1.m.f6131b;
        this.f1654o = aVar.a();
        this.f1655p = y1.q.f6141b.a();
        this.f1656q = aVar.a();
        this.f1657r = true;
        this.f1662w = new w0(new x.c(new g0[16], 0), new i());
        this.G = new x.c(new g0[16], 0);
        this.H = true;
        this.I = f1646e0;
        this.J = k0.f1696a;
        this.K = y1.s.f6144m;
        this.L = f1648g0;
        this.M = v.i0.f5313k.a();
        g gVar = g.f1677o;
        this.N = gVar;
        this.O = gVar;
        this.Q = new y0(this);
        this.R = new l0(this);
        this.U = true;
        this.V = i0.k.f2749a;
    }

    private final k1.k A() {
        this.F = true;
        v3.z zVar = new v3.z();
        zVar.f5627m = new k1.k();
        k0.b(this).getSnapshotObserver().i(this, new j(zVar));
        this.F = false;
        return (k1.k) zVar.f5627m;
    }

    private final h0.f A0() {
        return (h0.f) P().b(h0.j.c());
    }

    private final void C() {
        this.O = this.N;
        this.N = g.f1677o;
        x.c cVarF0 = F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.N == g.f1676n) {
                g0Var.C();
            }
        }
    }

    private final String D(int i5) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < i5; i6++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        x.c cVarF0 = F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i7 = 0; i7 < iK; i7++) {
            sb.append(((g0) objArr[i7]).D(i5 + 1));
        }
        String string = sb.toString();
        if (i5 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        v3.n.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final float D0() {
        return k0().m1();
    }

    static /* synthetic */ String E(g0 g0Var, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = 0;
        }
        return g0Var.D(i5);
    }

    private final void G1(g0 g0Var) {
        if (v3.n.a(g0Var, this.f1660u)) {
            return;
        }
        this.f1660u = g0Var;
        if (g0Var != null) {
            this.R.a();
            a1 a1VarH2 = X().h2();
            for (a1 a1VarT0 = t0(); !v3.n.a(a1VarT0, a1VarH2) && a1VarT0 != null; a1VarT0 = a1VarT0.h2()) {
                a1VarT0.Q1();
            }
        } else {
            this.R.I();
        }
        N0();
    }

    public static /* synthetic */ void H0(g0 g0Var, long j5, u uVar, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i5 = x0.f0.f5905a.e();
        }
        int i7 = i5;
        if ((i6 & 8) != 0) {
            z4 = true;
        }
        g0Var.G0(j5, uVar, i7, z4);
    }

    private final String I(g0 g0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append("Cannot insert ");
        sb.append(g0Var);
        sb.append(" because it already has a parent or an owner. This tree: ");
        sb.append(E(this, 0, 1, null));
        sb.append(" Other tree: ");
        g0 g0Var2 = g0Var.f1665z;
        sb.append(g0Var2 != null ? E(g0Var2, 0, 1, null) : null);
        return sb.toString();
    }

    public static /* synthetic */ void J0(g0 g0Var, long j5, u uVar, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i5 = x0.f0.f5905a.d();
        }
        int i7 = i5;
        if ((i6 & 8) != 0) {
            z4 = true;
        }
        g0Var.I0(j5, uVar, i7, z4);
    }

    private final void O0() {
        long j5 = this.f1654o;
        m.a aVar = y1.m.f6131b;
        if (y1.m.f(j5, aVar.a())) {
            return;
        }
        this.f1654o = aVar.a();
        x.c cVarF0 = F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((g0) objArr[i5]).O0();
        }
    }

    private final void S0() {
        g0 g0Var;
        if (this.f1661v > 0) {
            this.f1664y = true;
        }
        if (!this.f1652m || (g0Var = this.f1665z) == null) {
            return;
        }
        g0Var.S0();
    }

    public static /* synthetic */ boolean X0(g0 g0Var, y1.b bVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bVar = g0Var.R.k();
        }
        return g0Var.W0(bVar);
    }

    private final void e1(g0 g0Var) {
        if (g0Var.R.c() > 0) {
            this.R.L(r0.c() - 1);
        }
        if (this.A != null) {
            g0Var.F();
        }
        g0Var.f1665z = null;
        if (g0Var.f1650a0 > 0) {
            D1(this.f1650a0 - 1);
        }
        g0Var.t0().P2(null);
        if (g0Var.f1652m) {
            this.f1661v--;
            x.c cVarC = g0Var.f1662w.c();
            Object[] objArr = cVarC.f5856m;
            int iK = cVarC.k();
            for (int i5 = 0; i5 < iK; i5++) {
                ((g0) objArr[i5]).t0().P2(null);
            }
        }
        S0();
        i1();
    }

    private final void g1() {
        N0();
        g0 g0VarX0 = x0();
        if (g0VarX0 != null) {
            g0VarX0.L0();
        }
        M0();
    }

    private final void k1() {
        if (this.f1664y) {
            this.f1664y = false;
            x.c cVar = this.f1663x;
            if (cVar == null) {
                cVar = new x.c(new g0[16], 0);
                this.f1663x = cVar;
            }
            cVar.h();
            x.c cVarC = this.f1662w.c();
            Object[] objArr = cVarC.f5856m;
            int iK = cVarC.k();
            for (int i5 = 0; i5 < iK; i5++) {
                g0 g0Var = (g0) objArr[i5];
                if (g0Var.f1652m) {
                    cVar.e(cVar.k(), g0Var.F0());
                } else {
                    cVar.b(g0Var);
                }
            }
            this.R.C();
        }
    }

    public static /* synthetic */ boolean m1(g0 g0Var, y1.b bVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bVar = g0Var.R.j();
        }
        return g0Var.l1(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(g0 g0Var, g0 g0Var2) {
        return g0Var.D0() == g0Var2.D0() ? v3.n.f(g0Var.y0(), g0Var2.y0()) : Float.compare(g0Var.D0(), g0Var2.D0());
    }

    public static /* synthetic */ void r1(g0 g0Var, boolean z4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        g0Var.q1(z4);
    }

    public static /* synthetic */ void t1(g0 g0Var, boolean z4, boolean z5, boolean z6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        if ((i5 & 2) != 0) {
            z5 = true;
        }
        if ((i5 & 4) != 0) {
            z6 = true;
        }
        g0Var.s1(z4, z5, z6);
    }

    private final void u(i0.k kVar) {
        boolean zP = this.Q.p(c1.a(16));
        boolean zP2 = this.Q.p(c1.a(1024));
        this.V = kVar;
        this.Q.E(kVar);
        boolean zP3 = this.Q.p(c1.a(16));
        boolean zP4 = this.Q.p(c1.a(1024));
        this.R.Z();
        if (this.f1660u == null && this.Q.p(c1.a(512))) {
            G1(this);
        }
        if (zP == zP3 && zP2 == zP4) {
            return;
        }
        k0.b(this).getRectManager().q(this, zP4, zP3);
    }

    public static /* synthetic */ void v1(g0 g0Var, boolean z4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        g0Var.u1(z4);
    }

    public static /* synthetic */ void x1(g0 g0Var, boolean z4, boolean z5, boolean z6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = false;
        }
        if ((i5 & 2) != 0) {
            z5 = true;
        }
        if ((i5 & 4) != 0) {
            z6 = true;
        }
        g0Var.w1(z4, z5, z6);
    }

    private final void z1() {
        this.Q.x();
    }

    public final void A1() {
        x.c cVarF0 = F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            g gVar = g0Var.O;
            g0Var.N = gVar;
            if (gVar != g.f1677o) {
                g0Var.A1();
            }
        }
    }

    public final void B() {
        this.O = this.N;
        this.N = g.f1677o;
        x.c cVarF0 = F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g0 g0Var = (g0) objArr[i5];
            if (g0Var.N != g.f1677o) {
                g0Var.B();
            }
        }
    }

    public b3 B0() {
        return this.L;
    }

    public final Void B1(Throwable th) throws Throwable {
        h0.f fVarA0 = A0();
        if (fVarA0 == null) {
            throw th;
        }
        fVarA0.d(th, this);
        throw th;
    }

    public int C0() {
        return this.R.A();
    }

    public final void C1(boolean z4) {
        this.P = z4;
    }

    public final void D1(int i5) {
        g0 g0VarX0;
        g0 g0VarX02;
        int i6 = this.f1650a0;
        if (i6 != i5) {
            if (i5 > 0 && i6 == 0 && (g0VarX02 = x0()) != null) {
                g0VarX02.D1(g0VarX02.f1650a0 + 1);
            }
            if (i5 == 0 && this.f1650a0 > 0 && (g0VarX0 = x0()) != null) {
                g0VarX0.D1(g0VarX0.f1650a0 - 1);
            }
            this.f1650a0 = i5;
        }
    }

    public final x.c E0() {
        if (this.H) {
            this.G.h();
            x.c cVar = this.G;
            cVar.e(cVar.k(), F0());
            this.G.v(f1649h0);
            this.H = false;
        }
        return this.G;
    }

    public final void E1(boolean z4) {
        this.U = z4;
    }

    public final void F() {
        k1 k1Var = this.A;
        if (k1Var == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Cannot detach node that is already detached!  Tree: ");
            g0 g0VarX0 = x0();
            sb.append(g0VarX0 != null ? E(g0VarX0, 0, 1, null) : null);
            a1.a.c(sb.toString());
            throw new i3.f();
        }
        g0 g0VarX02 = x0();
        if (g0VarX02 != null) {
            g0VarX02.L0();
            g0VarX02.N0();
            t0 t0VarK0 = k0();
            g gVar = g.f1677o;
            t0VarK0.G1(gVar);
            r0 r0VarH0 = h0();
            if (r0VarH0 != null) {
                r0VarH0.E1(gVar);
            }
        }
        this.R.K();
        a1 a1VarH2 = X().h2();
        for (a1 a1VarT0 = t0(); !v3.n.a(a1VarT0, a1VarH2) && a1VarT0 != null; a1VarT0 = a1VarT0.h2()) {
            a1VarT0.y2();
        }
        u3.l lVar = this.Y;
        if (lVar != null) {
            lVar.i(k1Var);
        }
        if (!i0.g.f2730c && this.Q.p(c1.a(8))) {
            R0();
        }
        this.Q.z();
        this.C = true;
        x.c cVarC = this.f1662w.c();
        Object[] objArr = cVarC.f5856m;
        int iK = cVarC.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((g0) objArr[i5]).F();
        }
        i3.x xVar = i3.x.f2830a;
        this.C = false;
        this.Q.t();
        k1Var.p(this);
        this.A = null;
        this.f1654o = y1.m.f6131b.a();
        G1(null);
        this.B = 0;
        k0().x1();
        r0 r0VarH02 = h0();
        if (r0VarH02 != null) {
            r0VarH02.t1();
        }
        if (i0.g.f2730c && this.Q.p(c1.a(8))) {
            k1.k kVar = this.E;
            this.E = null;
            this.D = false;
            k1Var.getSemanticsOwner().e(this, kVar);
            k1Var.t();
        }
    }

    public final x.c F0() {
        O1();
        if (this.f1661v == 0) {
            return this.f1662w.c();
        }
        x.c cVar = this.f1663x;
        v3.n.b(cVar);
        return cVar;
    }

    public final void F1(long j5) {
        this.f1655p = j5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void G() {
        if (e0() != e.f1671q || d0() || l0() || x() || !v()) {
            return;
        }
        y0 y0Var = this.Q;
        int iA = c1.a(256);
        if ((y0Var.i() & iA) != 0) {
            for (k.c cVarK = y0Var.k(); cVarK != null; cVarK = cVarK.T0()) {
                if ((cVarK.X0() & iA) != 0) {
                    l lVarH = cVarK;
                    ?? cVar = 0;
                    while (lVarH != 0) {
                        if (lVarH instanceof t) {
                            t tVar = (t) lVarH;
                            tVar.N0(k.i(tVar, c1.a(256)));
                        } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                            k.c cVarX1 = lVarH.x1();
                            int i5 = 0;
                            lVarH = lVarH;
                            cVar = cVar;
                            while (cVarX1 != null) {
                                if ((cVarX1.X0() & iA) != 0) {
                                    i5++;
                                    cVar = cVar;
                                    if (i5 == 1) {
                                        lVarH = cVarX1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new x.c(new k.c[16], 0);
                                        }
                                        if (lVarH != 0) {
                                            cVar.b(lVarH);
                                            lVarH = 0;
                                        }
                                        cVar.b(cVarX1);
                                    }
                                }
                                cVarX1 = cVarX1.T0();
                                lVarH = lVarH;
                                cVar = cVar;
                            }
                            if (i5 == 1) {
                            }
                        }
                        lVarH = k.h(cVar);
                    }
                }
                if ((cVarK.S0() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final void G0(long j5, u uVar, int i5, boolean z4) {
        t0().p2(a1.f1571a0.a(), a1.T1(t0(), j5, false, 2, null), uVar, i5, z4);
    }

    public final void H(p0.q0 q0Var, s0.c cVar) throws Throwable {
        try {
            t0().N1(q0Var, cVar);
            i3.x xVar = i3.x.f2830a;
        } catch (Throwable th) {
            B1(th);
            throw new i3.f();
        }
    }

    public final void H1(boolean z4) {
        this.Z = z4;
    }

    public final void I0(long j5, u uVar, int i5, boolean z4) {
        t0().p2(a1.f1571a0.b(), a1.T1(t0(), j5, false, 2, null), uVar, x0.f0.f5905a.d(), z4);
    }

    public final void I1(long j5) {
        this.f1654o = j5;
    }

    public final boolean J() {
        d1.b bVarO;
        d1.a aVarZ;
        l0 l0Var = this.R;
        return l0Var.b().z().k() || !((bVarO = l0Var.o()) == null || (aVarZ = bVarO.z()) == null || !aVarZ.k());
    }

    public final void J1(long j5) {
        this.f1656q = j5;
    }

    public final boolean K() {
        return this.W != null;
    }

    public final void K0(int i5, g0 g0Var) {
        if (!(g0Var.f1665z == null || g0Var.A == null)) {
            a1.a.b(I(g0Var));
        }
        g0Var.f1665z = this;
        this.f1662w.a(i5, g0Var);
        i1();
        if (g0Var.f1652m) {
            this.f1661v++;
        }
        S0();
        k1 k1Var = this.A;
        if (k1Var != null) {
            g0Var.z(k1Var);
        }
        if (g0Var.R.c() > 0) {
            l0 l0Var = this.R;
            l0Var.L(l0Var.c() + 1);
        }
        if (g0Var.f1650a0 > 0) {
            D1(this.f1650a0 + 1);
        }
    }

    public final void K1(boolean z4) {
        this.f1657r = z4;
    }

    public final boolean L() {
        return this.P;
    }

    public final void L0() {
        a1 a1VarY = Y();
        if (a1VarY != null) {
            a1VarY.r2();
            return;
        }
        g0 g0VarX0 = x0();
        if (g0VarX0 != null) {
            g0VarX0.L0();
        }
    }

    public void L1(int i5) {
        this.f1653n = i5;
    }

    public final List M() {
        r0 r0VarH0 = h0();
        v3.n.b(r0VarH0);
        return r0VarH0.Y0();
    }

    public final void M0() {
        a1 a1VarT0 = t0();
        a1 a1VarX = X();
        while (a1VarT0 != a1VarX) {
            v3.n.c(a1VarT0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            c0 c0Var = (c0) a1VarT0;
            j1 j1VarA2 = c0Var.a2();
            if (j1VarA2 != null) {
                j1VarA2.invalidate();
            }
            a1VarT0 = c0Var.h2();
        }
        j1 j1VarA22 = X().a2();
        if (j1VarA22 != null) {
            j1VarA22.invalidate();
        }
    }

    public final void M1(boolean z4) {
        this.D = z4;
    }

    public final List N() {
        return k0().a1();
    }

    public final void N0() {
        if (this.f1652m) {
            g0 g0VarX0 = x0();
            if (g0VarX0 != null) {
                g0VarX0.N0();
                return;
            }
            return;
        }
        if (this.f1660u != null) {
            t1(this, false, false, false, 7, null);
        } else {
            x1(this, false, false, false, 7, null);
        }
    }

    public final void N1(androidx.compose.ui.layout.g gVar) {
        this.S = gVar;
    }

    public final List O() {
        return F0().g();
    }

    public final void O1() {
        if (this.f1661v > 0) {
            k1();
        }
    }

    public v.i0 P() {
        return this.M;
    }

    public final void P0() {
        if (this.f1650a0 == 0 || d0() || l0() || this.Z) {
            return;
        }
        k0.b(this).B(this);
    }

    public y1.d Q() {
        return this.J;
    }

    public final void Q0() {
        this.R.B();
    }

    public final int R() {
        return this.B;
    }

    public final void R0() {
        if (this.F) {
            return;
        }
        if (!i0.g.f2730c) {
            this.E = null;
            k0.b(this).t();
        } else {
            if (this.Q.r() || K()) {
                this.D = true;
                return;
            }
            k1.k kVar = this.E;
            this.E = A();
            this.D = false;
            k1 k1VarB = k0.b(this);
            k1VarB.getSemanticsOwner().e(this, kVar);
            k1VarB.t();
        }
    }

    public final List S() {
        return this.f1662w.c().g();
    }

    @Override // d1.l1
    public boolean T() {
        return w();
    }

    public final boolean T0() {
        return k0().p1();
    }

    public final int U() {
        return this.f1650a0;
    }

    public final Boolean U0() {
        r0 r0VarH0 = h0();
        if (r0VarH0 != null) {
            return Boolean.valueOf(r0VarH0.v());
        }
        return null;
    }

    public final boolean V() {
        long jZ1 = X().Z1();
        return y1.b.j(jZ1) && y1.b.i(jZ1);
    }

    public final boolean V0() {
        return this.f1659t;
    }

    public int W() {
        return this.R.i();
    }

    public final boolean W0(y1.b bVar) {
        if (bVar == null || this.f1660u == null) {
            return false;
        }
        r0 r0VarH0 = h0();
        v3.n.b(r0VarH0);
        return r0VarH0.x1(bVar.q());
    }

    public final a1 X() {
        return this.Q.l();
    }

    public final a1 Y() {
        if (this.U) {
            a1 a1VarX = X();
            a1 a1VarI2 = t0().i2();
            this.T = null;
            while (true) {
                if (v3.n.a(a1VarX, a1VarI2)) {
                    break;
                }
                if ((a1VarX != null ? a1VarX.a2() : null) != null) {
                    this.T = a1VarX;
                    break;
                }
                a1VarX = a1VarX != null ? a1VarX.i2() : null;
            }
        }
        a1 a1Var = this.T;
        if (a1Var == null || a1Var.a2() != null) {
            return a1Var;
        }
        a1.a.c("layer was not set");
        throw new i3.f();
    }

    public final void Y0() {
        if (this.N == g.f1677o) {
            C();
        }
        r0 r0VarH0 = h0();
        v3.n.b(r0VarH0);
        r0VarH0.y1();
    }

    public View Z() {
        return null;
    }

    public final void Z0() {
        this.R.D();
    }

    @Override // d1.g
    public void a(y1.s sVar) {
        if (this.K != sVar) {
            this.K = sVar;
            g1();
            for (k.c cVarK = this.Q.k(); cVarK != null; cVarK = cVarK.T0()) {
                cVarK.L0();
            }
        }
    }

    public final g a0() {
        return this.N;
    }

    public final void a1() {
        this.R.E();
    }

    @Override // d1.g
    public void b(y1.d dVar) {
        if (v3.n.a(this.J, dVar)) {
            return;
        }
        this.J = dVar;
        g1();
        for (k.c cVarK = this.Q.k(); cVarK != null; cVarK = cVarK.T0()) {
            cVarK.z();
        }
    }

    public final long b0() {
        return this.f1655p;
    }

    public final void b1() {
        this.R.F();
    }

    @Override // k1.m
    public k1.k c() {
        if (!w() || x() || !this.Q.p(c1.a(8))) {
            return null;
        }
        if (!i0.g.f2730c && this.E == null) {
            this.E = A();
        }
        return this.E;
    }

    public final l0 c0() {
        return this.R;
    }

    public final void c1() {
        this.R.G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // d1.k1.b
    public void d() {
        a1 a1VarX = X();
        int iA = c1.a(128);
        boolean zI = d1.i(iA);
        k.c cVarG2 = a1VarX.g2();
        if (!zI && (cVarG2 = cVarG2.Z0()) == null) {
            return;
        }
        for (k.c cVarM2 = a1VarX.m2(zI); cVarM2 != null && (cVarM2.S0() & iA) != 0; cVarM2 = cVarM2.T0()) {
            if ((cVarM2.X0() & iA) != 0) {
                l lVarH = cVarM2;
                ?? cVar = 0;
                while (lVarH != 0) {
                    if (lVarH instanceof a0) {
                        ((a0) lVarH).b0(X());
                    } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                        k.c cVarX1 = lVarH.x1();
                        int i5 = 0;
                        lVarH = lVarH;
                        cVar = cVar;
                        while (cVarX1 != null) {
                            if ((cVarX1.X0() & iA) != 0) {
                                i5++;
                                cVar = cVar;
                                if (i5 == 1) {
                                    lVarH = cVarX1;
                                } else {
                                    if (cVar == 0) {
                                        cVar = new x.c(new k.c[16], 0);
                                    }
                                    if (lVarH != 0) {
                                        cVar.b(lVarH);
                                        lVarH = 0;
                                    }
                                    cVar.b(cVarX1);
                                }
                            }
                            cVarX1 = cVarX1.T0();
                            lVarH = lVarH;
                            cVar = cVar;
                        }
                        if (i5 == 1) {
                        }
                    }
                    lVarH = k.h(cVar);
                }
            }
            if (cVarM2 == cVarG2) {
                return;
            }
        }
    }

    public final boolean d0() {
        return this.R.m();
    }

    public final void d1(int i5, int i6, int i7) {
        if (i5 == i6) {
            return;
        }
        for (int i8 = 0; i8 < i7; i8++) {
            this.f1662w.a(i5 > i6 ? i6 + i8 : (i6 + i7) - 2, (g0) this.f1662w.d(i5 > i6 ? i5 + i8 : i5));
        }
        i1();
        S0();
        N0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // d1.g
    public void e(b3 b3Var) {
        if (v3.n.a(this.L, b3Var)) {
            return;
        }
        this.L = b3Var;
        y0 y0Var = this.Q;
        int iA = c1.a(16);
        if ((y0Var.i() & iA) != 0) {
            for (k.c cVarK = y0Var.k(); cVarK != null; cVarK = cVarK.T0()) {
                if ((cVarK.X0() & iA) != 0) {
                    l lVarH = cVarK;
                    ?? cVar = 0;
                    while (lVarH != 0) {
                        if (lVarH instanceof q1) {
                            ((q1) lVarH).w0();
                        } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                            k.c cVarX1 = lVarH.x1();
                            int i5 = 0;
                            lVarH = lVarH;
                            cVar = cVar;
                            while (cVarX1 != null) {
                                if ((cVarX1.X0() & iA) != 0) {
                                    i5++;
                                    cVar = cVar;
                                    if (i5 == 1) {
                                        lVarH = cVarX1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new x.c(new k.c[16], 0);
                                        }
                                        if (lVarH != 0) {
                                            cVar.b(lVarH);
                                            lVarH = 0;
                                        }
                                        cVar.b(cVarX1);
                                    }
                                }
                                cVarX1 = cVarX1.T0();
                                lVarH = lVarH;
                                cVar = cVar;
                            }
                            if (i5 == 1) {
                            }
                        }
                        lVarH = k.h(cVar);
                    }
                }
                if ((cVarK.S0() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final e e0() {
        return this.R.n();
    }

    @Override // d1.g
    public void f(i0.k kVar) {
        if (!(!this.f1652m || p0() == i0.k.f2749a)) {
            a1.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (x()) {
            a1.a.a("modifier is updated when deactivated");
        }
        if (!w()) {
            this.W = kVar;
            return;
        }
        u(kVar);
        if (this.D) {
            R0();
        }
    }

    public final boolean f0() {
        return this.R.r();
    }

    public final void f1() {
        this.f1657r = true;
        x.c cVarF0 = F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            ((g0) objArr[i5]).O0();
        }
    }

    @Override // d1.g
    public void g(int i5) {
        this.f1658s = i5;
    }

    public final boolean g0() {
        return this.R.t();
    }

    @Override // b1.k
    public y1.s getLayoutDirection() {
        return this.K;
    }

    @Override // k1.m
    public boolean h() {
        return t0().u2();
    }

    public final r0 h0() {
        return this.R.u();
    }

    public void h1() {
        if (!w()) {
            a1.a.a("onReuse is only expected on attached node");
        }
        androidx.compose.ui.layout.g gVar = this.S;
        if (gVar != null) {
            gVar.H();
        }
        this.F = false;
        if (x()) {
            this.f1651b0 = false;
            if (!i0.g.f2730c) {
                R0();
            }
        } else {
            z1();
        }
        int iY = y();
        L1(k1.q.a());
        k1 k1Var = this.A;
        if (k1Var != null) {
            k1Var.v(this, iY);
        }
        this.Q.s();
        this.Q.y();
        if (i0.g.f2730c && this.Q.p(c1.a(8))) {
            R0();
        }
        y1(this);
        k1 k1Var2 = this.A;
        if (k1Var2 != null) {
            k1Var2.x(this, iY);
        }
    }

    @Override // v.h
    public void i() {
        androidx.compose.ui.layout.g gVar = this.S;
        if (gVar != null) {
            gVar.i();
        }
        a1 a1VarH2 = X().h2();
        for (a1 a1VarT0 = t0(); !v3.n.a(a1VarT0, a1VarH2) && a1VarT0 != null; a1VarT0 = a1VarT0.h2()) {
            a1VarT0.C2();
        }
    }

    public final g0 i0() {
        return this.f1660u;
    }

    public final void i1() {
        if (!this.f1652m) {
            this.H = true;
            return;
        }
        g0 g0VarX0 = x0();
        if (g0VarX0 != null) {
            g0VarX0.i1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // d1.g
    public void j(v.i0 i0Var) {
        this.M = i0Var;
        b((y1.d) i0Var.b(androidx.compose.ui.platform.p1.c()));
        a((y1.s) i0Var.b(androidx.compose.ui.platform.p1.g()));
        e((b3) i0Var.b(androidx.compose.ui.platform.p1.j()));
        y0 y0Var = this.Q;
        int iA = c1.a(32768);
        if ((y0Var.i() & iA) != 0) {
            for (k.c cVarK = y0Var.k(); cVarK != null; cVarK = cVarK.T0()) {
                if ((cVarK.X0() & iA) != 0) {
                    l lVarH = cVarK;
                    ?? cVar = 0;
                    while (lVarH != 0) {
                        if (lVarH instanceof d1.h) {
                            k.c cVarX = ((d1.h) lVarH).X();
                            if (cVarX.c1()) {
                                d1.e(cVarX);
                            } else {
                                cVarX.t1(true);
                            }
                        } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof l)) {
                            k.c cVarX1 = lVarH.x1();
                            int i5 = 0;
                            lVarH = lVarH;
                            cVar = cVar;
                            while (cVarX1 != null) {
                                if ((cVarX1.X0() & iA) != 0) {
                                    i5++;
                                    cVar = cVar;
                                    if (i5 == 1) {
                                        lVarH = cVarX1;
                                    } else {
                                        if (cVar == 0) {
                                            cVar = new x.c(new k.c[16], 0);
                                        }
                                        if (lVarH != 0) {
                                            cVar.b(lVarH);
                                            lVarH = 0;
                                        }
                                        cVar.b(cVarX1);
                                    }
                                }
                                cVarX1 = cVarX1.T0();
                                lVarH = lVarH;
                                cVar = cVar;
                            }
                            if (i5 == 1) {
                            }
                        }
                        lVarH = k.h(cVar);
                    }
                }
                if ((cVarK.S0() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final i0 j0() {
        return k0.b(this).getSharedDrawScope();
    }

    public final void j1(int i5, int i6) {
        l.a placementScope;
        a1 a1VarX;
        if (this.N == g.f1677o) {
            C();
        }
        g0 g0VarX0 = x0();
        if (g0VarX0 == null || (a1VarX = g0VarX0.X()) == null || (placementScope = a1VarX.h1()) == null) {
            placementScope = k0.b(this).getPlacementScope();
        }
        l.a.T(placementScope, k0(), i5, i6, 0.0f, 4, null);
    }

    @Override // k1.m
    public k1.m k() {
        return x0();
    }

    public final t0 k0() {
        return this.R.v();
    }

    @Override // v.h
    public void l() {
        androidx.compose.ui.layout.g gVar = this.S;
        if (gVar != null) {
            gVar.l();
        }
        this.f1651b0 = true;
        z1();
        if (w()) {
            if (i0.g.f2730c) {
                this.E = null;
                this.D = false;
            } else {
                R0();
            }
        }
        k1 k1Var = this.A;
        if (k1Var != null) {
            k1Var.G(this);
        }
    }

    public final boolean l0() {
        return this.R.w();
    }

    public final boolean l1(y1.b bVar) {
        if (bVar == null) {
            return false;
        }
        if (this.N == g.f1677o) {
            B();
        }
        return k0().C1(bVar.q());
    }

    @Override // d1.g
    public void m(b1.p pVar) {
        if (v3.n.a(this.I, pVar)) {
            return;
        }
        this.I = pVar;
        N0();
    }

    public b1.p m0() {
        return this.I;
    }

    @Override // k1.m
    public List n() {
        return O();
    }

    public final g n0() {
        return k0().i1();
    }

    public final void n1() {
        int iK = this.f1662w.c().k();
        while (true) {
            iK--;
            if (-1 >= iK) {
                this.f1662w.b();
                return;
            }
            e1((g0) this.f1662w.c().f5856m[iK]);
        }
    }

    public final g o0() {
        g gVarH1;
        r0 r0VarH0 = h0();
        return (r0VarH0 == null || (gVarH1 = r0VarH0.h1()) == null) ? g.f1677o : gVarH1;
    }

    public final void o1(int i5, int i6) {
        if (!(i6 >= 0)) {
            a1.a.a("count (" + i6 + ") must be greater than 0");
        }
        int i7 = (i6 + i5) - 1;
        if (i5 > i7) {
            return;
        }
        while (true) {
            e1((g0) this.f1662w.c().f5856m[i7]);
            if (i7 == i5) {
                return;
            } else {
                i7--;
            }
        }
    }

    public i0.k p0() {
        return this.V;
    }

    public final void p1() {
        if (this.N == g.f1677o) {
            C();
        }
        k0().D1();
    }

    public final boolean q0() {
        return this.Z;
    }

    public final void q1(boolean z4) {
        k1 k1Var;
        if (this.f1652m || (k1Var = this.A) == null) {
            return;
        }
        k1Var.A(this, true, z4);
    }

    public final y0 r0() {
        return this.Q;
    }

    @Override // b1.k
    public b1.i s() {
        return X();
    }

    public final long s0() {
        return this.f1654o;
    }

    public final void s1(boolean z4, boolean z5, boolean z6) {
        if (!(this.f1660u != null)) {
            a1.a.b("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        k1 k1Var = this.A;
        if (k1Var == null || this.C || this.f1652m) {
            return;
        }
        k1Var.k(this, true, z4, z5);
        if (z6) {
            r0 r0VarH0 = h0();
            v3.n.b(r0VarH0);
            r0VarH0.l1(z4);
        }
    }

    public final a1 t0() {
        return this.Q.n();
    }

    public String toString() {
        return k2.a(this, null) + " children: " + O().size() + " measurePolicy: " + m0() + " deactivated: " + x();
    }

    public final long u0() {
        return this.f1656q;
    }

    public final void u1(boolean z4) {
        k1 k1Var;
        if (this.f1652m || (k1Var = this.A) == null) {
            return;
        }
        k1.F(k1Var, this, false, z4, 2, null);
    }

    @Override // b1.k
    public boolean v() {
        return k0().v();
    }

    public final boolean v0() {
        return this.f1657r;
    }

    @Override // b1.k
    public boolean w() {
        return this.A != null;
    }

    public final k1 w0() {
        return this.A;
    }

    public final void w1(boolean z4, boolean z5, boolean z6) {
        k1 k1Var;
        if (this.C || this.f1652m || (k1Var = this.A) == null) {
            return;
        }
        k1.D(k1Var, this, false, z4, z5, 2, null);
        if (z6) {
            k0().n1(z4);
        }
    }

    @Override // b1.k
    public boolean x() {
        return this.f1651b0;
    }

    public final g0 x0() {
        g0 g0Var = this.f1665z;
        while (g0Var != null && g0Var.f1652m) {
            g0Var = g0Var.f1665z;
        }
        return g0Var;
    }

    @Override // b1.k
    public int y() {
        return this.f1653n;
    }

    public final int y0() {
        return k0().k1();
    }

    public final void y1(g0 g0Var) {
        if (h.f1680a[g0Var.e0().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + g0Var.e0());
        }
        if (g0Var.g0()) {
            t1(g0Var, true, false, false, 6, null);
            return;
        }
        if (g0Var.f0()) {
            g0Var.q1(true);
        }
        if (g0Var.l0()) {
            x1(g0Var, true, false, false, 6, null);
        } else if (g0Var.d0()) {
            g0Var.u1(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(d1.k1 r7) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.g0.z(d1.k1):void");
    }

    public final androidx.compose.ui.layout.g z0() {
        return this.S;
    }

    public /* synthetic */ g0(boolean z4, int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? false : z4, (i6 & 2) != 0 ? k1.q.a() : i5);
    }
}
