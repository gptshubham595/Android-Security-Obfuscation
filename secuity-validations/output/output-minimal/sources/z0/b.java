package z0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final float f6246a;

    /* renamed from: b, reason: collision with root package name */
    private final float f6247b;

    /* renamed from: c, reason: collision with root package name */
    private final long f6248c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6249d;

    public b(float f5, float f6, long j5, int i5) {
        this.f6246a = f5;
        this.f6247b = f6;
        this.f6248c = j5;
        this.f6249d = i5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f6246a == this.f6246a && bVar.f6247b == this.f6247b && bVar.f6248c == this.f6248c && bVar.f6249d == this.f6249d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f6246a) * 31) + Float.hashCode(this.f6247b)) * 31) + Long.hashCode(this.f6248c)) * 31) + Integer.hashCode(this.f6249d);
    }

    public String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.f6246a + ",horizontalScrollPixels=" + this.f6247b + ",uptimeMillis=" + this.f6248c + ",deviceId=" + this.f6249d + ')';
    }
}
