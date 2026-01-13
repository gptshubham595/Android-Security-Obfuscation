package i1;

import b1.k0;
import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class v implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1735a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f1736b;

    public v(v vVar) {
        this.f1736b = vVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1735a) {
            case 0:
                int iCompare = this.f1736b.compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return k0.R.compare(((m) obj).f1673c, ((m) obj2).f1673c);
            default:
                int iCompare2 = ((v) this.f1736b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : r3.a.l(Integer.valueOf(((m) obj).f1677g), Integer.valueOf(((m) obj2).f1677g));
        }
    }

    public v(Comparator comparator) {
        this.f1736b = comparator;
    }
}
