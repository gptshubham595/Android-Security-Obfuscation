package d0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f1024a = 0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.f1024a);
        sb.append(")@");
        int iHashCode = hashCode();
        o.d.h(16);
        String string = Integer.toString(iHashCode, 16);
        p3.g.d(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }
}
