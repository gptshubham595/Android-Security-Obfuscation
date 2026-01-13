package t2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f2884a;

    /* renamed from: b, reason: collision with root package name */
    public final float f2885b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2886c;

    /* renamed from: d, reason: collision with root package name */
    public final float f2887d;

    /* renamed from: e, reason: collision with root package name */
    public final long f2888e;

    public b(int i4, float f4, float f5, float f6, long j4) {
        this.f2884a = i4;
        this.f2885b = f4;
        this.f2886c = f5;
        this.f2887d = f6;
        this.f2888e = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            return this.f2886c == bVar.f2886c && this.f2887d == bVar.f2887d && this.f2885b == bVar.f2885b && this.f2884a == bVar.f2884a && this.f2888e == bVar.f2888e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2888e) + b1.c.b(this.f2884a, b1.c.a(this.f2885b, b1.c.a(this.f2887d, Float.hashCode(this.f2886c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.f2886c + ", touchY=" + this.f2887d + ", progress=" + this.f2885b + ", swipeEdge=" + this.f2884a + ", frameTimeMillis=" + this.f2888e + ')';
    }
}
