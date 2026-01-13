package k1;

import java.util.Comparator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final g0 f3107a = new g0();

    private g0() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(i3.n nVar, i3.n nVar2) {
        int iCompare = Float.compare(((o0.g) nVar.c()).h(), ((o0.g) nVar2.c()).h());
        return iCompare != 0 ? iCompare : Float.compare(((o0.g) nVar.c()).c(), ((o0.g) nVar2.c()).c());
    }
}
