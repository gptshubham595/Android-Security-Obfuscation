package f0;

import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements o3.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Collection f1219e;

    public /* synthetic */ r(int i4, Collection collection) {
        this.f1218d = i4;
        this.f1219e = collection;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        boolean zRetainAll;
        switch (this.f1218d) {
            case 0:
                zRetainAll = ((List) obj).retainAll(this.f1219e);
                break;
            case 1:
                zRetainAll = this.f1219e.contains(obj);
                break;
            default:
                zRetainAll = this.f1219e.contains(obj);
                break;
        }
        return Boolean.valueOf(zRetainAll);
    }
}
