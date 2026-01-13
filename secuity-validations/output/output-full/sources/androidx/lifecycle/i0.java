package androidx.lifecycle;

import b1.d1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i0 implements s, AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public final String f196d;

    /* renamed from: e, reason: collision with root package name */
    public final h0 f197e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f198f;

    public i0(String str, h0 h0Var) {
        this.f196d = str;
        this.f197e = h0Var;
    }

    @Override // androidx.lifecycle.s
    public final void b(u uVar, o oVar) {
        if (oVar == o.ON_DESTROY) {
            this.f198f = false;
            uVar.a().f(this);
        }
    }

    public final void e(w wVar, d1 d1Var) {
        p3.g.e(d1Var, "registry");
        p3.g.e(wVar, "lifecycle");
        if (this.f198f) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f198f = true;
        wVar.a(this);
        d1Var.l(this.f196d, (b.e) this.f197e.f195a.f1988a);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
