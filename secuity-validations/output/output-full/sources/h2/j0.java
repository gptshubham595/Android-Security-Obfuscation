package h2;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class j0 extends i0 {

    /* renamed from: r, reason: collision with root package name */
    public static final q0 f1400r = q0.b(null, WindowInsets.CONSUMED);

    public j0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
    }

    @Override // h2.f0, h2.m0
    public c2.b f(int i4) {
        return c2.b.d(this.f1387c.getInsets(n0.a(i4)));
    }

    @Override // h2.f0, h2.m0
    public c2.b g(int i4) {
        return c2.b.d(this.f1387c.getInsetsIgnoringVisibility(n0.a(i4)));
    }

    @Override // h2.f0, h2.m0
    public boolean o(int i4) {
        return this.f1387c.isVisible(n0.a(i4));
    }

    @Override // h2.f0, h2.m0
    public final void d(View view) {
    }
}
