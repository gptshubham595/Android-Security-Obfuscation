package n1;

import x1.d;
import x1.e;
import x1.i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    private static final long f3579a = y1.u.f6149b.a();

    public static final z a(z zVar, int i5, int i6, long j5, x1.q qVar, c0 c0Var, x1.g gVar, int i7, int i8, x1.r rVar) {
        long j6;
        long j7;
        int iH = i5;
        x1.q qVarJ = qVar;
        i.a aVar = x1.i.f6048b;
        if (x1.i.k(iH, aVar.g()) || x1.i.k(iH, zVar.h())) {
            if (y1.u.f(j5) == 0) {
                j6 = 0;
                j7 = j5;
            } else {
                j6 = 0;
                j7 = j5;
                if (y1.u.e(j7, zVar.e())) {
                }
            }
            if ((qVarJ == null || v3.n.a(qVarJ, zVar.j())) && ((x1.k.j(i6, x1.k.f6062b.f()) || x1.k.j(i6, zVar.i())) && ((c0Var == null || v3.n.a(c0Var, zVar.g())) && ((gVar == null || v3.n.a(gVar, zVar.f())) && ((x1.e.f(i7, x1.e.f6002b.b()) || x1.e.f(i7, zVar.d())) && ((x1.d.g(i8, x1.d.f5997b.c()) || x1.d.g(i8, zVar.c())) && (rVar == null || v3.n.a(rVar, zVar.k())))))))) {
                return zVar;
            }
        } else {
            j6 = 0;
            j7 = j5;
        }
        long jE = y1.u.f(j7) == j6 ? zVar.e() : j7;
        if (qVarJ == null) {
            qVarJ = zVar.j();
        }
        x1.q qVar2 = qVarJ;
        if (x1.i.k(iH, aVar.g())) {
            iH = zVar.h();
        }
        return new z(iH, !x1.k.j(i6, x1.k.f6062b.f()) ? i6 : zVar.i(), jE, qVar2, b(zVar, c0Var), gVar == null ? zVar.f() : gVar, !x1.e.f(i7, x1.e.f6002b.b()) ? i7 : zVar.d(), !x1.d.g(i8, x1.d.f5997b.c()) ? i8 : zVar.c(), rVar == null ? zVar.k() : rVar, null);
    }

    private static final c0 b(z zVar, c0 c0Var) {
        return zVar.g() == null ? c0Var : c0Var == null ? zVar.g() : zVar.g().c(c0Var);
    }

    public static final z c(z zVar, y1.s sVar) {
        int iH = zVar.h();
        i.a aVar = x1.i.f6048b;
        int iF = x1.i.k(iH, aVar.g()) ? aVar.f() : zVar.h();
        int iD = p2.d(sVar, zVar.i());
        long jE = y1.u.f(zVar.e()) == 0 ? f3579a : zVar.e();
        x1.q qVarJ = zVar.j();
        if (qVarJ == null) {
            qVarJ = x1.q.f6079c.a();
        }
        x1.q qVar = qVarJ;
        c0 c0VarG = zVar.g();
        x1.g gVarF = zVar.f();
        int iD2 = zVar.d();
        e.a aVar2 = x1.e.f6002b;
        int iA = x1.e.f(iD2, aVar2.b()) ? aVar2.a() : zVar.d();
        int iC = zVar.c();
        d.a aVar3 = x1.d.f5997b;
        int iB = x1.d.g(iC, aVar3.c()) ? aVar3.b() : zVar.c();
        x1.r rVarK = zVar.k();
        if (rVarK == null) {
            rVarK = x1.r.f6083c.a();
        }
        return new z(iF, iD, jE, qVar, c0VarG, gVarF, iA, iB, rVarK, null);
    }
}
