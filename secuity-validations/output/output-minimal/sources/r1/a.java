package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    private final n1.d f4379a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4380b;

    public a(n1.d dVar, int i5) {
        this.f4379a = dVar;
        this.f4380b = i5;
    }

    public final String a() {
        return this.f4379a.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return v3.n.a(a(), aVar.a()) && this.f4380b == aVar.f4380b;
    }

    public int hashCode() {
        return (a().hashCode() * 31) + this.f4380b;
    }

    public String toString() {
        return "CommitTextCommand(text='" + a() + "', newCursorPosition=" + this.f4380b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(String str, int i5) {
        this(new n1.d(str, null, 2, 0 == true ? 1 : 0), i5);
    }
}
