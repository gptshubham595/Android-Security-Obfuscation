package t2;

import b.t;
import b.v;
import b1.m;
import z3.b0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public m f2889a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2890b;

    public final void a() {
        m mVar = this.f2889a;
        if (mVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f2890b) {
            mVar.n(this, null);
        }
        e eVar = (e) mVar.f450b;
        t tVar = (t) mVar.f449a;
        eVar.getClass();
        if (equals(eVar.f2896f) && -1 == eVar.f2895e) {
            eVar.b();
            eVar.f2895e = 0;
            eVar.f2896f = null;
            ((v) tVar.f290d).f291a.run();
            b0 b0Var = eVar.f2891a;
            b0Var.getClass();
            b0Var.i(null, f.f2900a);
        }
        this.f2890b = false;
    }

    public void b() {
    }
}
