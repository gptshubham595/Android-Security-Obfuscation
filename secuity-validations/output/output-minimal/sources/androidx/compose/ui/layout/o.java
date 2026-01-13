package androidx.compose.ui.layout;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class o implements n {

    /* renamed from: b, reason: collision with root package name */
    private final String f408b;

    /* renamed from: c, reason: collision with root package name */
    private x f409c = new x();

    /* renamed from: d, reason: collision with root package name */
    private c f410d = new c();

    /* renamed from: e, reason: collision with root package name */
    private x f411e = new x();

    /* renamed from: f, reason: collision with root package name */
    private c f412f = new c();

    public o(String str) {
        this.f408b = str;
    }

    @Override // androidx.compose.ui.layout.n
    public x a() {
        return this.f409c;
    }

    @Override // androidx.compose.ui.layout.n
    public c b() {
        return this.f412f;
    }

    @Override // androidx.compose.ui.layout.n
    public x c() {
        return this.f411e;
    }

    @Override // androidx.compose.ui.layout.n
    public c d() {
        return this.f410d;
    }

    public String toString() {
        if (this.f408b == null) {
            return super.toString();
        }
        return "RectRulers(" + this.f408b + ')';
    }
}
