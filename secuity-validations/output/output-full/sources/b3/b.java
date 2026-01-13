package b3;

import d0.f;
import d3.n;
import o3.e;
import s.s;
import v.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b implements e {

    /* renamed from: e, reason: collision with root package name */
    public static final b f581e = new b(0);

    /* renamed from: f, reason: collision with root package name */
    public static final b f582f = new b(1);

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f583d;

    public /* synthetic */ b(int i4) {
        this.f583d = i4;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f583d;
        n nVar = n.f1059a;
        switch (i4) {
            case 0:
                q qVar = (q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !qVar.y()) {
                    f fVar = c.f584a;
                    s.a(androidx.compose.foundation.layout.a.f128a, null, null, null, null, 0, 0L, 0L, null, qVar, 805306374);
                    break;
                } else {
                    qVar.P();
                    break;
                }
            default:
                q qVar2 = (q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !qVar2.y()) {
                    f fVar2 = c.f584a;
                    c3.c.a(false, false, qVar2, 384);
                    break;
                } else {
                    qVar2.P();
                    break;
                }
                break;
        }
        return nVar;
    }
}
