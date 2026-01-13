package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l implements n {

    /* renamed from: a, reason: collision with root package name */
    private final int f4445a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4446b;

    public l(int i5, int i6) {
        this.f4445a = i5;
        this.f4446b = i6;
        if (i5 >= 0 && i6 >= 0) {
            return;
        }
        s1.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i5 + " and " + i6 + " respectively.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4445a == lVar.f4445a && this.f4446b == lVar.f4446b;
    }

    public int hashCode() {
        return (this.f4445a * 31) + this.f4446b;
    }

    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.f4445a + ", lengthAfterCursor=" + this.f4446b + ')';
    }
}
