package b1;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class s0 extends r0 implements z0.y {

    /* renamed from: q, reason: collision with root package name */
    public final k1 f507q;

    /* renamed from: s, reason: collision with root package name */
    public LinkedHashMap f509s;

    /* renamed from: u, reason: collision with root package name */
    public z0.a0 f511u;

    /* renamed from: v, reason: collision with root package name */
    public final i.a0 f512v;

    /* renamed from: r, reason: collision with root package name */
    public long f508r = 0;

    /* renamed from: t, reason: collision with root package name */
    public final z0.x f510t = new z0.x(this);

    public s0(k1 k1Var) {
        this.f507q = k1Var;
        i.a0 a0Var = i.j0.f1541a;
        this.f512v = new i.a0();
    }

    public static final void h0(s0 s0Var, z0.a0 a0Var) {
        LinkedHashMap linkedHashMap;
        if (a0Var != null) {
            s0Var.P((a0Var.d() & 4294967295L) | (a0Var.c() << 32));
        } else {
            s0Var.P(0L);
        }
        if (!p3.g.a(s0Var.f511u, a0Var) && a0Var != null && ((((linkedHashMap = s0Var.f509s) != null && !linkedHashMap.isEmpty()) || !a0Var.a().isEmpty()) && !p3.g.a(a0Var.a(), s0Var.f509s))) {
            w0 w0Var = s0Var.f507q.f428q.G.f470q;
            p3.g.b(w0Var);
            w0Var.f554t.f();
            LinkedHashMap linkedHashMap2 = s0Var.f509s;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                s0Var.f509s = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(a0Var.a());
        }
        s0Var.f511u = a0Var;
    }

    @Override // z0.d0
    public final void O(long j4, float f4, o3.c cVar) {
        j0(j4);
        if (this.f502l) {
            return;
        }
        i0();
    }

    @Override // b1.r0
    public final r0 W() {
        k1 k1Var = this.f507q.f429r;
        if (k1Var != null) {
            return k1Var.q0();
        }
        return null;
    }

    @Override // b1.r0
    public final z0.m X() {
        return this.f510t;
    }

    @Override // b1.r0
    public final boolean Y() {
        return this.f511u != null;
    }

    @Override // b1.r0
    public final k0 Z() {
        return this.f507q.f428q;
    }

    @Override // b1.r0
    public final z0.a0 a0() {
        z0.a0 a0Var = this.f511u;
        if (a0Var != null) {
            return a0Var;
        }
        throw c.d("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // b1.r0
    public final r0 b0() {
        k1 k1Var = this.f507q.f430s;
        if (k1Var != null) {
            return k1Var.q0();
        }
        return null;
    }

    @Override // b1.r0
    public final long c0() {
        return this.f508r;
    }

    @Override // b1.r0
    public final void g0() {
        O(this.f508r, 0.0f, null);
    }

    @Override // z0.b0
    public final w1.i getLayoutDirection() {
        return this.f507q.f428q.f427z;
    }

    @Override // w1.c
    public final float i() {
        return this.f507q.i();
    }

    public void i0() {
        a0().b();
    }

    public final void j0(long j4) {
        if (!o1.b.j(this.f508r, j4)) {
            this.f508r = j4;
            k1 k1Var = this.f507q;
            w0 w0Var = k1Var.f428q.G.f470q;
            if (w0Var != null) {
                w0Var.T();
            }
            r0.e0(k1Var);
        }
        if (this.f503m) {
            return;
        }
        U(a0());
    }

    public final long k0(s0 s0Var, boolean z4) {
        long jQ = 0;
        s0 s0VarQ0 = this;
        while (!s0VarQ0.equals(s0Var)) {
            jQ = o1.b.q(jQ, s0VarQ0.f508r);
            k1 k1Var = s0VarQ0.f507q.f430s;
            p3.g.b(k1Var);
            s0VarQ0 = k1Var.q0();
            p3.g.b(s0VarQ0);
        }
        return jQ;
    }

    @Override // w1.c
    public final float l() {
        return this.f507q.l();
    }

    @Override // z0.y
    public final Object n() {
        this.f507q.n();
        return null;
    }

    @Override // b1.r0, z0.b0
    public final boolean o() {
        return true;
    }
}
