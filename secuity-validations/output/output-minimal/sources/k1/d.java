package k1;

import java.util.Comparator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public static final d f3079a = new d();

    private d() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(r rVar, r rVar2) {
        o0.g gVarL = rVar.l();
        o0.g gVarL2 = rVar2.l();
        int iCompare = Float.compare(gVarL.e(), gVarL2.e());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(gVarL.h(), gVarL2.h());
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(gVarL.c(), gVarL2.c());
        return iCompare3 != 0 ? iCompare3 : Float.compare(gVarL.f(), gVarL2.f());
    }
}
