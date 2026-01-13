package h2;

import android.view.WindowInsetsAnimation;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w extends x {

    /* renamed from: e, reason: collision with root package name */
    public final WindowInsetsAnimation f1439e;

    public w(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.f1439e = windowInsetsAnimation;
    }

    @Override // h2.x
    public final float a() {
        return this.f1439e.getAlpha();
    }

    @Override // h2.x
    public final long b() {
        return this.f1439e.getDurationMillis();
    }

    @Override // h2.x
    public final float c() {
        return this.f1439e.getInterpolatedFraction();
    }

    @Override // h2.x
    public final int d() {
        return this.f1439e.getTypeMask();
    }

    @Override // h2.x
    public final void e(float f4) {
        this.f1439e.setFraction(f4);
    }
}
