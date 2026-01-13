package h2;

import android.view.WindowInsets;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class i0 extends h0 {

    /* renamed from: o, reason: collision with root package name */
    public c2.b f1397o;

    /* renamed from: p, reason: collision with root package name */
    public c2.b f1398p;

    /* renamed from: q, reason: collision with root package name */
    public c2.b f1399q;

    public i0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var, windowInsets);
        this.f1397o = null;
        this.f1398p = null;
        this.f1399q = null;
    }

    @Override // h2.m0
    public c2.b h() {
        if (this.f1398p == null) {
            this.f1398p = c2.b.d(this.f1387c.getMandatorySystemGestureInsets());
        }
        return this.f1398p;
    }

    @Override // h2.m0
    public c2.b j() {
        if (this.f1397o == null) {
            this.f1397o = c2.b.d(this.f1387c.getSystemGestureInsets());
        }
        return this.f1397o;
    }

    @Override // h2.m0
    public c2.b l() {
        if (this.f1399q == null) {
            this.f1399q = c2.b.d(this.f1387c.getTappableElementInsets());
        }
        return this.f1399q;
    }

    @Override // h2.g0, h2.m0
    public void r(c2.b bVar) {
    }
}
