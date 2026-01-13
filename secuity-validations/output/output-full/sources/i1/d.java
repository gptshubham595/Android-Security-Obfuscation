package i1;

import java.util.Comparator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final d f1633b = new d(0);

    /* renamed from: c, reason: collision with root package name */
    public static final d f1634c = new d(1);

    /* renamed from: d, reason: collision with root package name */
    public static final d f1635d = new d(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1636a;

    public /* synthetic */ d(int i4) {
        this.f1636a = i4;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1636a) {
            case 0:
                m0.c cVarH = ((m) obj).h();
                m0.c cVarH2 = ((m) obj2).h();
                int iCompare = Float.compare(cVarH.f2137a, cVarH2.f2137a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(cVarH.f2138b, cVarH2.f2138b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(cVarH.f2140d, cVarH2.f2140d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(cVarH.f2139c, cVarH2.f2139c);
            case 1:
                m0.c cVarH3 = ((m) obj).h();
                m0.c cVarH4 = ((m) obj2).h();
                int iCompare4 = Float.compare(cVarH4.f2139c, cVarH3.f2139c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(cVarH3.f2138b, cVarH4.f2138b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(cVarH3.f2140d, cVarH4.f2140d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(cVarH4.f2137a, cVarH3.f2137a);
            default:
                d3.h hVar = (d3.h) obj;
                d3.h hVar2 = (d3.h) obj2;
                int iCompare7 = Float.compare(((m0.c) hVar.f1052d).f2138b, ((m0.c) hVar2.f1052d).f2138b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((m0.c) hVar.f1052d).f2140d, ((m0.c) hVar2.f1052d).f2140d);
        }
    }
}
