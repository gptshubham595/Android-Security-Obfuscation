package i0;

import c4.g0;
import c4.h0;
import c4.k1;
import c4.n1;
import d1.a1;
import d1.g1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface k {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2749a = a.f2750b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface b extends k {
        @Override // i0.k
        default boolean a(u3.l lVar) {
            return ((Boolean) lVar.i(this)).booleanValue();
        }

        @Override // i0.k
        default Object b(Object obj, u3.p pVar) {
            return pVar.f(obj, this);
        }
    }

    boolean a(u3.l lVar);

    Object b(Object obj, u3.p pVar);

    default k e(k kVar) {
        return kVar == f2749a ? this : new f(this, kVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static abstract class c implements d1.j {

        /* renamed from: n, reason: collision with root package name */
        private g0 f2752n;

        /* renamed from: o, reason: collision with root package name */
        private int f2753o;

        /* renamed from: q, reason: collision with root package name */
        private c f2755q;

        /* renamed from: r, reason: collision with root package name */
        private c f2756r;

        /* renamed from: s, reason: collision with root package name */
        private g1 f2757s;

        /* renamed from: t, reason: collision with root package name */
        private a1 f2758t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f2759u;

        /* renamed from: v, reason: collision with root package name */
        private boolean f2760v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f2761w;

        /* renamed from: x, reason: collision with root package name */
        private boolean f2762x;

        /* renamed from: y, reason: collision with root package name */
        private u3.a f2763y;

        /* renamed from: z, reason: collision with root package name */
        private boolean f2764z;

        /* renamed from: m, reason: collision with root package name */
        private c f2751m = this;

        /* renamed from: p, reason: collision with root package name */
        private int f2754p = -1;

        public final int S0() {
            return this.f2754p;
        }

        public final c T0() {
            return this.f2756r;
        }

        public final a1 U0() {
            return this.f2758t;
        }

        public final g0 V0() {
            g0 g0Var = this.f2752n;
            if (g0Var != null) {
                return g0Var;
            }
            g0 g0VarA = h0.a(d1.k.k(this).getCoroutineContext().t(n1.a((k1) d1.k.k(this).getCoroutineContext().a(k1.f1445c))));
            this.f2752n = g0VarA;
            return g0VarA;
        }

        public final boolean W0() {
            return this.f2759u;
        }

        @Override // d1.j
        public final c X() {
            return this.f2751m;
        }

        public final int X0() {
            return this.f2753o;
        }

        public final g1 Y0() {
            return this.f2757s;
        }

        public final c Z0() {
            return this.f2755q;
        }

        public boolean a1() {
            return true;
        }

        public final boolean b1() {
            return this.f2760v;
        }

        public final boolean c1() {
            return this.f2764z;
        }

        public void d1() {
            if (this.f2764z) {
                a1.a.b("node attached multiple times");
            }
            if (!(this.f2758t != null)) {
                a1.a.b("attach invoked on a node without a coordinator");
            }
            this.f2764z = true;
            this.f2761w = true;
        }

        public void e1() {
            if (!this.f2764z) {
                a1.a.b("Cannot detach a node that is not attached");
            }
            if (this.f2761w) {
                a1.a.b("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.f2762x) {
                a1.a.b("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.f2764z = false;
            g0 g0Var = this.f2752n;
            if (g0Var != null) {
                h0.c(g0Var, new l());
                this.f2752n = null;
            }
        }

        public void i1() {
            if (!this.f2764z) {
                a1.a.b("reset() called on an unattached node");
            }
            h1();
        }

        public void j1() {
            if (!this.f2764z) {
                a1.a.b("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.f2761w) {
                a1.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.f2761w = false;
            f1();
            this.f2762x = true;
        }

        public void k1() {
            if (!this.f2764z) {
                a1.a.b("node detached multiple times");
            }
            if (!(this.f2758t != null)) {
                a1.a.b("detach invoked on a node without a coordinator");
            }
            if (!this.f2762x) {
                a1.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.f2762x = false;
            u3.a aVar = this.f2763y;
            if (aVar != null) {
                aVar.a();
            }
            g1();
        }

        public final void l1(int i5) {
            this.f2754p = i5;
        }

        public void m1(c cVar) {
            this.f2751m = cVar;
        }

        public final void n1(c cVar) {
            this.f2756r = cVar;
        }

        public final void o1(u3.a aVar) {
            this.f2763y = aVar;
        }

        public final void p1(boolean z4) {
            this.f2759u = z4;
        }

        public final void q1(int i5) {
            this.f2753o = i5;
        }

        public final void r1(g1 g1Var) {
            this.f2757s = g1Var;
        }

        public final void s1(c cVar) {
            this.f2755q = cVar;
        }

        public final void t1(boolean z4) {
            this.f2760v = z4;
        }

        public final void u1(u3.a aVar) {
            d1.k.k(this).l(aVar);
        }

        public void v1(a1 a1Var) {
            this.f2758t = a1Var;
        }

        public void f1() {
        }

        public void g1() {
        }

        public void h1() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements k {

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ a f2750b = new a();

        private a() {
        }

        @Override // i0.k
        public boolean a(u3.l lVar) {
            return true;
        }

        public String toString() {
            return "Modifier";
        }

        @Override // i0.k
        public k e(k kVar) {
            return kVar;
        }

        @Override // i0.k
        public Object b(Object obj, u3.p pVar) {
            return obj;
        }
    }
}
