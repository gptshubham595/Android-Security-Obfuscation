package androidx.compose.ui.layout;

import d1.g;
import d1.g0;
import v.i0;
import v.r3;
import v.x2;
import v.x4;
import v.z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static final a f421a = new a();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        a() {
        }

        public String toString() {
            return "ReusedSlotId";
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ i0.k f422n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ u3.p f423o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f424p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f425q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(i0.k kVar, u3.p pVar, int i5, int i6) {
            super(2);
            this.f422n = kVar;
            this.f423o = pVar;
            this.f424p = i5;
            this.f425q = i6;
        }

        public final void c(v.l lVar, int i5) {
            u.b(this.f422n, this.f423o, lVar, x2.a(this.f424p | 1), this.f425q);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v f426n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v vVar) {
            super(0);
            this.f426n = vVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            this.f426n.d();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v f427n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ i0.k f428o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.p f429p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f430q;

        /* renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f431r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v vVar, i0.k kVar, u3.p pVar, int i5, int i6) {
            super(2);
            this.f427n = vVar;
            this.f428o = kVar;
            this.f429p = pVar;
            this.f430q = i5;
            this.f431r = i6;
        }

        public final void c(v.l lVar, int i5) {
            u.a(this.f427n, this.f428o, this.f429p, lVar, x2.a(this.f430q | 1), this.f431r);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public static final void a(v vVar, i0.k kVar, u3.p pVar, v.l lVar, int i5, int i6) {
        int i7;
        v.l lVarY = lVar.y(-511989831);
        if ((i6 & 1) != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (lVarY.o(vVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        int i8 = i6 & 2;
        if (i8 != 0) {
            i7 |= 48;
        } else if ((i5 & 48) == 0) {
            i7 |= lVarY.L(kVar) ? 32 : 16;
        }
        if ((i6 & 4) != 0) {
            i7 |= 384;
        } else if ((i5 & 384) == 0) {
            i7 |= lVarY.o(pVar) ? 256 : 128;
        }
        if (lVarY.i((i7 & 147) != 146, i7 & 1)) {
            if (i8 != 0) {
                kVar = i0.k.f2749a;
            }
            if (v.v.L()) {
                v.v.U(-511989831, i7, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:125)");
            }
            int iHashCode = Long.hashCode(v.g.b(lVarY, 0));
            v.x xVarD = v.g.d(lVarY, 0);
            i0.k kVarD = i0.i.d(lVarY, kVar);
            i0 i0VarT = lVarY.t();
            u3.a aVarA = g0.f1644c0.a();
            if (lVarY.K() == null) {
                v.g.c();
            }
            lVarY.B();
            if (lVarY.r()) {
                lVarY.J(aVarA);
            } else {
                lVarY.v();
            }
            v.l lVarA = x4.a(lVarY);
            x4.b(lVarA, vVar, vVar.g());
            x4.b(lVarA, xVarD, vVar.e());
            x4.b(lVarA, pVar, vVar.f());
            g.a aVar = d1.g.f1625d;
            x4.b(lVarA, i0VarT, aVar.e());
            x4.b(lVarA, kVarD, aVar.d());
            u3.p pVarB = aVar.b();
            if (lVarA.r() || !v3.n.a(lVarA.j(), Integer.valueOf(iHashCode))) {
                lVarA.A(Integer.valueOf(iHashCode));
                lVarA.R(Integer.valueOf(iHashCode), pVarB);
            }
            lVarY.H();
            if (lVarY.C()) {
                lVarY.M(-1259216055);
                lVarY.z();
            } else {
                lVarY.M(-1259274676);
                boolean zO = lVarY.o(vVar);
                Object objJ = lVarY.j();
                if (zO || objJ == v.l.f5366a.a()) {
                    objJ = new c(vVar);
                    lVarY.A(objJ);
                }
                z0.c((u3.a) objJ, lVarY, 0);
                lVarY.z();
            }
            if (v.v.L()) {
                v.v.T();
            }
        } else {
            lVarY.f();
        }
        i0.k kVar2 = kVar;
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new d(vVar, kVar2, pVar, i5, i6));
        }
    }

    public static final void b(i0.k kVar, u3.p pVar, v.l lVar, int i5, int i6) {
        int i7;
        u3.p pVar2;
        v.l lVarY = lVar.y(-1298353104);
        int i8 = i6 & 1;
        if (i8 != 0) {
            i7 = i5 | 6;
        } else if ((i5 & 6) == 0) {
            i7 = (lVarY.L(kVar) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i6 & 2) != 0) {
            i7 |= 48;
        } else if ((i5 & 48) == 0) {
            i7 |= lVarY.o(pVar) ? 32 : 16;
        }
        if (lVarY.i((i7 & 19) != 18, i7 & 1)) {
            if (i8 != 0) {
                kVar = i0.k.f2749a;
            }
            i0.k kVar2 = kVar;
            if (v.v.L()) {
                v.v.U(-1298353104, i7, -1, "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:92)");
            }
            Object objJ = lVarY.j();
            if (objJ == v.l.f5366a.a()) {
                objJ = new v();
                lVarY.A(objJ);
            }
            pVar2 = pVar;
            a((v) objJ, kVar2, pVar2, lVarY, (i7 << 3) & 1008, 0);
            if (v.v.L()) {
                v.v.T();
            }
            kVar = kVar2;
        } else {
            pVar2 = pVar;
            lVarY.f();
        }
        r3 r3VarO = lVarY.O();
        if (r3VarO != null) {
            r3VarO.a(new b(kVar, pVar2, i5, i6));
        }
    }
}
