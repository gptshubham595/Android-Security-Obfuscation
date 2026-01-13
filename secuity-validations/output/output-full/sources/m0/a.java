package m0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public float f2131a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public float f2132b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public float f2133c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    public float f2134d = 0.0f;

    public final void a(float f4, float f5, float f6, float f7) {
        this.f2131a = Math.max(f4, this.f2131a);
        this.f2132b = Math.max(f5, this.f2132b);
        this.f2133c = Math.min(f6, this.f2133c);
        this.f2134d = Math.min(f7, this.f2134d);
    }

    public final boolean b() {
        return (this.f2131a >= this.f2133c) | (this.f2132b >= this.f2134d);
    }

    public final String toString() {
        return "MutableRect(" + r3.a.O(this.f2131a) + ", " + r3.a.O(this.f2132b) + ", " + r3.a.O(this.f2133c) + ", " + r3.a.O(this.f2134d) + ')';
    }
}
