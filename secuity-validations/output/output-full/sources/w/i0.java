package w;

import v.f2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f3595a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3596b;

    public i0(int i4, int i5) {
        this.f3595a = i4;
        this.f3596b = i5;
    }

    public abstract void a(k0 k0Var, v.c cVar, f2 f2Var, d0.l lVar, j0 j0Var);

    public v.a b(k0 k0Var) {
        return null;
    }

    public final String toString() {
        String strB = p3.o.a(getClass()).b();
        return strB == null ? "" : strB;
    }

    public /* synthetic */ i0(int i4, int i5, int i6) {
        this((i6 & 1) != 0 ? 0 : i4, (i6 & 2) != 0 ? 0 : i5);
    }
}
