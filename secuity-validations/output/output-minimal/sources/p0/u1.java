package p0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u1 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f4062d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final u1 f4063e = new u1(0, 0, 0.0f, 7, null);

    /* renamed from: a, reason: collision with root package name */
    private final long f4064a;

    /* renamed from: b, reason: collision with root package name */
    private final long f4065b;

    /* renamed from: c, reason: collision with root package name */
    private final float f4066c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final u1 a() {
            return u1.f4063e;
        }

        private a() {
        }
    }

    public /* synthetic */ u1(long j5, long j6, float f5, v3.h hVar) {
        this(j5, j6, f5);
    }

    public final float b() {
        return this.f4066c;
    }

    public final long c() {
        return this.f4064a;
    }

    public final long d() {
        return this.f4065b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return x0.l(this.f4064a, u1Var.f4064a) && o0.f.i(this.f4065b, u1Var.f4065b) && this.f4066c == u1Var.f4066c;
    }

    public int hashCode() {
        return (((x0.r(this.f4064a) * 31) + o0.f.k(this.f4065b)) * 31) + Float.hashCode(this.f4066c);
    }

    public String toString() {
        return "Shadow(color=" + ((Object) x0.s(this.f4064a)) + ", offset=" + ((Object) o0.f.n(this.f4065b)) + ", blurRadius=" + this.f4066c + ')';
    }

    private u1(long j5, long j6, float f5) {
        this.f4064a = j5;
        this.f4065b = j6;
        this.f4066c = f5;
    }

    public /* synthetic */ u1(long j5, long j6, float f5, int i5, v3.h hVar) {
        this((i5 & 1) != 0 ? z0.d(4278190080L) : j5, (i5 & 2) != 0 ? o0.f.f3816b.c() : j6, (i5 & 4) != 0 ? 0.0f : f5, null);
    }
}
