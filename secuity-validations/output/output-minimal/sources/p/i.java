package p;

import androidx.compose.ui.layout.l;
import d1.b0;
import d1.e0;
import d1.r;
import d1.s;
import d1.u1;
import d1.v1;
import i0.k;
import i3.x;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k1.z;
import n1.k2;
import n1.o2;
import n1.t;
import p0.a1;
import p0.o0;
import p0.q0;
import p0.x0;
import q1.h;
import u3.l;
import v3.n;
import v3.o;
import x1.j;
import y1.q;
import y1.u;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i extends k.c implements b0, r, u1 {
    private String A;
    private o2 B;
    private h.b C;
    private int D;
    private boolean E;
    private int F;
    private int G;
    private Map H;
    private p.f I;
    private l J;
    private a K;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o implements l {
        b() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(List list) {
            p.f fVarF1 = i.this.F1();
            o2 o2Var = i.this.B;
            i.y1(i.this);
            k2 k2VarL = fVarF1.l(o2Var.J((16777214 & 1) != 0 ? x0.f4075b.e() : x0.f4075b.e(), (16777214 & 2) != 0 ? u.f6149b.a() : 0L, (16777214 & 4) != 0 ? null : null, (16777214 & 8) != 0 ? null : null, (16777214 & 16) != 0 ? null : null, (16777214 & 32) != 0 ? null : null, (16777214 & 64) != 0 ? null : null, (16777214 & 128) != 0 ? u.f6149b.a() : 0L, (16777214 & 256) != 0 ? null : null, (16777214 & 512) != 0 ? null : null, (16777214 & 1024) != 0 ? null : null, (16777214 & 2048) != 0 ? x0.f4075b.e() : 0L, (16777214 & 4096) != 0 ? null : null, (16777214 & 8192) != 0 ? null : null, (16777214 & 16384) != 0 ? null : null, (16777214 & 32768) != 0 ? x1.i.f6048b.g() : 0, (16777214 & 65536) != 0 ? x1.k.f6062b.f() : 0, (16777214 & 131072) != 0 ? u.f6149b.a() : 0L, (16777214 & 262144) != 0 ? null : null, (16777214 & 524288) != 0 ? null : null, (16777214 & 1048576) != 0 ? x1.e.f6002b.b() : 0, (16777214 & 2097152) != 0 ? x1.d.f5997b.c() : 0, (16777214 & 4194304) != 0 ? null : null, (16777214 & 8388608) != 0 ? null : null));
            if (k2VarL != null) {
                list.add(k2VarL);
            } else {
                k2VarL = null;
            }
            return Boolean.valueOf(k2VarL != null);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o implements l {
        c() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(n1.d dVar) {
            i.this.I1(dVar.i());
            i.this.H1();
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends o implements l {
        d() {
            super(1);
        }

        public final Boolean c(boolean z4) {
            if (i.this.K == null) {
                return Boolean.FALSE;
            }
            a aVar = i.this.K;
            if (aVar != null) {
                aVar.e(z4);
            }
            i.this.H1();
            return Boolean.TRUE;
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            return c(((Boolean) obj).booleanValue());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends o implements u3.a {
        e() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            i.this.D1();
            i.this.H1();
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.l f4000n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.compose.ui.layout.l lVar) {
            super(1);
            this.f4000n = lVar;
        }

        public final void c(l.a aVar) {
            l.a.L(aVar, this.f4000n, 0, 0, 0.0f, 4, null);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((l.a) obj);
            return x.f2830a;
        }
    }

    public /* synthetic */ i(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, a1 a1Var, v3.h hVar) {
        this(str, o2Var, bVar, i5, z4, i6, i7, a1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D1() {
        this.K = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p.f F1() {
        if (this.I == null) {
            this.I = new p.f(this.A, this.B, this.C, this.D, this.E, this.F, this.G, null);
        }
        p.f fVar = this.I;
        n.b(fVar);
        return fVar;
    }

    private final p.f G1(y1.d dVar) {
        p.f fVarA;
        a aVar = this.K;
        if (aVar != null && aVar.c() && (fVarA = aVar.a()) != null) {
            fVarA.j(dVar);
            return fVarA;
        }
        p.f fVarF1 = F1();
        fVarF1.j(dVar);
        return fVarF1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H1() {
        v1.b(this);
        e0.b(this);
        s.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I1(String str) {
        x xVar;
        a aVar = this.K;
        if (aVar == null) {
            a aVar2 = new a(this.A, str, false, null, 12, null);
            p.f fVar = new p.f(str, this.B, this.C, this.D, this.E, this.F, this.G, null);
            fVar.j(F1().a());
            aVar2.d(fVar);
            this.K = aVar2;
            return true;
        }
        if (n.a(str, aVar.b())) {
            return false;
        }
        aVar.f(str);
        p.f fVarA = aVar.a();
        if (fVarA != null) {
            fVarA.m(str, this.B, this.C, this.D, this.E, this.F, this.G);
            xVar = x.f2830a;
        } else {
            xVar = null;
        }
        return xVar != null;
    }

    public static final /* synthetic */ a1 y1(i iVar) {
        iVar.getClass();
        return null;
    }

    public final void E1(boolean z4, boolean z5, boolean z6) {
        if (z5 || z6) {
            F1().m(this.A, this.B, this.C, this.D, this.E, this.F, this.G);
        }
        if (c1()) {
            if (z5 || (z4 && this.J != null)) {
                v1.b(this);
            }
            if (z5 || z6) {
                e0.b(this);
                s.a(this);
            }
            if (z4) {
                s.a(this);
            }
        }
    }

    @Override // d1.r
    public void F(r0.c cVar) {
        if (c1()) {
            p.f fVarG1 = G1(cVar);
            t tVarE = fVarG1.e();
            if (tVarE == null) {
                throw new IllegalArgumentException(("no paragraph (layoutCache=" + this.I + ", textSubstitution=" + this.K + ')').toString());
            }
            q0 q0VarN = cVar.a0().n();
            boolean zB = fVarG1.b();
            if (zB) {
                float fG = q.g(fVarG1.c());
                float f5 = q.f(fVarG1.c());
                q0VarN.i();
                q0.c(q0VarN, 0.0f, 0.0f, fG, f5, 0, 16, null);
            }
            try {
                j jVarA = this.B.A();
                if (jVarA == null) {
                    jVarA = j.f6057b.b();
                }
                j jVar = jVarA;
                p0.u1 u1VarX = this.B.x();
                if (u1VarX == null) {
                    u1VarX = p0.u1.f4062d.a();
                }
                p0.u1 u1Var = u1VarX;
                r0.g gVarI = this.B.i();
                if (gVarI == null) {
                    gVarI = r0.j.f4378a;
                }
                r0.g gVar = gVarI;
                o0 o0VarG = this.B.g();
                if (o0VarG != null) {
                    t.e(tVarE, q0VarN, o0VarG, this.B.d(), u1Var, jVar, gVar, 0, 64, null);
                } else {
                    x0.a aVar = x0.f4075b;
                    long jE = aVar.e();
                    if (jE == 16) {
                        jE = this.B.h() != 16 ? this.B.h() : aVar.a();
                    }
                    t.v(tVarE, q0VarN, jE, u1Var, jVar, gVar, 0, 32, null);
                }
                if (zB) {
                    q0VarN.h();
                }
            } catch (Throwable th) {
                if (zB) {
                    q0VarN.h();
                }
                throw th;
            }
        }
    }

    public final boolean J1(a1 a1Var, o2 o2Var) {
        return (n.a(a1Var, null) && o2Var.F(this.B)) ? false : true;
    }

    public final boolean K1(o2 o2Var, int i5, int i6, boolean z4, h.b bVar, int i7) {
        boolean z5 = !this.B.G(o2Var);
        this.B = o2Var;
        if (this.G != i5) {
            this.G = i5;
            z5 = true;
        }
        if (this.F != i6) {
            this.F = i6;
            z5 = true;
        }
        if (this.E != z4) {
            this.E = z4;
            z5 = true;
        }
        if (!n.a(this.C, bVar)) {
            this.C = bVar;
            z5 = true;
        }
        if (x1.s.g(this.D, i7)) {
            return z5;
        }
        this.D = i7;
        return true;
    }

    public final boolean L1(String str) {
        if (n.a(this.A, str)) {
            return false;
        }
        this.A = str;
        D1();
        return true;
    }

    @Override // d1.b0
    public b1.q W(androidx.compose.ui.layout.i iVar, b1.o oVar, long j5) {
        p.f fVarG1 = G1(iVar);
        boolean zG = fVarG1.g(j5, iVar.getLayoutDirection());
        fVarG1.d();
        t tVarE = fVarG1.e();
        n.b(tVarE);
        long jC = fVarG1.c();
        if (zG) {
            e0.a(this);
            Map linkedHashMap = this.H;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
            }
            linkedHashMap.put(b1.b.a(), Integer.valueOf(Math.round(tVarE.u())));
            linkedHashMap.put(b1.b.b(), Integer.valueOf(Math.round(tVarE.q())));
            this.H = linkedHashMap;
        }
        androidx.compose.ui.layout.l lVarF = oVar.F(y1.b.f6116b.b(q.g(jC), q.g(jC), q.f(jC), q.f(jC)));
        int iG = q.g(jC);
        int iF = q.f(jC);
        Map map = this.H;
        n.b(map);
        return iVar.Y(iG, iF, map, new f(lVarF));
    }

    @Override // d1.u1
    public void q0(k1.b0 b0Var) {
        u3.l bVar = this.J;
        if (bVar == null) {
            bVar = new b();
            this.J = bVar;
        }
        z.i(b0Var, new n1.d(this.A, null, null, 6, null));
        a aVar = this.K;
        if (aVar != null) {
            z.h(b0Var, aVar.c());
            z.k(b0Var, new n1.d(aVar.b(), null, null, 6, null));
        }
        z.l(b0Var, null, new c(), 1, null);
        z.n(b0Var, null, new d(), 1, null);
        z.b(b0Var, null, new e(), 1, null);
        z.d(b0Var, null, bVar, 1, null);
    }

    private i(String str, o2 o2Var, h.b bVar, int i5, boolean z4, int i6, int i7, a1 a1Var) {
        this.A = str;
        this.B = o2Var;
        this.C = bVar;
        this.D = i5;
        this.E = z4;
        this.F = i6;
        this.G = i7;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f3992a;

        /* renamed from: b, reason: collision with root package name */
        private String f3993b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f3994c;

        /* renamed from: d, reason: collision with root package name */
        private p.f f3995d;

        public a(String str, String str2, boolean z4, p.f fVar) {
            this.f3992a = str;
            this.f3993b = str2;
            this.f3994c = z4;
            this.f3995d = fVar;
        }

        public final p.f a() {
            return this.f3995d;
        }

        public final String b() {
            return this.f3993b;
        }

        public final boolean c() {
            return this.f3994c;
        }

        public final void d(p.f fVar) {
            this.f3995d = fVar;
        }

        public final void e(boolean z4) {
            this.f3994c = z4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.a(this.f3992a, aVar.f3992a) && n.a(this.f3993b, aVar.f3993b) && this.f3994c == aVar.f3994c && n.a(this.f3995d, aVar.f3995d);
        }

        public final void f(String str) {
            this.f3993b = str;
        }

        public int hashCode() {
            int iHashCode = ((((this.f3992a.hashCode() * 31) + this.f3993b.hashCode()) * 31) + Boolean.hashCode(this.f3994c)) * 31;
            p.f fVar = this.f3995d;
            return iHashCode + (fVar == null ? 0 : fVar.hashCode());
        }

        public String toString() {
            return "TextSubstitution(layoutCache=" + this.f3995d + ", isShowingSubstitution=" + this.f3994c + ')';
        }

        public /* synthetic */ a(String str, String str2, boolean z4, p.f fVar, int i5, v3.h hVar) {
            this(str, str2, (i5 & 4) != 0 ? false : z4, (i5 & 8) != 0 ? null : fVar);
        }
    }
}
