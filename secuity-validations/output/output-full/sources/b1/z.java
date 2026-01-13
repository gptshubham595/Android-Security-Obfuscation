package b1;

import android.graphics.Paint;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class z extends k1 {
    public static final f0.a0 R;
    public x P;
    public y Q;

    static {
        f0.a0 a0VarE = n0.v.e();
        long j4 = n0.l.f2268d;
        Paint paint = (Paint) a0VarE.f1141b;
        paint.setColor(n0.v.n(j4));
        paint.setStrokeWidth(1.0f);
        a0VarE.d(1);
        R = a0VarE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z(k0 k0Var, x xVar) {
        super(k0Var);
        this.P = xVar;
        this.Q = k0Var.f411j != null ? new y(this) : null;
        if ((((h0.l) xVar).f1354d.f1356f & 512) != 0) {
            throw new ClassCastException();
        }
    }

    @Override // b1.k1
    public final void I0(n0.j jVar, q0.b bVar) {
        k1 k1Var;
        k1 k1Var2 = this.f429r;
        p3.g.b(k1Var2);
        k1Var2.l0(jVar, bVar);
        if (!((c1.w) l.r(this.f428q)).getShowLayoutBounds() || (k1Var = this.f429r) == null) {
            return;
        }
        if (o.d.m(this.f3855f, k1Var.f3855f) && o1.b.j(k1Var.B, 0L)) {
            return;
        }
        long j4 = this.f3855f;
        jVar.j(0.5f, 0.5f, ((int) (j4 >> 32)) - 0.5f, ((int) (j4 & 4294967295L)) - 0.5f, R);
    }

    @Override // z0.d0
    public final void O(long j4, float f4, o3.c cVar) {
        J0(j4, f4, cVar);
        if (this.f502l) {
            return;
        }
        F0();
        a0().b();
        p3.g.b(this.f429r);
    }

    @Override // b1.r0
    public final int S(z0.h hVar) {
        y yVar = this.Q;
        if (yVar == null) {
            return l.c(this, hVar);
        }
        i.a0 a0Var = yVar.f512v;
        int iD = a0Var.d(hVar);
        if (iD >= 0) {
            return a0Var.f1461c[iD];
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S0(x xVar) {
        if (!xVar.equals(this.P) && (((h0.l) xVar).f1354d.f1356f & 512) != 0) {
            throw new ClassCastException();
        }
        this.P = xVar;
    }

    @Override // z0.y
    public final z0.d0 c(long j4) {
        Q(j4);
        x xVar = this.P;
        k1 k1Var = this.f429r;
        p3.g.b(k1Var);
        M0(xVar.n(this, k1Var, j4));
        E0();
        return this;
    }

    @Override // b1.k1
    public final void n0() {
        if (this.Q == null) {
            this.Q = new y(this);
        }
    }

    @Override // b1.k1
    public final s0 q0() {
        return this.Q;
    }

    @Override // b1.k1
    public final h0.l s0() {
        return ((h0.l) this.P).f1354d;
    }
}
