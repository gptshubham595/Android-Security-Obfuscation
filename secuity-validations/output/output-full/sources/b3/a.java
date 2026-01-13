package b3;

import d3.n;
import m.o;
import o3.f;
import p3.g;
import v.q;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: d, reason: collision with root package name */
    public static final a f580d = new a();

    @Override // o3.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        o oVar = (o) obj;
        q qVar = (q) obj2;
        int iIntValue = ((Number) obj3).intValue();
        g.e(oVar, "innerPadding");
        if ((iIntValue & 6) == 0) {
            iIntValue |= qVar.d(oVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && qVar.y()) {
            qVar.P();
        } else {
            r3.a.b(androidx.compose.foundation.layout.a.a(oVar), qVar, 6, 0);
        }
        return n.f1059a;
    }
}
