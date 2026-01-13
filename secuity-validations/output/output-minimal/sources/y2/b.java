package y2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: f, reason: collision with root package name */
    public static final a f6158f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f6159a;

    /* renamed from: b, reason: collision with root package name */
    private final float f6160b;

    /* renamed from: c, reason: collision with root package name */
    private final float f6161c;

    /* renamed from: d, reason: collision with root package name */
    private final float f6162d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6163e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public b(int i5, float f5, float f6, float f7, long j5) {
        this.f6159a = i5;
        this.f6160b = f5;
        this.f6161c = f6;
        this.f6162d = f7;
        this.f6163e = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            return this.f6161c == bVar.f6161c && this.f6162d == bVar.f6162d && this.f6160b == bVar.f6160b && this.f6159a == bVar.f6159a && this.f6163e == bVar.f6163e;
        }
        return false;
    }

    public int hashCode() {
        return (((((((Float.hashCode(this.f6161c) * 31) + Float.hashCode(this.f6162d)) * 31) + Float.hashCode(this.f6160b)) * 31) + Integer.hashCode(this.f6159a)) * 31) + Long.hashCode(this.f6163e);
    }

    public String toString() {
        return "NavigationEvent(touchX=" + this.f6161c + ", touchY=" + this.f6162d + ", progress=" + this.f6160b + ", swipeEdge=" + this.f6159a + ", frameTimeMillis=" + this.f6163e + ')';
    }
}
