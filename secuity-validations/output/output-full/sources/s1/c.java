package s1;

import android.graphics.Typeface;
import b1.m;
import o1.l;
import o1.q;
import o1.s;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements o3.g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f2839d;

    @Override // o3.g
    public final Object d(Object obj, Object obj2, Object obj3, Object obj4) {
        d dVar = this.f2839d;
        s sVarB = ((o1.f) dVar.f2844e).b((q) obj, (l) obj2, ((o1.j) obj3).f2429a, ((o1.k) obj4).f2430a);
        if (sVarB instanceof s) {
            Object obj5 = sVarB.f2444d;
            p3.g.c(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        m mVar = new m(sVarB, dVar.f2849j);
        dVar.f2849j = mVar;
        Object obj6 = mVar.f451c;
        p3.g.c(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
