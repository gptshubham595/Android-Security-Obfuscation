package v1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: c, reason: collision with root package name */
    public static final s f3554c = new s(2, false);

    /* renamed from: d, reason: collision with root package name */
    public static final s f3555d = new s(1, true);

    /* renamed from: a, reason: collision with root package name */
    public final int f3556a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f3557b;

    public s(int i4, boolean z4) {
        this.f3556a = i4;
        this.f3557b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f3556a == sVar.f3556a && this.f3557b == sVar.f3557b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3557b) + (Integer.hashCode(this.f3556a) * 31);
    }

    public final String toString() {
        return equals(f3554c) ? "TextMotion.Static" : equals(f3555d) ? "TextMotion.Animated" : "Invalid";
    }
}
