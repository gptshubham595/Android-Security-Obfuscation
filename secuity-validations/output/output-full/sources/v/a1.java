package v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final c f3134a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3135b;

    /* renamed from: c, reason: collision with root package name */
    public int f3136c;

    public a1(c cVar, int i4) {
        this.f3134a = cVar;
        this.f3135b = i4;
    }

    @Override // v.c
    public final void a(Object obj, o3.e eVar) {
        this.f3134a.a(obj, eVar);
    }

    @Override // v.c
    public final void b(int i4, Object obj) {
        this.f3134a.b(i4 + (this.f3136c == 0 ? this.f3135b : 0), obj);
    }

    @Override // v.c
    public final void c(Object obj) {
        this.f3136c++;
        this.f3134a.c(obj);
    }

    @Override // v.c
    public final void d() {
        this.f3134a.d();
    }

    @Override // v.c
    public final void e() {
        if (!(this.f3136c > 0)) {
            s.c("OffsetApplier up called with no corresponding down");
        }
        this.f3136c--;
        this.f3134a.e();
    }

    @Override // v.c
    public final void f(int i4, Object obj) {
        this.f3134a.f(i4 + (this.f3136c == 0 ? this.f3135b : 0), obj);
    }

    @Override // v.c
    public final void h(int i4, int i5, int i6) {
        int i7 = this.f3136c == 0 ? this.f3135b : 0;
        this.f3134a.h(i4 + i7, i5 + i7, i6);
    }

    @Override // v.c
    public final Object i() {
        return this.f3134a.i();
    }

    @Override // v.c
    public final void j(int i4, int i5) {
        this.f3134a.j(i4 + (this.f3136c == 0 ? this.f3135b : 0), i5);
    }
}
