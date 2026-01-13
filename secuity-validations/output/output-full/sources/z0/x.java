package z0;

import b1.k1;
import b1.s0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x implements m {

    /* renamed from: d, reason: collision with root package name */
    public final s0 f3966d;

    public x(s0 s0Var) {
        this.f3966d = s0Var;
    }

    @Override // z0.m
    public final m0.c B(m mVar, boolean z4) {
        return this.f3966d.f507q.B(mVar, z4);
    }

    public final long a() {
        s0 s0Var = this.f3966d;
        s0 s0VarH = i0.h(s0Var);
        return m0.b.b(c(s0VarH.f510t, 0L), s0Var.f507q.B0(s0VarH.f507q, 0L));
    }

    @Override // z0.m
    public final long b(long j4) {
        return this.f3966d.f507q.b(m0.b.c(0L, a()));
    }

    public final long c(m mVar, long j4) {
        boolean z4 = mVar instanceof x;
        s0 s0Var = this.f3966d;
        if (!z4) {
            s0 s0VarH = i0.h(s0Var);
            k1 k1Var = s0VarH.f507q;
            long jC = c(s0VarH.f510t, j4);
            long j5 = s0VarH.f508r;
            long jB = m0.b.b(jC, (4294967295L & Float.floatToRawIntBits((int) (j5 & 4294967295L))) | (Float.floatToRawIntBits((int) (j5 >> 32)) << 32));
            if (!k1Var.s0().f1367q) {
                y0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
            }
            k1Var.D0();
            k1 k1Var2 = k1Var.f430s;
            if (k1Var2 != null) {
                k1Var = k1Var2;
            }
            return m0.b.c(jB, k1Var.B0(mVar, 0L));
        }
        s0 s0Var2 = ((x) mVar).f3966d;
        k1 k1Var3 = s0Var2.f507q;
        k1Var3.D0();
        s0 s0VarQ0 = s0Var.f507q.o0(k1Var3).q0();
        if (s0VarQ0 != null) {
            long jP = o1.b.p(o1.b.q(s0Var2.k0(s0VarQ0, false), o.d.x(j4)), s0Var.k0(s0VarQ0, false));
            return (Float.floatToRawIntBits((int) (jP >> 32)) << 32) | (Float.floatToRawIntBits((int) (jP & 4294967295L)) & 4294967295L);
        }
        s0 s0VarH2 = i0.h(s0Var2);
        long jQ = o1.b.q(o1.b.q(s0Var2.k0(s0VarH2, false), s0VarH2.f508r), o.d.x(j4));
        s0 s0VarH3 = i0.h(s0Var);
        long jP2 = o1.b.p(jQ, o1.b.q(s0Var.k0(s0VarH3, false), s0VarH3.f508r));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jP2 >> 32));
        long jFloatToRawIntBits2 = Float.floatToRawIntBits((int) (jP2 & 4294967295L)) & 4294967295L;
        k1 k1Var4 = s0VarH3.f507q.f430s;
        p3.g.b(k1Var4);
        k1 k1Var5 = s0VarH2.f507q.f430s;
        p3.g.b(k1Var5);
        return k1Var4.B0(k1Var5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32));
    }

    @Override // z0.m
    public final long k(long j4) {
        return this.f3966d.f507q.k(m0.b.c(j4, a()));
    }

    @Override // z0.m
    public final boolean m() {
        return this.f3966d.f507q.s0().f1367q;
    }

    @Override // z0.m
    public final m q() {
        s0 s0VarQ0;
        if (!m()) {
            y0.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        k1 k1Var = this.f3966d.f507q.f428q.F.f379d.f430s;
        if (k1Var == null || (s0VarQ0 = k1Var.q0()) == null) {
            return null;
        }
        return s0VarQ0.f510t;
    }

    @Override // z0.m
    public final long x() {
        s0 s0Var = this.f3966d;
        return (s0Var.f3853d << 32) | (s0Var.f3854e & 4294967295L);
    }

    @Override // z0.m
    public final long z(m mVar, long j4) {
        return c(mVar, j4);
    }
}
