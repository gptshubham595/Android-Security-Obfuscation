package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a2 implements d {

    /* renamed from: a, reason: collision with root package name */
    private final d f5149a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5150b;

    /* renamed from: c, reason: collision with root package name */
    private int f5151c;

    public a2(d dVar, int i5) {
        this.f5149a = dVar;
        this.f5150b = i5;
    }

    @Override // v.d
    public Object a() {
        return this.f5149a.a();
    }

    @Override // v.d
    public void b(int i5, int i6) {
        this.f5149a.b(i5 + (this.f5151c == 0 ? this.f5150b : 0), i6);
    }

    @Override // v.d
    public void c(int i5, Object obj) {
        this.f5149a.c(i5 + (this.f5151c == 0 ? this.f5150b : 0), obj);
    }

    @Override // v.d
    public void clear() {
        v.t("Clear is not valid on OffsetApplier");
    }

    @Override // v.d
    public void d(Object obj) {
        this.f5151c++;
        this.f5149a.d(obj);
    }

    @Override // v.d
    public void e() {
        this.f5149a.e();
    }

    @Override // v.d
    public void g(int i5, Object obj) {
        this.f5149a.g(i5 + (this.f5151c == 0 ? this.f5150b : 0), obj);
    }

    @Override // v.d
    public void i(u3.p pVar, Object obj) {
        this.f5149a.i(pVar, obj);
    }

    @Override // v.d
    public void j(int i5, int i6, int i7) {
        int i8 = this.f5151c == 0 ? this.f5150b : 0;
        this.f5149a.j(i5 + i8, i6 + i8, i7);
    }

    @Override // v.d
    public void k() {
        if (!(this.f5151c > 0)) {
            v.t("OffsetApplier up called with no corresponding down");
        }
        this.f5151c--;
        this.f5149a.k();
    }
}
