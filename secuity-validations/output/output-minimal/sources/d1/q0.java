package d1;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class q0 extends p0 implements b1.o {
    private final a1 C;
    private Map E;
    private b1.q G;
    private long D = y1.m.f6131b.b();
    private final b1.m F = new b1.m(this);
    private final i.i0 H = i.q0.b();

    public q0(a1 a1Var) {
        this.C = a1Var;
    }

    private final void E1(long j5) {
        if (!y1.m.f(i1(), j5)) {
            H1(j5);
            r0 r0VarU = e1().c0().u();
            if (r0VarU != null) {
                r0VarU.q1();
            }
            k1(this.C);
        }
        if (n1()) {
            return;
        }
        Y0(f1());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I1(b1.q qVar) {
        Map map;
        if (qVar != null) {
            L0(y1.q.c((qVar.a() & 4294967295L) | (qVar.b() << 32)));
        } else {
            L0(y1.q.f6141b.a());
        }
        if (!v3.n.a(this.G, qVar) && qVar != null && ((((map = this.E) != null && !map.isEmpty()) || !qVar.z().isEmpty()) && !v3.n.a(qVar.z(), this.E))) {
            x1().z().m();
            Map linkedHashMap = this.E;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                this.E = linkedHashMap;
            }
            linkedHashMap.clear();
            linkedHashMap.putAll(qVar.z());
        }
        this.G = qVar;
    }

    public final long A1() {
        return B0();
    }

    public final a1 B1() {
        return this.C;
    }

    public final b1.m C1() {
        return this.F;
    }

    protected void D1() {
        f1().A();
    }

    public final void F1(long j5) {
        E1(y1.m.k(j5, r0()));
    }

    public final long G1(q0 q0Var, boolean z4) {
        long jB = y1.m.f6131b.b();
        q0 q0VarB2 = this;
        while (!v3.n.a(q0VarB2, q0Var)) {
            if (!q0VarB2.m1() || !z4) {
                jB = y1.m.k(jB, q0VarB2.i1());
            }
            a1 a1VarI2 = q0VarB2.C.i2();
            v3.n.b(a1VarI2);
            q0VarB2 = a1VarI2.b2();
            v3.n.b(q0VarB2);
        }
        return jB;
    }

    public void H1(long j5) {
        this.D = j5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.l
    public final void I0(long j5, float f5, u3.l lVar) {
        E1(j5);
        if (o1()) {
            return;
        }
        D1();
    }

    @Override // y1.k
    public float J() {
        return this.C.J();
    }

    @Override // b1.g
    public Object K() {
        return this.C.K();
    }

    @Override // d1.p0, b1.h
    public boolean O() {
        return true;
    }

    @Override // d1.p0
    public p0 c1() {
        a1 a1VarH2 = this.C.h2();
        if (a1VarH2 != null) {
            return a1VarH2.b2();
        }
        return null;
    }

    @Override // d1.p0
    public boolean d1() {
        return this.G != null;
    }

    @Override // d1.p0
    public g0 e1() {
        return this.C.e1();
    }

    @Override // d1.p0
    public b1.q f1() {
        b1.q qVar = this.G;
        if (qVar != null) {
            return qVar;
        }
        a1.a.c("LookaheadDelegate has not been measured yet when measureResult is requested.");
        throw new i3.f();
    }

    @Override // d1.p0
    public p0 g1() {
        a1 a1VarI2 = this.C.i2();
        if (a1VarI2 != null) {
            return a1VarI2.b2();
        }
        return null;
    }

    @Override // y1.d
    public float getDensity() {
        return this.C.getDensity();
    }

    @Override // b1.h
    public y1.s getLayoutDirection() {
        return this.C.getLayoutDirection();
    }

    @Override // d1.p0
    public long i1() {
        return this.D;
    }

    @Override // d1.p0
    public void r1() {
        I0(i1(), 0.0f, null);
    }

    @Override // d1.p0
    public b1.i s() {
        return this.F;
    }

    public b x1() {
        b bVarO = this.C.e1().c0().o();
        v3.n.b(bVarO);
        return bVarO;
    }

    public final int y1(b1.a aVar) {
        return this.H.e(aVar, Integer.MIN_VALUE);
    }

    protected final i.i0 z1() {
        return this.H;
    }
}
