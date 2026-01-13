package i4;

import c4.r1;
import c4.v;
import h4.k0;
import h4.z;
import i3.p;
import i3.q;
import m3.d;
import m3.g;
import o3.h;
import u3.p;
import v3.d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {
    public static final void a(p pVar, Object obj, d dVar) {
        d dVarA = h.a(dVar);
        try {
            g gVarD = dVarA.d();
            Object objI = k0.i(gVarD, null);
            try {
                h.b(dVarA);
                Object objD = !(pVar instanceof o3.a) ? n3.b.d(pVar, obj, dVarA) : ((p) d0.c(pVar, 2)).f(obj, dVarA);
                k0.f(gVarD, objI);
                if (objD != n3.b.e()) {
                    dVarA.v(i3.p.a(objD));
                }
            } catch (Throwable th) {
                k0.f(gVarD, objI);
                throw th;
            }
        } catch (Throwable th2) {
            p.a aVar = i3.p.f2818m;
            dVarA.v(i3.p.a(q.a(th2)));
        }
    }

    public static final Object b(z zVar, Object obj, u3.p pVar) {
        Object vVar;
        try {
            vVar = !(pVar instanceof o3.a) ? n3.b.d(pVar, obj, zVar) : ((u3.p) d0.c(pVar, 2)).f(obj, zVar);
        } catch (Throwable th) {
            vVar = new v(th, false, 2, null);
        }
        if (vVar == n3.b.e()) {
            return n3.b.e();
        }
        Object objP0 = zVar.p0(vVar);
        if (objP0 == r1.f1483b) {
            return n3.b.e();
        }
        if (objP0 instanceof v) {
            throw ((v) objP0).f1500a;
        }
        return r1.h(objP0);
    }
}
