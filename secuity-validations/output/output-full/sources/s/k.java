package s;

import v.o2;
import v.p1;
import v.r1;
import v.t0;
import v.u0;
import v.y0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class k {
    static {
        new t0(c.f2700i);
    }

    public static final void a(b bVar, v vVar, d0 d0Var, v.q qVar, int i4) {
        int i5;
        Object nVar;
        boolean z4;
        d0.f fVar = b3.c.f585b;
        qVar.U(-2127166334);
        if ((i4 & 6) == 0) {
            i5 = (qVar.d(bVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= qVar.d(d0Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= qVar.f(fVar) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && qVar.y()) {
            qVar.P();
        } else {
            boolean z5 = false;
            qVar.Q(-127, null, 0, null);
            if ((i4 & 1) == 0 || qVar.w()) {
                vVar = (v) qVar.h(w.f2829a);
            } else {
                qVar.P();
            }
            qVar.o();
            o2 o2Var = m.f2771a;
            long j4 = n0.l.f2270f;
            qVar.T(-1280632857);
            boolean zBooleanValue = ((Boolean) qVar.h(m.f2771a)).booleanValue();
            u0 u0Var = v.k.f3242a;
            if (zBooleanValue) {
                int i6 = r.c.f2645a;
                n0.l lVar = new n0.l(j4);
                Object objJ = qVar.J();
                if (objJ == u0Var) {
                    objJ = v.y.k(lVar);
                    qVar.b0(objJ);
                }
                y0 y0Var = (y0) objJ;
                y0Var.setValue(lVar);
                boolean zE = qVar.e(true);
                Object objB = qVar.B();
                if ((objB instanceof Float) && Float.NaN == ((Number) objB).floatValue()) {
                    z4 = false;
                } else {
                    qVar.c0(Float.valueOf(Float.NaN));
                    z4 = true;
                }
                boolean z6 = zE | z4;
                Object objJ2 = qVar.J();
                if (z6 || objJ2 == u0Var) {
                    objJ2 = new r.b(y0Var);
                    qVar.b0(objJ2);
                }
                nVar = (r.b) objJ2;
            } else {
                nVar = (w1.f.a(Float.NaN, Float.NaN) && n0.l.c(j4, j4)) ? m.f2772b : new n(j4, true);
            }
            qVar.n(false);
            long j5 = bVar.f2670a;
            Object objB2 = qVar.B();
            if (!(objB2 instanceof Long) || j5 != ((Number) objB2).longValue()) {
                qVar.c0(Long.valueOf(j5));
                z5 = true;
            }
            Object objJ3 = qVar.J();
            if (z5 || objJ3 == u0Var) {
                objJ3 = new q.c(j5, n0.l.b(j5, 0.4f));
                qVar.b0(objJ3);
            }
            v.y.b(new p1[]{d.f2734a.a(bVar), l.d.f1877a.a(nVar), r.e.f2647a.a(e.f2751a), w.f2829a.a(vVar), q.d.f2538a.a((q.c) objJ3), e0.f2752a.a(d0Var)}, d0.k.d(-1066563262, new c1.a(d0Var), qVar), qVar, 56);
        }
        r1 r1VarQ = qVar.q();
        if (r1VarQ != null) {
            r1VarQ.f3339d = new j(bVar, vVar, d0Var, i4);
        }
    }
}
