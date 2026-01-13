package d1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class z {

    /* renamed from: c, reason: collision with root package name */
    private float f1877c;

    /* renamed from: d, reason: collision with root package name */
    private float f1878d;

    /* renamed from: e, reason: collision with root package name */
    private float f1879e;

    /* renamed from: f, reason: collision with root package name */
    private float f1880f;

    /* renamed from: g, reason: collision with root package name */
    private float f1881g;

    /* renamed from: a, reason: collision with root package name */
    private float f1875a = 1.0f;

    /* renamed from: b, reason: collision with root package name */
    private float f1876b = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    private float f1882h = 8.0f;

    /* renamed from: i, reason: collision with root package name */
    private long f1883i = androidx.compose.ui.graphics.i.f301a.a();

    public final void a(androidx.compose.ui.graphics.f fVar) {
        this.f1875a = fVar.f();
        this.f1876b = fVar.A();
        this.f1877c = fVar.o();
        this.f1878d = fVar.h();
        this.f1879e = fVar.q();
        this.f1880f = fVar.x();
        this.f1881g = fVar.D();
        this.f1882h = fVar.n();
        this.f1883i = fVar.j0();
    }

    public final void b(z zVar) {
        this.f1875a = zVar.f1875a;
        this.f1876b = zVar.f1876b;
        this.f1877c = zVar.f1877c;
        this.f1878d = zVar.f1878d;
        this.f1879e = zVar.f1879e;
        this.f1880f = zVar.f1880f;
        this.f1881g = zVar.f1881g;
        this.f1882h = zVar.f1882h;
        this.f1883i = zVar.f1883i;
    }

    public final boolean c(z zVar) {
        return this.f1875a == zVar.f1875a && this.f1876b == zVar.f1876b && this.f1877c == zVar.f1877c && this.f1878d == zVar.f1878d && this.f1879e == zVar.f1879e && this.f1880f == zVar.f1880f && this.f1881g == zVar.f1881g && this.f1882h == zVar.f1882h && androidx.compose.ui.graphics.i.c(this.f1883i, zVar.f1883i);
    }
}
