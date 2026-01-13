package r1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m implements n {

    /* renamed from: a, reason: collision with root package name */
    private final int f4448a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4449b;

    public m(int i5, int i6) {
        this.f4448a = i5;
        this.f4449b = i6;
        if (i5 >= 0 && i6 >= 0) {
            return;
        }
        s1.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i5 + " and " + i6 + " respectively.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f4448a == mVar.f4448a && this.f4449b == mVar.f4449b;
    }

    public int hashCode() {
        return (this.f4448a * 31) + this.f4449b;
    }

    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.f4448a + ", lengthAfterCursor=" + this.f4449b + ')';
    }
}
