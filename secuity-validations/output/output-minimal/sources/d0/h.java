package d0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private int f1533a;

    public h(int i5) {
        this.f1533a = i5;
    }

    public final int a() {
        return this.f1533a;
    }

    public final void b(int i5) {
        this.f1533a = i5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("IntRef(element = ");
        sb.append(this.f1533a);
        sb.append(")@");
        String string = Integer.toString(hashCode(), b4.a.a(16));
        v3.n.d(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }

    public /* synthetic */ h(int i5, int i6, v3.h hVar) {
        this((i6 & 1) != 0 ? 0 : i5);
    }
}
