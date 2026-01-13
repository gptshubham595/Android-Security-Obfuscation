package androidx.compose.ui.platform;

import p0.i1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class t2 {
    private static final boolean a(o0.i iVar) {
        return Float.intBitsToFloat((int) (iVar.h() >> 32)) + Float.intBitsToFloat((int) (iVar.i() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.b() >> 32)) + Float.intBitsToFloat((int) (iVar.c() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.h() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.b() & 4294967295L)) <= iVar.d() && Float.intBitsToFloat((int) (iVar.i() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.c() & 4294967295L)) <= iVar.d();
    }

    public static final boolean b(p0.i1 i1Var, float f5, float f6, p0.m1 m1Var, p0.m1 m1Var2) {
        if (i1Var instanceof i1.b) {
            return e(((i1.b) i1Var).b(), f5, f6);
        }
        if (i1Var instanceof i1.c) {
            return f((i1.c) i1Var, f5, f6, m1Var, m1Var2);
        }
        if (i1Var instanceof i1.a) {
            return d(((i1.a) i1Var).b(), f5, f6, m1Var, m1Var2);
        }
        throw new i3.l();
    }

    public static /* synthetic */ boolean c(p0.i1 i1Var, float f5, float f6, p0.m1 m1Var, p0.m1 m1Var2, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            m1Var = null;
        }
        if ((i5 & 16) != 0) {
            m1Var2 = null;
        }
        return b(i1Var, f5, f6, m1Var, m1Var2);
    }

    private static final boolean d(p0.m1 m1Var, float f5, float f6, p0.m1 m1Var2, p0.m1 m1Var3) {
        o0.g gVar = new o0.g(f5 - 0.005f, f6 - 0.005f, f5 + 0.005f, f6 + 0.005f);
        if (m1Var2 == null) {
            m1Var2 = p0.m0.a();
        }
        p0.m1.g(m1Var2, gVar, null, 2, null);
        if (m1Var3 == null) {
            m1Var3 = p0.m0.a();
        }
        m1Var3.d(m1Var, m1Var2, p0.o1.f4045a.b());
        boolean zIsEmpty = m1Var3.isEmpty();
        m1Var3.h();
        m1Var2.h();
        return !zIsEmpty;
    }

    private static final boolean e(o0.g gVar, float f5, float f6) {
        return gVar.e() <= f5 && f5 < gVar.f() && gVar.h() <= f6 && f6 < gVar.c();
    }

    private static final boolean f(i1.c cVar, float f5, float f6, p0.m1 m1Var, p0.m1 m1Var2) {
        o0.i iVarB = cVar.b();
        if (f5 < iVarB.e() || f5 >= iVarB.f() || f6 < iVarB.g() || f6 >= iVarB.a()) {
            return false;
        }
        if (!a(iVarB)) {
            p0.m1 m1VarA = m1Var2 == null ? p0.m0.a() : m1Var2;
            p0.m1.f(m1VarA, iVarB, null, 2, null);
            return d(m1VarA, f5, f6, m1Var, m1Var2);
        }
        float fE = iVarB.e() + Float.intBitsToFloat((int) (iVarB.h() >> 32));
        float fG = iVarB.g() + Float.intBitsToFloat((int) (iVarB.h() & 4294967295L));
        float f7 = iVarB.f() - Float.intBitsToFloat((int) (iVarB.i() >> 32));
        float fG2 = iVarB.g() + Float.intBitsToFloat((int) (iVarB.i() & 4294967295L));
        float f8 = iVarB.f() - Float.intBitsToFloat((int) (iVarB.c() >> 32));
        float fA = iVarB.a() - Float.intBitsToFloat((int) (iVarB.c() & 4294967295L));
        float fA2 = iVarB.a() - Float.intBitsToFloat((int) (4294967295L & iVarB.b()));
        float fE2 = iVarB.e() + Float.intBitsToFloat((int) (iVarB.b() >> 32));
        if (f5 < fE && f6 < fG) {
            return g(f5, f6, iVarB.h(), fE, fG);
        }
        if (f5 < fE2 && f6 > fA2) {
            return g(f5, f6, iVarB.b(), fE2, fA2);
        }
        if (f5 > f7 && f6 < fG2) {
            return g(f5, f6, iVarB.i(), f7, fG2);
        }
        if (f5 <= f8 || f6 <= fA) {
            return true;
        }
        return g(f5, f6, iVarB.c(), f8, fA);
    }

    private static final boolean g(float f5, float f6, long j5, float f7, float f8) {
        float f9 = f5 - f7;
        float f10 = f6 - f8;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L));
        return ((f9 * f9) / (fIntBitsToFloat * fIntBitsToFloat)) + ((f10 * f10) / (fIntBitsToFloat2 * fIntBitsToFloat2)) <= 1.0f;
    }
}
