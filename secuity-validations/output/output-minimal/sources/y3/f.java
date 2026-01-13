package y3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends d implements c {

    /* renamed from: q, reason: collision with root package name */
    public static final a f6212q = new a(null);

    /* renamed from: r, reason: collision with root package name */
    private static final f f6213r = new f(1, 0);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final f a() {
            return f.f6213r;
        }

        private a() {
        }
    }

    public f(int i5, int i6) {
        super(i5, i6, 1);
    }

    @Override // y3.d
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return d() == fVar.d() && h() == fVar.h();
    }

    @Override // y3.d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (d() * 31) + h();
    }

    @Override // y3.d
    public boolean isEmpty() {
        return d() > h();
    }

    public Integer l() {
        return Integer.valueOf(h());
    }

    public Integer m() {
        return Integer.valueOf(d());
    }

    @Override // y3.d
    public String toString() {
        return d() + ".." + h();
    }
}
