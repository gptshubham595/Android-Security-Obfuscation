package b1;

import d1.a1;
import d1.q0;
import o0.f;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m implements i {

    /* renamed from: m, reason: collision with root package name */
    private final q0 f1332m;

    public m(q0 q0Var) {
        this.f1332m = q0Var;
    }

    private final long b() {
        q0 q0VarA = n.a(this.f1332m);
        i iVarS = q0VarA.s();
        f.a aVar = o0.f.f3816b;
        return o0.f.l(k0(iVarS, aVar.c()), a().k0(q0VarA.B1(), aVar.c()));
    }

    @Override // b1.i
    public long I(long j5) {
        return a().I(o0.f.m(j5, b()));
    }

    @Override // b1.i
    public i L() {
        q0 q0VarB2;
        if (!w()) {
            a1.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        a1 a1VarI2 = a().e1().t0().i2();
        if (a1VarI2 == null || (q0VarB2 = a1VarI2.b2()) == null) {
            return null;
        }
        return q0VarB2.s();
    }

    @Override // b1.i
    public o0.g M(i iVar, boolean z4) {
        return a().M(iVar, z4);
    }

    @Override // b1.i
    public long U(i iVar, long j5, boolean z4) {
        if (!(iVar instanceof m)) {
            q0 q0VarA = n.a(this.f1332m);
            long jU = U(q0VarA.C1(), j5, z4);
            long jI1 = q0VarA.i1();
            float fG = y1.m.g(jI1);
            float fH = y1.m.h(jI1);
            long jL = o0.f.l(jU, o0.f.e((4294967295L & Float.floatToRawIntBits(fH)) | (Float.floatToRawIntBits(fG) << 32)));
            i iVarD2 = q0VarA.B1().d2();
            if (iVarD2 == null) {
                iVarD2 = q0VarA.B1().s();
            }
            return o0.f.m(jL, iVarD2.U(iVar, o0.f.f3816b.c(), z4));
        }
        q0 q0Var = ((m) iVar).f1332m;
        q0Var.B1().w2();
        q0 q0VarB2 = a().R1(q0Var.B1()).b2();
        if (q0VarB2 != null) {
            long j6 = y1.m.j(y1.m.k(q0Var.G1(q0VarB2, !z4), y1.n.d(j5)), this.f1332m.G1(q0VarB2, !z4));
            float fG2 = y1.m.g(j6);
            float fH2 = y1.m.h(j6);
            return o0.f.e((Float.floatToRawIntBits(fG2) << 32) | (Float.floatToRawIntBits(fH2) & 4294967295L));
        }
        q0 q0VarA2 = n.a(q0Var);
        long jK = y1.m.k(y1.m.k(q0Var.G1(q0VarA2, !z4), q0VarA2.i1()), y1.n.d(j5));
        q0 q0VarA3 = n.a(this.f1332m);
        long j7 = y1.m.j(jK, y1.m.k(this.f1332m.G1(q0VarA3, !z4), q0VarA3.i1()));
        float fG3 = y1.m.g(j7);
        float fH3 = y1.m.h(j7);
        long jE = o0.f.e((Float.floatToRawIntBits(fH3) & 4294967295L) | (Float.floatToRawIntBits(fG3) << 32));
        a1 a1VarI2 = q0VarA3.B1().i2();
        v3.n.b(a1VarI2);
        a1 a1VarI22 = q0VarA2.B1().i2();
        v3.n.b(a1VarI22);
        return a1VarI2.U(a1VarI22, jE, z4);
    }

    public final a1 a() {
        return this.f1332m.B1();
    }

    @Override // b1.i
    public long d(long j5) {
        return a().d(o0.f.m(j5, b()));
    }

    @Override // b1.i
    public long d0() {
        q0 q0Var = this.f1332m;
        return y1.q.c((q0Var.C0() << 32) | (q0Var.s0() & 4294967295L));
    }

    @Override // b1.i
    public long h0(long j5) {
        return a().h0(o0.f.m(j5, b()));
    }

    @Override // b1.i
    public long k0(i iVar, long j5) {
        return U(iVar, j5, true);
    }

    @Override // b1.i
    public boolean w() {
        return a().w();
    }
}
