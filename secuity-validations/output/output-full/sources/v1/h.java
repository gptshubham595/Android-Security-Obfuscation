package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f3534a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f3534a == ((h) obj).f3534a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3534a);
    }

    public final String toString() {
        int i4 = this.f3534a;
        return i4 == 1 ? "LineHeightStyle.Trim.FirstLineTop" : i4 == 16 ? "LineHeightStyle.Trim.LastLineBottom" : i4 == 17 ? "LineHeightStyle.Trim.Both" : i4 == 0 ? "LineHeightStyle.Trim.None" : "Invalid";
    }
}
