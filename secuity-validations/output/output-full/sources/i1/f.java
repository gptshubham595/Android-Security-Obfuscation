package i1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static final f f1637b = new f(new s3.a());

    /* renamed from: a, reason: collision with root package name */
    public final s3.a f1638a;

    public f(s3.a aVar) {
        this.f1638a = aVar;
        if (Float.isNaN(0.0f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final s3.a a() {
        return this.f1638a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f1638a.equals(((f) obj).f1638a);
    }

    public final int hashCode() {
        return (this.f1638a.hashCode() + (Float.hashCode(0.0f) * 31)) * 31;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=0.0, range=" + this.f1638a + ", steps=0)";
    }
}
