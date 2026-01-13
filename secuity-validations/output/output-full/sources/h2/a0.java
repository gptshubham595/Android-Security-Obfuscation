package h2;

import android.view.WindowInsets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class a0 extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets.Builder f1372c;

    public a0() {
        this.f1372c = androidx.lifecycle.e0.c();
    }

    @Override // h2.e0
    public q0 b() {
        a();
        q0 q0VarB = q0.b(null, this.f1372c.build());
        q0VarB.f1419a.p(this.f1381b);
        return q0VarB;
    }

    @Override // h2.e0
    public void d(c2.b bVar) {
        this.f1372c.setMandatorySystemGestureInsets(bVar.e());
    }

    @Override // h2.e0
    public void e(c2.b bVar) {
        this.f1372c.setSystemGestureInsets(bVar.e());
    }

    @Override // h2.e0
    public void f(c2.b bVar) {
        this.f1372c.setSystemWindowInsets(bVar.e());
    }

    @Override // h2.e0
    public void g(c2.b bVar) {
        this.f1372c.setTappableElementInsets(bVar.e());
    }

    public a0(q0 q0Var) {
        WindowInsets.Builder builderC;
        super(q0Var);
        WindowInsets windowInsetsA = q0Var.a();
        if (windowInsetsA != null) {
            builderC = androidx.lifecycle.e0.d(windowInsetsA);
        } else {
            builderC = androidx.lifecycle.e0.c();
        }
        this.f1372c = builderC;
    }
}
