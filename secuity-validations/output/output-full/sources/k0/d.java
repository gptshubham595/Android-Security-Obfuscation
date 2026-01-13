package k0;

import b1.d2;
import b1.e2;
import b1.l;
import b1.r0;
import c1.w;
import l0.m;
import m.p;
import p3.g;
import p3.h;
import p3.n;
import z0.c0;
import z0.d0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1858e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1859f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1860g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1861h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, Object obj2, Object obj3, int i4) {
        super(1);
        this.f1858e = i4;
        this.f1859f = obj;
        this.f1860g = obj2;
        this.f1861h = obj3;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [o3.c, p3.h] */
    @Override // o3.c
    public final Object h(Object obj) {
        boolean zBooleanValue;
        switch (this.f1858e) {
            case 0:
                e2 e2Var = (e2) obj;
                e eVar = (e) e2Var;
                if (!((a) ((w) l.q((e) this.f1860g)).m3getDragAndDropManager()).f1855b.contains(eVar) || !a.a.d(eVar, r3.a.B((a1.d) this.f1861h))) {
                    return d2.f336d;
                }
                ((n) this.f1859f).f2530d = e2Var;
                return d2.f338f;
            case 1:
                m mVar = (m) obj;
                if (g.a(mVar, (m) this.f1859f)) {
                    zBooleanValue = false;
                } else {
                    if (g.a(mVar, ((l0.h) this.f1860g).f1892c)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) ((h) this.f1861h).h(mVar)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            default:
                d0 d0Var = (d0) this.f1859f;
                r0 r0Var = (r0) this.f1860g;
                p pVar = (p) this.f1861h;
                c0.h((c0) obj, d0Var, r0Var.d(pVar.f2102r.b(r0Var.getLayoutDirection())), r0Var.d(pVar.f2102r.d()));
                return d3.n.f1059a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(m mVar, l0.h hVar, o3.c cVar) {
        super(1);
        this.f1858e = 1;
        this.f1859f = mVar;
        this.f1860g = hVar;
        this.f1861h = (h) cVar;
    }
}
