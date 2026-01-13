package c4;

import java.util.concurrent.CancellationException;
import m3.g;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface k1 extends g.b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f1445c = b.f1446m;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public static /* synthetic */ void a(k1 k1Var, CancellationException cancellationException, int i5, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i5 & 1) != 0) {
                cancellationException = null;
            }
            k1Var.c(cancellationException);
        }

        public static Object b(k1 k1Var, Object obj, u3.p pVar) {
            return g.b.a.a(k1Var, obj, pVar);
        }

        public static g.b c(k1 k1Var, g.c cVar) {
            return g.b.a.b(k1Var, cVar);
        }

        public static m3.g d(k1 k1Var, g.c cVar) {
            return g.b.a.c(k1Var, cVar);
        }

        public static m3.g e(k1 k1Var, m3.g gVar) {
            return g.b.a.d(k1Var, gVar);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements g.c {

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ b f1446m = new b();

        private b() {
        }
    }

    boolean b();

    void c(CancellationException cancellationException);

    boolean e();

    t0 f(u3.l lVar);

    a4.d k();

    Object o(m3.d dVar);

    t0 p(boolean z4, boolean z5, u3.l lVar);

    CancellationException r();

    q s(s sVar);
}
