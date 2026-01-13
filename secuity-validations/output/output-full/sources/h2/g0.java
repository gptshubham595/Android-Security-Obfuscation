package h2;

import android.view.WindowInsets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class g0 extends f0 {

    /* renamed from: n, reason: collision with root package name */
    public c2.b f1396n;

    public g0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
        this.f1396n = null;
    }

    @Override // h2.m0
    public q0 b() {
        return q0.b(null, this.f1387c.consumeStableInsets());
    }

    @Override // h2.m0
    public q0 c() {
        return q0.b(null, this.f1387c.consumeSystemWindowInsets());
    }

    @Override // h2.m0
    public final c2.b i() {
        if (this.f1396n == null) {
            WindowInsets windowInsets = this.f1387c;
            this.f1396n = c2.b.c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f1396n;
    }

    @Override // h2.m0
    public boolean m() {
        return this.f1387c.isConsumed();
    }

    @Override // h2.m0
    public void r(c2.b bVar) {
        this.f1396n = bVar;
    }
}
