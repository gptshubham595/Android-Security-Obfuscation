package l1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: b, reason: collision with root package name */
    public static final long f1965b = y.b(0, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f1966c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f1967a;

    public /* synthetic */ f0(long j4) {
        this.f1967a = j4;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f0) {
            return this.f1967a == ((f0) obj).f1967a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1967a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextRange(");
        long j4 = this.f1967a;
        sb.append((int) (j4 >> 32));
        sb.append(", ");
        sb.append((int) (j4 & 4294967295L));
        sb.append(')');
        return sb.toString();
    }
}
