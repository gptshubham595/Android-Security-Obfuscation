package c1;

import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c2 {

    /* renamed from: a, reason: collision with root package name */
    public final i1.i f676a;

    /* renamed from: b, reason: collision with root package name */
    public final i.w f677b;

    public c2(i1.m mVar, i.l lVar) {
        this.f676a = mVar.f1674d;
        this.f677b = new i.w(mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0).size());
        List listI = mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i4 = 0; i4 < size; i4++) {
            i1.m mVar2 = (i1.m) listI.get(i4);
            if (lVar.a(mVar2.f1677g)) {
                this.f677b.a(mVar2.f1677g);
            }
        }
    }
}
