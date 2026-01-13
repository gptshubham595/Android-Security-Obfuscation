package h2;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public final int f1440a;

    /* renamed from: b, reason: collision with root package name */
    public float f1441b;

    /* renamed from: c, reason: collision with root package name */
    public final Interpolator f1442c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1443d;

    public x(int i4, Interpolator interpolator, long j4) {
        this.f1440a = i4;
        this.f1442c = interpolator;
        this.f1443d = j4;
    }

    public float a() {
        return 1.0f;
    }

    public long b() {
        return this.f1443d;
    }

    public float c() {
        Interpolator interpolator = this.f1442c;
        return interpolator != null ? interpolator.getInterpolation(this.f1441b) : this.f1441b;
    }

    public int d() {
        return this.f1440a;
    }

    public void e(float f4) {
        this.f1441b = f4;
    }
}
