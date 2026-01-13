package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c0 implements n {

    /* renamed from: a, reason: collision with root package name */
    private final n1.d f4391a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4392b;

    public c0(n1.d dVar, int i5) {
        this.f4391a = dVar;
        this.f4392b = i5;
    }

    public final String a() {
        return this.f4391a.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return v3.n.a(a(), c0Var.a()) && this.f4392b == c0Var.f4392b;
    }

    public int hashCode() {
        return (a().hashCode() * 31) + this.f4392b;
    }

    public String toString() {
        return "SetComposingTextCommand(text='" + a() + "', newCursorPosition=" + this.f4392b + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c0(String str, int i5) {
        this(new n1.d(str, null, 2, 0 == true ? 1 : 0), i5);
    }
}
