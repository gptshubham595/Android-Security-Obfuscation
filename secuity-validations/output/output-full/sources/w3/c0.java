package w3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c0 implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f3653d;

    public c0(boolean z4) {
        this.f3653d = z4;
    }

    @Override // w3.k0
    public final boolean b() {
        return this.f3653d;
    }

    @Override // w3.k0
    public final w0 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f3653d ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
