package g3;

import java.util.Comparator;
import o3.c;
import o3.e;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1316a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1317b;

    public /* synthetic */ a(int i4, Object obj) {
        this.f1316a = i4;
        this.f1317b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1316a) {
            case 0:
                for (c cVar : (c[]) this.f1317b) {
                    int iL = r3.a.l((Comparable) cVar.h(obj), (Comparable) cVar.h(obj2));
                    if (iL != 0) {
                        return iL;
                    }
                }
                return 0;
            default:
                return ((Number) ((e) this.f1317b).g(obj, obj2)).intValue();
        }
    }
}
