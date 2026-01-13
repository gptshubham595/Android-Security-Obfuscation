package l0;

import d1.a0;
import d1.b2;
import d1.c2;
import d1.d2;
import d1.j;
import i0.k;
import u3.l;
import u3.p;
import v3.n;
import v3.o;
import v3.w;
import v3.z;
import y1.q;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d extends k.c implements c2, j, f, a0 {
    private static final a G = new a(null);
    public static final int H = 8;
    private p A;
    private final l B;
    private final Object C;
    private d D;
    private f E;
    private long F;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: l0.d$a$a, reason: collision with other inner class name */
        private static final class C0063a {

            /* renamed from: a, reason: collision with root package name */
            public static final C0063a f3365a = new C0063a();

            private C0063a() {
            }
        }

        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ l0.b f3366n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ d f3367o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ w f3368p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l0.b bVar, d dVar, w wVar) {
            super(1);
            this.f3366n = bVar;
            this.f3367o = dVar;
            this.f3368p = wVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b2 i(d dVar) {
            if (!dVar.c1()) {
                return b2.f1604n;
            }
            if (!(dVar.E == null)) {
                a1.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            l lVar = dVar.B;
            dVar.E = lVar != null ? (f) lVar.i(this.f3366n) : null;
            boolean z4 = dVar.E != null;
            if (z4) {
                this.f3367o.C1().b(dVar);
            }
            w wVar = this.f3368p;
            wVar.f5624m = wVar.f5624m || z4;
            return b2.f1603m;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ l0.b f3369n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l0.b bVar) {
            super(1);
            this.f3369n = bVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b2 i(d dVar) {
            if (!dVar.X().c1()) {
                return b2.f1604n;
            }
            f fVar = dVar.E;
            if (fVar != null) {
                fVar.Q(this.f3369n);
            }
            dVar.E = null;
            dVar.D = null;
            return b2.f1603m;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: l0.d$d, reason: collision with other inner class name */
    public static final class C0064d extends o implements l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ z f3370n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ d f3371o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ l0.b f3372p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0064d(z zVar, d dVar, l0.b bVar) {
            super(1);
            this.f3370n = zVar;
            this.f3371o = dVar;
            this.f3372p = bVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b2 i(c2 c2Var) {
            d dVar = (d) c2Var;
            if (!this.f3371o.C1().a(dVar) || !e.d(dVar, h.a(this.f3372p))) {
                return b2.f1603m;
            }
            this.f3370n.f5627m = c2Var;
            return b2.f1605o;
        }
    }

    public /* synthetic */ d(p pVar, l lVar, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? null : pVar, (i5 & 2) != 0 ? null : lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l0.c C1() {
        return d1.k.k(this).getDragAndDropManager();
    }

    @Override // l0.f
    public boolean A0(l0.b bVar) {
        d dVar = this.D;
        if (dVar != null) {
            return dVar.A0(bVar);
        }
        f fVar = this.E;
        if (fVar != null) {
            return fVar.A0(bVar);
        }
        return false;
    }

    public final long D1() {
        return this.F;
    }

    @Override // d1.c2
    public Object L() {
        return this.C;
    }

    @Override // d1.a0
    public void N(long j5) {
        this.F = j5;
    }

    @Override // l0.f
    public void Q(l0.b bVar) {
        e.f(this, new c(bVar));
    }

    @Override // l0.f
    public void c0(l0.b bVar) {
        f fVar = this.E;
        if (fVar != null) {
            fVar.c0(bVar);
        }
        d dVar = this.D;
        if (dVar != null) {
            dVar.c0(bVar);
        }
        this.D = null;
    }

    @Override // l0.f
    public void d0(l0.b bVar) {
        f fVar = this.E;
        if (fVar != null) {
            fVar.d0(bVar);
            return;
        }
        d dVar = this.D;
        if (dVar != null) {
            dVar.d0(bVar);
        }
    }

    @Override // i0.k.c
    public void g1() {
        this.E = null;
        this.D = null;
    }

    @Override // l0.f
    public void k0(l0.b bVar) {
        c2 c2Var;
        d dVar;
        d dVar2 = this.D;
        if (dVar2 == null || !e.d(dVar2, h.a(bVar))) {
            if (X().c1()) {
                z zVar = new z();
                d2.a(this, new C0064d(zVar, this, bVar));
                c2Var = (c2) zVar.f5627m;
            } else {
                c2Var = null;
            }
            dVar = (d) c2Var;
        } else {
            dVar = dVar2;
        }
        if (dVar != null && dVar2 == null) {
            e.e(dVar, bVar);
            f fVar = this.E;
            if (fVar != null) {
                fVar.c0(bVar);
            }
        } else if (dVar == null && dVar2 != null) {
            f fVar2 = this.E;
            if (fVar2 != null) {
                e.e(fVar2, bVar);
            }
            dVar2.c0(bVar);
        } else if (!n.a(dVar, dVar2)) {
            if (dVar != null) {
                e.e(dVar, bVar);
            }
            if (dVar2 != null) {
                dVar2.c0(bVar);
            }
        } else if (dVar != null) {
            dVar.k0(bVar);
        } else {
            f fVar3 = this.E;
            if (fVar3 != null) {
                fVar3.k0(bVar);
            }
        }
        this.D = dVar;
    }

    @Override // l0.f
    public void u0(l0.b bVar) {
        f fVar = this.E;
        if (fVar != null) {
            fVar.u0(bVar);
            return;
        }
        d dVar = this.D;
        if (dVar != null) {
            dVar.u0(bVar);
        }
    }

    public boolean w1(l0.b bVar) {
        w wVar = new w();
        e.f(this, new b(bVar, this, wVar));
        return wVar.f5624m;
    }

    public d(p pVar, l lVar) {
        this.A = pVar;
        this.B = lVar;
        this.C = a.C0063a.f3365a;
        this.F = q.f6141b.a();
    }
}
