package c4;

import c4.d0;
import m3.e;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d0 extends m3.a implements m3.e {

    /* renamed from: n, reason: collision with root package name */
    public static final a f1419n = new a(null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a extends m3.b {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final d0 d(g.b bVar) {
            if (bVar instanceof d0) {
                return (d0) bVar;
            }
            return null;
        }

        private a() {
            super(m3.e.f3537i, new u3.l() { // from class: c4.c0
                @Override // u3.l
                public final Object i(Object obj) {
                    return d0.a.d((g.b) obj);
                }
            });
        }
    }

    public d0() {
        super(m3.e.f3537i);
    }

    public static /* synthetic */ d0 w(d0 d0Var, int i5, String str, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i6 & 2) != 0) {
            str = null;
        }
        return d0Var.v(i5, str);
    }

    @Override // m3.e
    public final m3.d B(m3.d dVar) {
        return new h4.h(this, dVar);
    }

    @Override // m3.a, m3.g.b, m3.g
    public g.b a(g.c cVar) {
        return e.a.a(this, cVar);
    }

    @Override // m3.a, m3.g
    public m3.g h(g.c cVar) {
        return e.a.b(this, cVar);
    }

    public abstract void l(m3.g gVar, Runnable runnable);

    @Override // m3.e
    public final void m(m3.d dVar) {
        v3.n.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((h4.h) dVar).p();
    }

    public String toString() {
        return k0.a(this) + '@' + k0.b(this);
    }

    public boolean u(m3.g gVar) {
        return true;
    }

    public d0 v(int i5, String str) {
        h4.l.a(i5);
        return new h4.k(this, i5, str);
    }
}
