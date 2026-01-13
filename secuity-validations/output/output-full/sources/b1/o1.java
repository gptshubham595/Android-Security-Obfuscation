package b1;

import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o1 implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final o1 f481b = new o1(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f482a;

    public /* synthetic */ o1(int i4) {
        this.f482a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f482a) {
            case 0:
                k0 k0Var = (k0) obj;
                k0 k0Var2 = (k0) obj2;
                int iF = p3.g.f(k0Var2.f418q, k0Var.f418q);
                return iF != 0 ? iF : p3.g.f(k0Var.hashCode(), k0Var2.hashCode());
            default:
                k0 k0Var3 = (k0) obj;
                k0 k0Var4 = (k0) obj2;
                int iF2 = p3.g.f(k0Var3.f418q, k0Var4.f418q);
                return iF2 != 0 ? iF2 : p3.g.f(k0Var3.hashCode(), k0Var4.hashCode());
        }
    }
}
