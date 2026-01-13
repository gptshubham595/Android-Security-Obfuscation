package y3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3815a = new i();

    public static c a(int i4, a aVar, int i5) {
        int i6 = i5 & 2;
        a aVar2 = a.f3774d;
        if (i6 != 0) {
            aVar = aVar2;
        }
        if (i4 == -2) {
            if (aVar != aVar2) {
                return new n(1, aVar);
            }
            g.f3813c.getClass();
            return new c(f.f3812b);
        }
        if (i4 != -1) {
            return i4 != 0 ? i4 != Integer.MAX_VALUE ? aVar == aVar2 ? new c(i4) : new n(i4, aVar) : new c(Integer.MAX_VALUE) : aVar == aVar2 ? new c(0) : new n(1, aVar);
        }
        if (aVar == aVar2) {
            return new n(1, a.f3775e);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }
}
