package androidx.compose.ui.layout;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class z implements y {

    /* renamed from: b, reason: collision with root package name */
    private final String f459b;

    /* renamed from: c, reason: collision with root package name */
    private final n f460c;

    /* renamed from: d, reason: collision with root package name */
    private final n f461d;

    public z(String str) {
        this.f459b = str;
        this.f460c = p.a(str);
        this.f461d = p.a(str + " maximum");
    }

    @Override // androidx.compose.ui.layout.y
    public n a() {
        return this.f460c;
    }

    @Override // androidx.compose.ui.layout.y
    public n b() {
        return this.f461d;
    }

    public String toString() {
        return this.f459b;
    }
}
