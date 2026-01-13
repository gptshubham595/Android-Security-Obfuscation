package s;

import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.platform.p1;
import d1.g;
import k1.b0;
import k1.z;
import p0.e1;
import p0.r1;
import p0.v1;
import p0.x0;
import v.h0;
import v.s2;
import v.t2;
import v.x4;
import x0.d0;
import x0.i0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static final s2 f4644a = h0.h(null, a.f4645n, 1, null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        public static final a f4645n = new a();

        a() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            return y1.h.b(c());
        }

        public final float c() {
            return y1.h.e(0);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ i0.k f4646n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ v1 f4647o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f4648p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f4649q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ float f4650r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ u3.p f4651s;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            public static final a f4652n = new a();

            a() {
                super(1);
            }

            public final void c(b0 b0Var) {
                z.e(b0Var, true);
            }

            @Override // u3.l
            public /* bridge */ /* synthetic */ Object i(Object obj) {
                c((b0) obj);
                return i3.x.f2830a;
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: s.u$b$b, reason: collision with other inner class name */
        static final class C0084b extends o3.l implements u3.p {

            /* renamed from: q, reason: collision with root package name */
            int f4653q;

            C0084b(m3.d dVar) {
                super(2, dVar);
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                return new C0084b(dVar);
            }

            @Override // o3.a
            public final Object r(Object obj) {
                n3.b.e();
                if (this.f4653q != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
                return i3.x.f2830a;
            }

            @Override // u3.p
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object f(d0 d0Var, m3.d dVar) {
                return ((C0084b) o(d0Var, dVar)).r(i3.x.f2830a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i0.k kVar, v1 v1Var, long j5, float f5, l.a aVar, float f6, u3.p pVar) {
            super(2);
            this.f4646n = kVar;
            this.f4647o = v1Var;
            this.f4648p = j5;
            this.f4649q = f5;
            this.f4650r = f6;
            this.f4651s = pVar;
        }

        public final void c(v.l lVar, int i5) {
            if ((i5 & 3) == 2 && lVar.C()) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(-70914509, i5, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:108)");
            }
            i0.k kVarE = k1.q.b(u.d(this.f4646n, this.f4647o, u.e(this.f4648p, this.f4649q, lVar, 0), null, ((y1.d) lVar.q(p1.c())).S(this.f4650r)), false, a.f4652n).e(new SuspendPointerInputElement(i3.x.f2830a, null, null, new i0.a(new C0084b(null)), 6, null));
            u3.p pVar = this.f4651s;
            b1.p pVarG = m.c.g(i0.d.f2704a.m(), true);
            int iA = v.g.a(lVar, 0);
            v.i0 i0VarT = lVar.t();
            i0.k kVarD = i0.i.d(lVar, kVarE);
            g.a aVar = d1.g.f1625d;
            u3.a aVarA = aVar.a();
            if (lVar.K() == null) {
                v.g.c();
            }
            lVar.B();
            if (lVar.r()) {
                lVar.J(aVarA);
            } else {
                lVar.v();
            }
            v.l lVarA = x4.a(lVar);
            x4.b(lVarA, pVarG, aVar.c());
            x4.b(lVarA, i0VarT, aVar.e());
            u3.p pVarB = aVar.b();
            if (lVarA.r() || !v3.n.a(lVarA.j(), Integer.valueOf(iA))) {
                lVarA.A(Integer.valueOf(iA));
                lVarA.R(Integer.valueOf(iA), pVarB);
            }
            x4.b(lVarA, kVarD, aVar.d());
            m.e eVar = m.e.f3458a;
            pVar.f(lVar, 0);
            lVar.H();
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public static final void a(i0.k kVar, v1 v1Var, long j5, long j6, float f5, float f6, l.a aVar, u3.p pVar, v.l lVar, int i5, int i6) {
        if ((i6 & 1) != 0) {
            kVar = i0.k.f2749a;
        }
        if ((i6 & 2) != 0) {
            v1Var = r1.a();
        }
        if ((i6 & 4) != 0) {
            j5 = j.f4544a.a(lVar, 6).u();
        }
        if ((i6 & 8) != 0) {
            j6 = c.c(j5, lVar, (i5 >> 6) & 14);
        }
        if ((i6 & 16) != 0) {
            f5 = y1.h.e(0);
        }
        if ((i6 & 32) != 0) {
            f6 = y1.h.e(0);
        }
        if ((i6 & 64) != 0) {
            aVar = null;
        }
        if (v.v.L()) {
            v.v.U(-513881741, i5, -1, "androidx.compose.material3.Surface (Surface.kt:102)");
        }
        s2 s2Var = f4644a;
        float fE = y1.h.e(((y1.h) lVar.q(s2Var)).j() + f5);
        h0.d(new t2[]{f.a().d(x0.f(j6)), s2Var.d(y1.h.b(fE))}, d0.f.d(-70914509, true, new b(kVar, v1Var, j5, fE, aVar, f6, pVar), lVar, 54), lVar, t2.f5476i | 48);
        if (v.v.L()) {
            v.v.T();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0.k d(i0.k kVar, v1 v1Var, long j5, l.a aVar, float f5) {
        v1 v1Var2;
        i0.k kVarA;
        if (f5 > 0.0f) {
            v1Var2 = v1Var;
            kVarA = androidx.compose.ui.graphics.e.a(i0.k.f2749a, (131071 & 1) != 0 ? 1.0f : 0.0f, (131071 & 2) != 0 ? 1.0f : 0.0f, (131071 & 4) == 0 ? 0.0f : 1.0f, (131071 & 8) != 0 ? 0.0f : 0.0f, (131071 & 16) != 0 ? 0.0f : 0.0f, (131071 & 32) != 0 ? 0.0f : f5, (131071 & 64) != 0 ? 0.0f : 0.0f, (131071 & 128) != 0 ? 0.0f : 0.0f, (131071 & 256) == 0 ? 0.0f : 0.0f, (131071 & 512) != 0 ? 8.0f : 0.0f, (131071 & 1024) != 0 ? androidx.compose.ui.graphics.i.f301a.a() : 0L, (131071 & 2048) != 0 ? r1.a() : v1Var2, (131071 & 4096) != 0 ? false : false, (131071 & 8192) != 0 ? null : null, (131071 & 16384) != 0 ? e1.a() : 0L, (32768 & 131071) != 0 ? e1.a() : 0L, (131071 & 65536) != 0 ? androidx.compose.ui.graphics.d.f280a.a() : 0);
        } else {
            v1Var2 = v1Var;
            kVarA = i0.k.f2749a;
        }
        return m0.a.a(androidx.compose.foundation.a.a(kVar.e(kVarA).e(i0.k.f2749a), j5, v1Var2), v1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long e(long j5, float f5, v.l lVar, int i5) {
        if (v.v.L()) {
            v.v.U(-2079918090, i5, -1, "androidx.compose.material3.surfaceColorAtElevation (Surface.kt:465)");
        }
        long jA = c.a(j.f4544a.a(lVar, 6), j5, f5, lVar, (i5 << 3) & 1008);
        if (v.v.L()) {
            v.v.T();
        }
        return jA;
    }
}
