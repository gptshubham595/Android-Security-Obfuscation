package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class v0 implements g1 {

    /* renamed from: m, reason: collision with root package name */
    private final boolean f1501m;

    public v0(boolean z4) {
        this.f1501m = z4;
    }

    @Override // c4.g1
    public boolean b() {
        return this.f1501m;
    }

    @Override // c4.g1
    public u1 d() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(b() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
