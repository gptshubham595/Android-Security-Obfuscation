package x1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    public static final a f6075c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final p f6076d = new p(1.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    private final float f6077a;

    /* renamed from: b, reason: collision with root package name */
    private final float f6078b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final p a() {
            return p.f6076d;
        }

        private a() {
        }
    }

    public p(float f5, float f6) {
        this.f6077a = f5;
        this.f6078b = f6;
    }

    public final float b() {
        return this.f6077a;
    }

    public final float c() {
        return this.f6078b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f6077a == pVar.f6077a && this.f6078b == pVar.f6078b;
    }

    public int hashCode() {
        return (Float.hashCode(this.f6077a) * 31) + Float.hashCode(this.f6078b);
    }

    public String toString() {
        return "TextGeometricTransform(scaleX=" + this.f6077a + ", skewX=" + this.f6078b + ')';
    }
}
