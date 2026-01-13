package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b0 implements n {

    /* renamed from: a, reason: collision with root package name */
    private final int f4389a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4390b;

    public b0(int i5, int i6) {
        this.f4389a = i5;
        this.f4390b = i6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f4389a == b0Var.f4389a && this.f4390b == b0Var.f4390b;
    }

    public int hashCode() {
        return (this.f4389a * 31) + this.f4390b;
    }

    public String toString() {
        return "SetComposingRegionCommand(start=" + this.f4389a + ", end=" + this.f4390b + ')';
    }
}
