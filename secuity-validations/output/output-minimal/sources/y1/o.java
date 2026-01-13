package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static final a f6135e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final o f6136f = new o(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private final int f6137a;

    /* renamed from: b, reason: collision with root package name */
    private final int f6138b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6139c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6140d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final o a() {
            return o.f6136f;
        }

        private a() {
        }
    }

    public o(int i5, int i6, int i7, int i8) {
        this.f6137a = i5;
        this.f6138b = i6;
        this.f6139c = i7;
        this.f6140d = i8;
    }

    public static /* synthetic */ o c(o oVar, int i5, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i5 = oVar.f6137a;
        }
        if ((i9 & 2) != 0) {
            i6 = oVar.f6138b;
        }
        if ((i9 & 4) != 0) {
            i7 = oVar.f6139c;
        }
        if ((i9 & 8) != 0) {
            i8 = oVar.f6140d;
        }
        return oVar.b(i5, i6, i7, i8);
    }

    public final o b(int i5, int i6, int i7, int i8) {
        return new o(i5, i6, i7, i8);
    }

    public final int d() {
        return this.f6140d;
    }

    public final int e() {
        return this.f6140d - this.f6138b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f6137a == oVar.f6137a && this.f6138b == oVar.f6138b && this.f6139c == oVar.f6139c && this.f6140d == oVar.f6140d;
    }

    public final int f() {
        return this.f6137a;
    }

    public final int g() {
        return this.f6139c;
    }

    public final int h() {
        return this.f6138b;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f6137a) * 31) + Integer.hashCode(this.f6138b)) * 31) + Integer.hashCode(this.f6139c)) * 31) + Integer.hashCode(this.f6140d);
    }

    public final long i() {
        return m.d((this.f6138b & 4294967295L) | (this.f6137a << 32));
    }

    public final boolean j() {
        return this.f6137a >= this.f6139c || this.f6138b >= this.f6140d;
    }

    public final o k(int i5, int i6) {
        return new o(this.f6137a + i5, this.f6138b + i6, this.f6139c + i5, this.f6140d + i6);
    }

    public String toString() {
        return "IntRect.fromLTRB(" + this.f6137a + ", " + this.f6138b + ", " + this.f6139c + ", " + this.f6140d + ')';
    }
}
