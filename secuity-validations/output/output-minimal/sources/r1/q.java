package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: g, reason: collision with root package name */
    public static final a f4461g = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private static final q f4462h = new q(false, 0, false, 0, 0, null, null, 127, null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f4463a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4464b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f4465c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4466d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4467e;

    /* renamed from: f, reason: collision with root package name */
    private final t1.e f4468f;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final q a() {
            return q.f4462h;
        }

        private a() {
        }
    }

    public /* synthetic */ q(boolean z4, int i5, boolean z5, int i6, int i7, y yVar, t1.e eVar, v3.h hVar) {
        this(z4, i5, z5, i6, i7, yVar, eVar);
    }

    public final boolean b() {
        return this.f4465c;
    }

    public final int c() {
        return this.f4464b;
    }

    public final int d() {
        return this.f4467e;
    }

    public final int e() {
        return this.f4466d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f4463a == qVar.f4463a && v.f(this.f4464b, qVar.f4464b) && this.f4465c == qVar.f4465c && w.k(this.f4466d, qVar.f4466d) && p.l(this.f4467e, qVar.f4467e) && v3.n.a(null, null) && v3.n.a(this.f4468f, qVar.f4468f);
    }

    public final y f() {
        return null;
    }

    public final boolean g() {
        return this.f4463a;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f4463a) * 31) + v.g(this.f4464b)) * 31) + Boolean.hashCode(this.f4465c)) * 31) + w.l(this.f4466d)) * 31) + p.m(this.f4467e)) * 961) + this.f4468f.hashCode();
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.f4463a + ", capitalization=" + ((Object) v.h(this.f4464b)) + ", autoCorrect=" + this.f4465c + ", keyboardType=" + ((Object) w.m(this.f4466d)) + ", imeAction=" + ((Object) p.n(this.f4467e)) + ", platformImeOptions=" + ((Object) null) + ", hintLocales=" + this.f4468f + ')';
    }

    private q(boolean z4, int i5, boolean z5, int i6, int i7, y yVar, t1.e eVar) {
        this.f4463a = z4;
        this.f4464b = i5;
        this.f4465c = z5;
        this.f4466d = i6;
        this.f4467e = i7;
        this.f4468f = eVar;
    }

    public /* synthetic */ q(boolean z4, int i5, boolean z5, int i6, int i7, y yVar, t1.e eVar, int i8, v3.h hVar) {
        this((i8 & 1) != 0 ? false : z4, (i8 & 2) != 0 ? v.f4473a.b() : i5, (i8 & 4) != 0 ? true : z5, (i8 & 8) != 0 ? w.f4479a.h() : i6, (i8 & 16) != 0 ? p.f4450b.a() : i7, (i8 & 32) != 0 ? null : yVar, (i8 & 64) != 0 ? t1.e.f4892o.b() : eVar, null);
    }
}
