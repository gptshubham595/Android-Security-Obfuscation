package i;

import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f1566a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f1567b = new long[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object f1568c = new Object();

    public static final int a(g gVar, Object obj, int i4) {
        int i5 = gVar.f1507f;
        if (i5 == 0) {
            return -1;
        }
        try {
            int iA = j.a.a(gVar.f1505d, i5, i4);
            if (iA < 0 || p3.g.a(obj, gVar.f1506e[iA])) {
                return iA;
            }
            int i6 = iA + 1;
            while (i6 < i5 && gVar.f1505d[i6] == i4) {
                if (p3.g.a(obj, gVar.f1506e[i6])) {
                    return i6;
                }
                i6++;
            }
            for (int i7 = iA - 1; i7 >= 0 && gVar.f1505d[i7] == i4; i7--) {
                if (p3.g.a(obj, gVar.f1506e[i7])) {
                    return i7;
                }
            }
            return ~i6;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
