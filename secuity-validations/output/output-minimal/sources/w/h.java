package w;

import j3.q;
import java.util.List;
import v.v;
import v.x3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class h {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements f {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ f f5685m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ x3 f5686n;

        a(f fVar, x3 x3Var) {
            this.f5685m = fVar;
            this.f5686n = x3Var;
        }

        @Override // w.f
        public List g(Integer num) {
            List listG = this.f5685m.g(null);
            int iA0 = this.f5686n.a0();
            if (iA0 < 0) {
                return listG;
            }
            x3 x3Var = this.f5686n;
            return q.T(h0.b.b(x3Var, num, iA0, Integer.valueOf(x3Var.C0(iA0))), listG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final f fVar, final x3 x3Var, final v.b bVar) {
        return fVar == null ? th : h0.d.b(th, new u3.a() { // from class: w.g
            @Override // u3.a
            public final Object a() {
                return h.g(bVar, x3Var, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(v.b bVar, x3 x3Var, f fVar) {
        if (bVar != null) {
            x3Var.P0(bVar);
        }
        List listC = h0.b.c(x3Var, null, 0, null, 7, null);
        h0.c cVar = (h0.c) q.Q(listC);
        Integer numC = cVar != null ? cVar.c() : null;
        List listG = fVar.g(numC);
        if (numC != null && !listG.isEmpty()) {
            listG = q.T(q.e(h0.c.b((h0.c) q.F(listG), null, numC, 1, null)), q.E(listG, 1));
        }
        return q.T(listC, listG);
    }

    private static final int h(x3 x3Var) {
        int iZ = x3Var.Z();
        int iA0 = x3Var.a0();
        while (iA0 >= 0 && !x3Var.p0(iA0)) {
            iA0 = x3Var.C0(iA0);
        }
        int iH0 = iA0 + 1;
        int iA02 = 0;
        while (iH0 < iZ) {
            if (x3Var.k0(iZ, iH0)) {
                if (x3Var.p0(iH0)) {
                    iA02 = 0;
                }
                iH0++;
            } else {
                iA02 += x3Var.p0(iH0) ? 1 : x3Var.A0(iH0);
                iH0 += x3Var.h0(iH0);
            }
        }
        return iA02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(x3 x3Var, v.b bVar, v.d dVar) {
        int iC = x3Var.C(bVar);
        if (!(x3Var.Z() < iC)) {
            v.t("Check failed");
        }
        j(x3Var, dVar, iC);
        int iH = h(x3Var);
        while (x3Var.Z() < iC) {
            if (x3Var.j0(iC)) {
                if (x3Var.o0()) {
                    dVar.d(x3Var.y0(x3Var.Z()));
                    iH = 0;
                }
                x3Var.d1();
            } else {
                iH += x3Var.T0();
            }
        }
        if (!(x3Var.Z() == iC)) {
            v.t("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(x3 x3Var, v.d dVar, int i5) {
        while (!x3Var.l0(i5)) {
            x3Var.U0();
            if (x3Var.p0(x3Var.a0())) {
                dVar.k();
            }
            x3Var.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k(f fVar, x3 x3Var) {
        return new a(fVar, x3Var);
    }
}
